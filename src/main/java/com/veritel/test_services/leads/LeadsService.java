package com.veritel.test_services.leads;

import com.veritel.test_services.customers.User;
import com.veritel.test_services.customers.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Locale;
import java.util.Random;

@Service
public class LeadsService {

    private final ServiceRequestRepository repo;
    private final UserRepository userRepo;

    public LeadsService(ServiceRequestRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    @Transactional
    public LeadResponseDTO create(LeadRequestDTO in) {
        validate(in);

        // normalize msisdn and link user if found (or auto-create)
        String msisdn = normalizeMsisdn(in.msisdn);
        Long userId = null;
        if (msisdn != null) {
            User user = userRepo.findByMobileNumber(msisdn).orElseGet(() -> {
                User u = new User();
                u.setMobileNumber(msisdn);
                u.setFullName(in.full_name != null ? in.full_name : "Lead User");
                u.setKycStatus("pending");
                u.setUserType("prepaid");
                return userRepo.save(u);
            });
            userId = user.getId();
        }

        ServiceRequest sr = new ServiceRequest();
        sr.setRefNumber(genRef());
        sr.setRequestType(sanitizeType(in.request_type));
        sr.setUserId(userId);
        sr.setFullName(in.full_name);
        sr.setEmail(in.email);
        sr.setMsisdn(msisdn);
        sr.setCompany(in.company);
        sr.setTopic(in.topic);
        sr.setMessage(in.message);
        if (in.seats != null) sr.setSeats(in.seats);
        if (in.budget_inr != null) sr.setBudgetInr(BigDecimal.valueOf(in.budget_inr));
        sr.setPriority(in.priority != null ? in.priority.toLowerCase(Locale.ROOT) : "medium");
        sr.setStatus("new");
        sr.setSourcePage("services");

        sr = repo.save(sr);

        LeadResponseDTO out = new LeadResponseDTO();
        out.request_id = String.valueOf(sr.getId());
        out.ref_number = sr.getRefNumber();
        out.status = sr.getStatus();
        out.created_at = OffsetDateTime.now(ZoneOffset.UTC).toString();
        return out;
    }

    private void validate(LeadRequestDTO r) {
        if (r == null) throw new IllegalArgumentException("body required");
        String t = sanitizeType(r.request_type);
        if (t == null) throw new IllegalArgumentException("invalid request_type");
        if (r.full_name == null || r.full_name.isBlank()) throw new IllegalArgumentException("full_name is required");
    }

    private String sanitizeType(String t) {
        if (t == null) return null;
        t = t.trim().toLowerCase(Locale.ROOT);
        switch (t) {
            case "talk_to_sales":
            case "request_demo":
            case "talk_to_expert":
            case "get_quote":
                return t;
            default:
                return "other";
        }
    }

    private String normalizeMsisdn(String raw) {
        if (raw == null || raw.isBlank()) return null;
        String s = raw.trim().replaceAll("\\s+", "");
        s = s.replaceFirst("^(\\+91|91|0)", "");
        return "+91" + s;
    }

    private String genRef() {
        return "SRQ" + (100000 + new Random().nextInt(900000));
    }
}
