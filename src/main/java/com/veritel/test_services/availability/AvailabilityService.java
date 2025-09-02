// AvailabilityService.java
package com.veritel.test_services.availability;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class AvailabilityService {

  private final CoverageAreaRepository coverageRepo;
  private final AvailabilityRequestRepository reqRepo;

  public AvailabilityService(CoverageAreaRepository coverageRepo,
                             AvailabilityRequestRepository reqRepo) {
    this.coverageRepo = coverageRepo;
    this.reqRepo = reqRepo;
  }

  @Transactional
  public AvailabilityCheckResponse check(AvailabilityCheckRequest in) {
    String service = (in.getService()==null || in.getService().isBlank())
        ? "broadband" : in.getService().toLowerCase(Locale.ROOT);

    var cov = coverageRepo.findByServiceAndPincode(service, in.getPincode()).orElse(null);

    boolean isAvail = cov != null && "available".equalsIgnoreCase(cov.getStatus());
    String status   = cov != null ? cov.getStatus() : "unavailable";

    String ref = "AVB" + ThreadLocalRandom.current().nextInt(100000, 999999);

    var rec = new AvailabilityRequest();
    rec.setRefNumber(ref);
    rec.setService(service);
    rec.setPincode(in.getPincode());
    rec.setAddress(in.getAddress());
    rec.setMsisdn(normalize(in.getMsisdn()));
    rec.setEmail(in.getEmail());
    rec.setStatus(isAvail ? "available" : "waitlist");
    reqRepo.save(rec);

    var out = new AvailabilityCheckResponse();
    out.setAvailable(isAvail);
    out.setService(service);
    out.setPincode(in.getPincode());
    out.setCity(cov != null ? cov.getCity() : null);
    out.setState(cov != null ? cov.getState() : null);
    out.setStatus(status);
    out.setEtaWeeks(cov != null ? cov.getEtaWeeks() : null);
    out.setRefNumber(ref);
    out.setMessage(isAvail
        ? "Great news! Service is available in your area."
        : "We’re not live here yet. You’ve been added to the waitlist.");
    return out;
  }

  private String normalize(String raw) {
    if (raw == null || raw.isBlank()) return null;
    String s = raw.trim().replaceAll("\\s+","");
    s = s.replaceFirst("^(\\+91|91|0)","");
    return "+91" + s;
  }
}
