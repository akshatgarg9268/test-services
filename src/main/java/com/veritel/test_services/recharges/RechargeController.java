package com.veritel.test_services.recharges;

import com.veritel.test_services.recharges.RechargeRequest;
import com.veritel.test_services.recharges.RechargeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recharges")
public class RechargeController {

    private final RechargeService service;

    public RechargeController(RechargeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody RechargeRequest req) {
        return ResponseEntity.ok(service.processRecharge(req));
    }
}

