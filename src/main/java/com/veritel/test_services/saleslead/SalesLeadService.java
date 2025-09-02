package com.veritel.test_services.saleslead;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.HexFormat;

@Service
public class SalesLeadService {

  private final SalesLeadRepository repo;
  private static final SecureRandom RNG = new SecureRandom();
  private static final HexFormat HEX = HexFormat.of();

  public SalesLeadService(SalesLeadRepository repo) { this.repo = repo; }

  private String nextRef() {
    // SL-YYYYMMDD-AB12 style, unique
    String date = LocalDate.now().toString().replace("-", "");
    String ref;
    do {
      byte[] b = new byte[2]; RNG.nextBytes(b);
      ref = "SL-" + date + "-" + HEX.formatHex(b).toUpperCase();
    } while (repo.existsByRefNumber(ref));
    return ref;
  }

  @Transactional
  public SalesLeadResponse create(CreateSalesLeadRequest r) {
    SalesLead sl = new SalesLead();
    sl.setRefNumber(nextRef());
    sl.setSource(r.source);
    sl.setName(r.name.trim());
    sl.setEmail(r.email.trim());
    sl.setPhone(r.phone);
    sl.setNeed(r.need);
    sl.setMessage(r.message);
    sl.setFromPage(r.from_page == null ? "/business" : r.from_page);
    sl.setStatus("new");
    SalesLead saved = repo.save(sl);
    return new SalesLeadResponse(saved.getRefNumber(), saved.getStatus(), saved.getCreatedAt());
  }
}
