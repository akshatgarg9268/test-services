package com.veritel.test_services.support;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/support-tickets")
public class SupportTicketController {

    private final SupportTicketService service;

    public SupportTicketController(SupportTicketService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody SupportTicketRequest req) {
        return ResponseEntity.status(201).body(service.create(req));
    }
}
