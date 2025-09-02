package com.veritel.test_services.billing;

import com.veritel.test_services.customers.Sim;
import com.veritel.test_services.customers.SimRepository;
import com.veritel.test_services.plans.Plan;
import com.veritel.test_services.plans.PlansRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

@Service
public class BillService {

    private final BillRepository billRepo;
    private final SimRepository simRepo;
    private final PlansRepository plansRepo;

    public BillService(BillRepository billRepo, SimRepository simRepo, PlansRepository plansRepo) {
        this.billRepo = billRepo;
        this.simRepo = simRepo;
        this.plansRepo = plansRepo;
    }

    public BillSummaryResponse getBillByMsisdn(String msisdn) {
        // resolve active SIM -> account
        Sim sim = simRepo.findByMsisdnAndActive(msisdn)
                .orElseThrow(() -> new IllegalArgumentException("invalid msisdn or SIM not active"));

        // try to find latest real bill
        return billRepo.findTopByAccountIdOrderByDueDateDesc(sim.getAccountId())
                .map(this::toResponse)
                // fallback: synthesize a simple bill (helps the UI if no bill yet)
                .orElseGet(() -> synthesizeFromPlan(sim));
    }

    private BillSummaryResponse toResponse(Bill b) {
        BillSummaryResponse r = new BillSummaryResponse();
        r.plan_charges     = safe(b.getPlanCharges());
        r.additional_usage = safe(b.getUsageCharges());
        r.gst              = safe(b.getTaxAmount());
        r.total            = safe(b.getTotalAmount());
        r.due_date         = formatDate(b.getDueDate());
        return r;
    }

    private BillSummaryResponse synthesizeFromPlan(Sim sim) {
        // if there's no bill in table yet, approximate using the current plan price
        // (your app.py mock exposes a similar structure for the UI) 
        String planId = sim.getCurrentPlanId();
        double planPrice = 0.0;
        if (planId != null) {
            Plan p = plansRepo.findById(planId).orElse(null);
            if (p != null && p.getPrice() != null) {
                planPrice = p.getPrice();
            }
        }
        double usage = 0.0;
        double gst = Math.round((planPrice + usage) * 0.18); // mirror mock rounding
        double total = planPrice + usage + gst;

        BillSummaryResponse r = new BillSummaryResponse();
        r.plan_charges = planPrice;
        r.additional_usage = usage;
        r.gst = gst;
        r.total = total;
        r.due_date = formatDate(LocalDate.now().plusDays(15));
        return r;
    }

    private String formatDate(LocalDate date) {
        if (date == null) return "—";
        String month = date.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
        return month + " " + String.format("%02d", date.getDayOfMonth()) + ", " + date.getYear();
    }

    private double safe(BigDecimal v) { return v == null ? 0.0 : v.doubleValue(); }
}
