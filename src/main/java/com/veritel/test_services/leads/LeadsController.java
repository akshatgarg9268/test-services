package com.veritel.test_services.leads;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leads")
public class LeadsController {

    private final LeadsService service;
    private final ServiceRequestRepository repo;

    public LeadsController(LeadsService service, ServiceRequestRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody LeadRequestDTO req) {
        return ResponseEntity.status(201).body(service.create(req));
    }

    // optional: simple listing to show on dashboards or for tracking by msisdn
    @GetMapping
    public ResponseEntity<List<ServiceRequest>> list(@RequestParam(required = false) String msisdn) {
        if (msisdn == null || msisdn.isBlank()) return ResponseEntity.ok(repo.findAll());
        return ResponseEntity.ok(repo.findByMsisdnOrderByCreatedAtDesc(msisdn));
    }
}
