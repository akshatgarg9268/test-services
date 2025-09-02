package com.veritel.test_services.simorders;

import com.veritel.test_services.customers.*;
import com.veritel.test_services.plans.Plan;
import com.veritel.test_services.plans.PlansRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Random;

@Service
public class SimOrderService {

    private final UserRepository userRepo;
    private final CustomerAccountRepository accountRepo;
    private final UserAddressRepository addressRepo;
    private final SimRepository simRepo;
    private final PlansRepository plansRepo;

    public SimOrderService(UserRepository userRepo,
                           CustomerAccountRepository accountRepo,
                           UserAddressRepository addressRepo,
                           SimRepository simRepo,
                           PlansRepository plansRepo) {
        this.userRepo = userRepo;
        this.accountRepo = accountRepo;
        this.addressRepo = addressRepo;
        this.simRepo = simRepo;
        this.plansRepo = plansRepo;
    }

    @Transactional
    public SimOrderResponse create(SimOrderRequest req) {
        validate(req);

        // 1) ensure (or create) user
        String userMsisdn = req.msisdn != null && !req.msisdn.isBlank() ? req.msisdn : generateMsisdn();
        var user = userRepo.findByMobileNumber(userMsisdn).orElseGet(() -> {
            var u = new User();
            u.setMobileNumber(userMsisdn);          // users.mobile_number is NOT NULL in schema
            u.setEmail(req.email);
            u.setFullName(req.full_name);
            u.setKycStatus("pending");
            u.setUserType("prepaid");
            return userRepo.save(u);
        });

        // 2) account for user
        var account = new CustomerAccount();
        account.setUserId(user.getId());
        account.setAccountNumber(generateAccountNumber());
        account.setAccountType("individual");
        account = accountRepo.save(account);

        // 3) delivery address (minimal)
        var addr = new UserAddress();
        addr.setUserId(user.getId());
        addr.setAddressType("delivery");
        addr.setAddressLine1(req.address_line1);
        addr.setCity(req.city != null ? req.city : "—");
        addr.setState(req.state != null ? req.state : "—");
        addr.setPostalCode(req.postal_code != null ? req.postal_code : "000000");
        addr = addressRepo.save(addr);

        // 4) optional: validate plan
        String planId = null;
        if (req.plan_id != null && !req.plan_id.isBlank()) {
            Plan p = plansRepo.findById(req.plan_id)
                    .orElseThrow(() -> new IllegalArgumentException("invalid plan_id"));
            planId = p.getPlanId();
        }

        // 5) create SIM row
        var sim = new Sim();
        sim.setIccid(generateIccid());
        sim.setMsisdn(userMsisdn);
        sim.setAccountId(account.getId());
        sim.setSimType(normalizeSimType(req.sim_type));
        sim.setSimStatus("inactive");              // not activated yet
        sim.setCurrentPlanId(planId);              // can be null if not chosen
        sim.setDeliveryAddressId(addr.getId());
        sim.setDeliveryStatus("pending");          // DB enum: pending|dispatched|delivered|activated
        sim = simRepo.save(sim);

        // 6) response for UI/app.py
        var out = new SimOrderResponse();
        out.sim_id = String.valueOf(sim.getId());
        out.iccid = sim.getIccid();
        out.full_name = req.full_name;
        out.plan_id = planId;
        out.sim_type = req.sim_type;
        out.address_line1 = req.address_line1;
        out.status = "processing"; // UI wording; DB delivery_status remains 'pending'
        out.created_at = OffsetDateTime.now(ZoneOffset.UTC).toString();
        return out;
    }

    private void validate(SimOrderRequest r) {
        if (r == null) throw new IllegalArgumentException("body required");
        if (isBlank(r.sim_type) || isBlank(r.full_name) || isBlank(r.address_line1))
            throw new IllegalArgumentException("full_name, address_line1, sim_type required");
    }

    private String normalizeSimType(String s) {
        s = (s == null) ? "" : s.trim().toLowerCase();
        if (s.equals("esim") || s.equals("physical")) return s;
        // map prepaid/postpaid choice to a physical sim by default
        return "physical";
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

    private String generateAccountNumber() {
        return String.format("%010d", Math.abs(new Random().nextInt()));
    }

    private String generateIccid() {
        String iccid;
        do {
            iccid = "8991" + String.format("%014d", Math.abs(new Random().nextLong()) % 100000000000000L);
        } while (simRepo.existsByIccid(iccid));
        return iccid;
    }

    private String generateMsisdn() {
        // create a plausible Indian number starting 6-9, ensure uniqueness
        String msisdn;
        Random rnd = new Random();
        do {
            int first = 6 + rnd.nextInt(4); // 6-9
            long rest = (long)(rnd.nextDouble() * 1_000_000_000L);
            msisdn = "+91" + first + String.format("%09d", rest);
        } while (simRepo.existsByMsisdn(msisdn));
        return msisdn;
    }
}

