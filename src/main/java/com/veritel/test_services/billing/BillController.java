package com.veritel.test_services.billing;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillService service;
    public BillController(BillService service) { this.service = service; }

    // GET /api/bills?msisdn=+911234567890
    @GetMapping
    public ResponseEntity<?> getBill(@RequestParam("msisdn") String msisdn) {
        return ResponseEntity.ok(service.getBillByMsisdn(msisdn));
    }
}

