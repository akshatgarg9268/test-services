package com.veritel.test_services.availability;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

  private final AvailabilityService availabilityService;
  public AvailabilityController(AvailabilityService availabilityService){
    this.availabilityService = availabilityService;
  }

  @PostMapping
  public ResponseEntity<AvailabilityCheckResponse> check(@Valid @RequestBody AvailabilityCheckRequest req) {
    return ResponseEntity.ok(availabilityService.check(req));
  }

  @GetMapping
  public ResponseEntity<AvailabilityCheckResponse> checkGet(@RequestParam String pincode,
                                                            @RequestParam(defaultValue="broadband") String svc) {
    var r = new AvailabilityCheckRequest();
    r.setPincode(pincode);
    r.setService(svc);
    return ResponseEntity.ok(availabilityService.check(r));
  }
}
