package com.veritel.test_services.simorders;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sim-orders")
public class SimOrderController {

    private final SimOrderService service;

    public SimOrderController(SimOrderService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody SimOrderRequest req) {
        var resp = service.create(req);
        return ResponseEntity.status(201).body(resp);
    }
}
