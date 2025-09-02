package com.veritel.test_services.recharges;

import com.veritel.test_services.customers.Sim;
import com.veritel.test_services.customers.SimRepository;
import com.veritel.test_services.plans.Plan;
import com.veritel.test_services.plans.PlansRepository;
import com.veritel.test_services.recharges.RechargeRequest;
import com.veritel.test_services.recharges.RechargeResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.Random;

@Service
public class RechargeService {

    private final RechargeRepository rechargeRepo;
    private final SimRepository simRepo;
    private final PlansRepository plansRepo;

    public RechargeService(RechargeRepository rechargeRepo,
                           SimRepository simRepo,
                           PlansRepository plansRepo) {
        this.rechargeRepo = rechargeRepo;
        this.simRepo = simRepo;
        this.plansRepo = plansRepo;
    }

    @Transactional
    public RechargeResponse processRecharge(RechargeRequest req) {
        if (req == null || req.msisdn == null || req.plan_id == null || req.payment_method == null) {
            throw new IllegalArgumentException("msisdn, plan_id and payment_method are required");
        }

        // 1) Resolve SIM + account by MSISDN
        Sim sim = simRepo.findByMsisdnAndActive(req.msisdn)
                .orElseThrow(() -> new IllegalArgumentException("invalid msisdn or SIM not active"));

        // 2) Plan & amount
        Plan plan = plansRepo.findById(req.plan_id)
                .orElseThrow(() -> new IllegalArgumentException("invalid plan_id"));

        BigDecimal amount = req.amount != null
                ? BigDecimal.valueOf(req.amount)
                : BigDecimal.valueOf(plan.getPrice()); // derive from plan price (UI behavior) 

        // 3) Transaction id
        String txId = generateTxId();

        // 4) Validity calculation (like your SQL procedure) 
        Integer validityDays = plan.getValidityDays() == null ? 0 : plan.getValidityDays();
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        OffsetDateTime start = now;
        OffsetDateTime base = sim.getPlanExpiresAt() != null && sim.getPlanExpiresAt().isAfter(now)
                ? sim.getPlanExpiresAt()
                : now;
        OffsetDateTime end = base.plusDays(validityDays);

        // 5) Persist recharge
        Recharge r = new Recharge();
        r.setTransactionId(txId);
        r.setMsisdn(req.msisdn);
        r.setAccountId(sim.getAccountId());
        r.setPlanId(plan.getPlanId());
        r.setAmount(amount);
        r.setDiscountAmount(BigDecimal.ZERO);  // promo logic can be added later (your table supports it) 
        r.setFinalAmount(amount);
        r.setPaymentMethod(req.payment_method);
        r.setPaymentReference(req.payment_ref);
        r.setPromoCode(req.promo_code);
        r.setStatus(RechargeStatus.success);
        r.setProcessedAt(now);
        r.setValidityStartDate(start);
        r.setValidityEndDate(end);

        r = rechargeRepo.save(r);

        // 6) Update SIM current plan & expiry (same as your trigger’s intent) 
        sim.setCurrentPlanId(plan.getPlanId());
        sim.setPlanActivatedAt(start);
        sim.setPlanExpiresAt(end);
        simRepo.save(sim);

        // 7) Response for the UI/Flask expected shape 
        RechargeResponse resp = new RechargeResponse();
        resp.recharge_id = String.valueOf(r.getId());
        resp.transaction_id = r.getTransactionId();
        resp.msisdn = r.getMsisdn();
        resp.plan_id = r.getPlanId();
        resp.amount = r.getAmount().doubleValue();
        resp.final_amount = r.getFinalAmount().doubleValue();
        resp.status = r.getStatus().name();
        resp.validity_start = r.getValidityStartDate().toString();
        resp.validity_end = r.getValidityEndDate().toString();
        resp.created_at = (r.getProcessedAt() != null ? r.getProcessedAt() : now).toString();
        return resp;
    }

    private String generateTxId() {
        String tx;
        Random rnd = new Random();
        do {
            tx = "VRT" + System.currentTimeMillis() + (100 + rnd.nextInt(900));
        } while (rechargeRepo.existsByTransactionId(tx));
        return tx;
    }
}

