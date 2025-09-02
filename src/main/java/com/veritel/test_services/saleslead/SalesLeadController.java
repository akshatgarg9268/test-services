package com.veritel.test_services.saleslead;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SalesLeadController {

  private final SalesLeadService svc;
  private final SalesLeadRepository repo;

  public SalesLeadController(SalesLeadService svc, SalesLeadRepository repo) {
    this.svc = svc; this.repo = repo;
  }

  @PostMapping("/sales-leads")
  @ResponseStatus(HttpStatus.CREATED)
  public SalesLeadResponse create(@Valid @RequestBody CreateSalesLeadRequest req) {
    return svc.create(req);
  }

  @GetMapping("/sales-leads")
  public List<SalesLead> list(@RequestParam(required = false) String email,
                              @RequestParam(required = false) String status) {
    if (email != null && !email.isBlank()) return repo.findTop200ByEmailOrderByCreatedAtDesc(email.trim());
    if (status != null && !status.isBlank()) return repo.findTop200ByStatusOrderByCreatedAtDesc(status.trim());
    return repo.findAll();
  }
}

