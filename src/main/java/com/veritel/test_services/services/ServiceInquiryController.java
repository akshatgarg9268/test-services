package com.veritel.test_services.services;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/services/inquiries")
@CrossOrigin(origins = "*")
public class ServiceInquiryController {
    private final ServiceInquiryService inquiryService;

    public ServiceInquiryController(ServiceInquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @GetMapping
    public List<ServiceInquiry> getAllInquiries() {
        return inquiryService.getAllInquiries();
    }

    // use String instead of Long
    @GetMapping("/{inquiryNumber}")
    public ServiceInquiry getInquiryById(@PathVariable String inquiryNumber) {
        return inquiryService.getInquiryById(inquiryNumber);
    }

    @GetMapping("/customer/{customerId}")
    public List<ServiceInquiry> getInquiriesByCustomer(@PathVariable Long customerId) {
        return inquiryService.getInquiriesByCustomer(customerId);
    }

    @PostMapping
    public ServiceInquiry createInquiry(@RequestBody ServiceInquiry inquiry) {
        return inquiryService.createInquiry(inquiry);
    }

    // use String instead of Long
    @PutMapping("/{inquiryNumber}")
    public ServiceInquiry updateInquiry(@PathVariable String inquiryNumber,
                                        @RequestBody ServiceInquiry updated) {
        return inquiryService.updateInquiry(inquiryNumber, updated);
    }
}
