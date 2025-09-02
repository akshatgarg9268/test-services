package com.veritel.test_services.services;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceInquiryService {
    private final ServiceInquiryRepository inquiryRepository;

    public ServiceInquiryService(ServiceInquiryRepository inquiryRepository) {
        this.inquiryRepository = inquiryRepository;
    }

    public List<ServiceInquiry> getAllInquiries() {
        return inquiryRepository.findAll();
    }

    // use String instead of Long for inquiryNumber
    public ServiceInquiry getInquiryById(String inquiryNumber) {
        return inquiryRepository.findById(inquiryNumber).orElse(null);
    }

    public List<ServiceInquiry> getInquiriesByCustomer(Long customerId) {
        return inquiryRepository.findByCustomerId(customerId);
    }

    public ServiceInquiry createInquiry(ServiceInquiry inquiry) {
        return inquiryRepository.save(inquiry);
    }

    public ServiceInquiry updateInquiry(String inquiryNumber, ServiceInquiry updated) {
        ServiceInquiry existing = inquiryRepository.findById(inquiryNumber).orElse(null);
        if (existing != null) {
            existing.setStatus(updated.getStatus());
            existing.setPriority(updated.getPriority());
            existing.setUpdatedAt(updated.getUpdatedAt());
            return inquiryRepository.save(existing);
        }
        return null;
    }
}
