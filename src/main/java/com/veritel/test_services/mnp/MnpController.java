package com.veritel.test_services.mnp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mnp-requests")
public class MnpController {

    private final MnpService service;
    public MnpController(MnpService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody MnpRequestDTO req) {
        return ResponseEntity.status(201).body(service.submit(req));
    }
}
