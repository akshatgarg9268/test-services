package com.veritel.test_services.tracking;

import com.veritel.test_services.customers.Sim;
import com.veritel.test_services.customers.SimRepository;
import com.veritel.test_services.mnp.MnpRequest;
import com.veritel.test_services.mnp.MnpRequestRepository;
import com.veritel.test_services.recharges.Recharge;
import com.veritel.test_services.recharges.RechargeRepository;
import com.veritel.test_services.support.SupportTicket;
import com.veritel.test_services.support.SupportTicketRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TrackingService {

    private final SupportTicketRepository ticketRepo;
    private final MnpRequestRepository mnpRepo;
    private final RechargeRepository rechargeRepo;
    private final SimRepository simRepo;

    public TrackingService(SupportTicketRepository ticketRepo,
                           MnpRequestRepository mnpRepo,
                           RechargeRepository rechargeRepo,
                           SimRepository simRepo) {
        this.ticketRepo = ticketRepo;
        this.mnpRepo = mnpRepo;
        this.rechargeRepo = rechargeRepo;
        this.simRepo = simRepo;
    }

    public List<TrackingItem> aggregate(String msisdnRaw) {
        String msisdn = normalize(msisdnRaw);
        List<TrackingItem> out = new ArrayList<>();

        // Support tickets
        ticketRepo.findByMsisdnOrderByCreatedAtDesc(msisdn).forEach(t -> {
            TrackingItem i = new TrackingItem();
            i.type = "ticket";
            i.ref = t.getTicketNumber();
            i.status = t.getStatus();
            i.created_at = ts(t.getCreatedAt());
            out.add(i);
        });

        // SIM orders (if msisdn specified: filter; else: show latest few)
        if (msisdn != null) {
            simRepo.findByMsisdnOrderByCreatedAtDesc(msisdn).forEach(s -> {
                TrackingItem i = new TrackingItem();
                i.type = "sim-order";
                i.ref = String.valueOf(s.getId());
                i.status = s.getDeliveryStatus() != null ? s.getDeliveryStatus() : "pending";
                i.created_at = ts(s.getCreatedAt());
                out.add(i);
            });
        } else {
            simRepo.findTop20ByOrderByCreatedAtDesc().forEach(s -> {
                TrackingItem i = new TrackingItem();
                i.type = "sim-order";
                i.ref = String.valueOf(s.getId());
                i.status = s.getDeliveryStatus() != null ? s.getDeliveryStatus() : "pending";
                i.created_at = ts(s.getCreatedAt());
                out.add(i);
            });
        }

        // MNP
        mnpRepo.findByMsisdnOrderBySubmittedAtDesc(msisdn).forEach(m -> {
            TrackingItem i = new TrackingItem();
            i.type = "mnp";
            i.ref = m.getRequestNumber();
            i.status = m.getStatus();
            i.created_at = ts(m.getSubmittedAt());
            out.add(i);
        });

        // Recharges
        rechargeRepo.findByMsisdnOrderByCreatedAtDesc(msisdn).forEach(r -> {
            TrackingItem i = new TrackingItem();
            i.type = "recharge";
            i.ref = r.getTransactionId(); // or r.getPaymentReference()
            i.status = r.getStatus().name();
            // prefer processedAt; fallback to createdAt
            String ts = ts(r.getProcessedAt());
            if (ts == null) ts = ts(r.getCreatedAt());
            i.created_at = ts;
            out.add(i);
        });

        // newest first
        out.sort(Comparator.comparing((TrackingItem i) -> i.created_at == null ? "" : i.created_at).reversed());
        return out;
    }

    private String normalize(String raw) {
        if (raw == null || raw.isBlank()) return null;
        String s = raw.trim().replaceAll("\\s+", "");
        s = s.replaceFirst("^(\\+91|91|0)", "");
        return "+91" + s;
    }

    private String ts(java.time.temporal.TemporalAccessor t) {
        if (t == null) return null;
        if (t instanceof OffsetDateTime) return t.toString();
        if (t instanceof java.time.LocalDateTime) return ((java.time.LocalDateTime)t).atOffset(ZoneOffset.UTC).toString();
        if (t instanceof java.time.LocalDate) return ((java.time.LocalDate)t).atStartOfDay().atOffset(ZoneOffset.UTC).toString();
        return OffsetDateTime.now(ZoneOffset.UTC).toString();
    }
}
