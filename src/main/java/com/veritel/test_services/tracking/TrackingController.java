package com.veritel.test_services.tracking;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class TrackingController {

    private final TrackingService service;
    public TrackingController(TrackingService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<TrackingItem>> list(@RequestParam(required = false) String msisdn) {
        return ResponseEntity.ok(service.aggregate(msisdn));
    }
}
