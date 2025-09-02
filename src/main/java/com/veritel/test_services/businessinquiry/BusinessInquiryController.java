package com.veritel.test_services.businessinquiry;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/business")
public class BusinessInquiryController {

    private final BusinessInquiryService service;
    private final BusinessInquiryRepository repo;

    public BusinessInquiryController(BusinessInquiryService service, BusinessInquiryRepository repo) {
        this.service = service; this.repo = repo;
    }

    // Create (used by business.html “Tell us about your project”)
    @PostMapping("/inquiries")
    @ResponseStatus(HttpStatus.CREATED)
    public BusinessInquiryResponse create(@Valid @RequestBody CreateBusinessInquiryRequest req) {
        return service.create(req);
    }

    // List (basic filters to help QA/ops)
    @GetMapping("/inquiries")
    public List<BusinessInquiry> list(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String status
    ) {
        if (email != null && !email.isBlank())
            return repo.findTop200ByContactEmailOrderByCreatedAtDesc(email.trim());
        if (company != null && !company.isBlank())
            return repo.findTop200ByCompanyNameContainingIgnoreCaseOrderByCreatedAtDesc(company.trim());
        if (status != null && !status.isBlank())
            return repo.findTop200ByInquiryStatusOrderByCreatedAtDesc(status.trim());
        return repo.findAll();
    }
}
