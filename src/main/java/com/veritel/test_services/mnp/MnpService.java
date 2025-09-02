package com.veritel.test_services.mnp;

import com.veritel.test_services.customers.User;
import com.veritel.test_services.customers.UserAddress;
import com.veritel.test_services.customers.UserAddressRepository;
import com.veritel.test_services.customers.UserRepository;
import com.veritel.test_services.plans.Plan;
import com.veritel.test_services.plans.PlansRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Locale;
import java.util.Random;

@Service
public class MnpService {

    private final MnpRequestRepository mnpRepo;
    private final UserRepository userRepo;
    private final UserAddressRepository addrRepo;
    private final PlansRepository plansRepo;

    public MnpService(MnpRequestRepository mnpRepo,
                      UserRepository userRepo,
                      UserAddressRepository addrRepo,
                      PlansRepository plansRepo) {
        this.mnpRepo = mnpRepo;
        this.userRepo = userRepo;
        this.addrRepo = addrRepo;
        this.plansRepo = plansRepo;
    }

    @Transactional
    public MnpResponseDTO submit(MnpRequestDTO req) {
        validate(req);

        // ensure plan exists
        Plan plan = plansRepo.findById(req.selected_plan_id)
                .orElseThrow(() -> new IllegalArgumentException("invalid selected_plan_id"));

        // find or create user by msisdn
        User user = userRepo.findByMobileNumber(req.msisdn)
                .orElseGet(() -> {
                    User u = new User();
                    u.setMobileNumber(req.msisdn);
                    u.setFullName("Veritel User"); // placeholder
                    return userRepo.save(u);
                });

        // create a delivery address (minimal fields; city/state/pin can be defaults for now)
        UserAddress addr = new UserAddress();
        addr.setUserId(user.getId());
        addr.setAddressType("delivery");
        addr.setAddressLine1(req.address_line1);
        addr.setCity("—");
        addr.setState("—");
        addr.setPostalCode("000000");
        addr = addrRepo.save(addr);

        // persist MNP
        MnpRequest m = new MnpRequest();
        m.setRequestNumber(generateRequestNumber());
        m.setMsisdn(req.msisdn);
        m.setUserId(user.getId());
        m.setCurrentOperator(req.current_operator);
        m.setUpcCode(req.upc_code);
        m.setSelectedPlanId(plan.getPlanId());
        m.setDeliveryAddressId(addr.getId());
        m.setStatus("submitted");
        m = mnpRepo.save(m);

        // response for UI/app.py
        MnpResponseDTO out = new MnpResponseDTO();
        out.mnp_id = String.valueOf(m.getId());
        out.request_number = m.getRequestNumber();
        out.msisdn = m.getMsisdn();
        out.status = m.getStatus();
        out.created_at = OffsetDateTime.now(ZoneOffset.UTC).toString();
        return out;
    }

    private void validate(MnpRequestDTO r) {
        if (r == null) throw new IllegalArgumentException("body required");
        if (isBlank(r.msisdn) || isBlank(r.current_operator) || isBlank(r.upc_code)
                || isBlank(r.selected_plan_id) || isBlank(r.address_line1))
            throw new IllegalArgumentException("msisdn, current_operator, upc_code, selected_plan_id, address_line1 required");
        if (r.upc_code.length() != 8)
            throw new IllegalArgumentException("upc_code must be 8 characters"); // UI expects this 
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

    private String generateRequestNumber() {
        // like the Flask mock: simple incremental-ish number “200000 + n” vibe
        // we’ll just create a random 6-digit prefixed with '2'
        int n = 200000 + new Random().nextInt(700000);
        return String.format(Locale.ROOT, "%d", n);
    }
}

