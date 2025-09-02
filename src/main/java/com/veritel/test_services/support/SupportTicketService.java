package com.veritel.test_services.support;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.veritel.test_services.customers.User;
import com.veritel.test_services.customers.UserRepository;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Random;

@Service
public class SupportTicketService {

    private final SupportTicketRepository repo;
    private final UserRepository userRepo;

    public SupportTicketService(SupportTicketRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    @Transactional
    public SupportTicketResponse create(SupportTicketRequest req) {
        // find or create user by msisdn
        var user = userRepo.findByMobileNumber(req.msisdn)
                .orElseGet(() -> {
                    var u = new User();
                    u.setMobileNumber(req.msisdn);
                    u.setFullName("Support User");   // placeholder
                    u.setKycStatus("pending");
                    u.setUserType("prepaid");
                    return userRepo.save(u);
                });

        // create ticket
        SupportTicket t = new SupportTicket();
        t.setTicketNumber(generateTicketNumber());
        t.setUserId(user.getId());   // ✅ fix: set user_id
        t.setMsisdn(req.msisdn);
        t.setCategory(req.category);
        t.setPriority(req.priority);
        t.setSubject(req.subject);
        t.setDescription(req.description);
        t.setStatus("open");
        t = repo.save(t);

        SupportTicketResponse r = new SupportTicketResponse();
        r.ticket_number = t.getTicketNumber();
        r.status = t.getStatus();
        r.created_at = OffsetDateTime.now(ZoneOffset.UTC).toString();
        return r;
    }

    private String generateTicketNumber() {
        return "TKT" + (100000 + new Random().nextInt(900000));
    }
}