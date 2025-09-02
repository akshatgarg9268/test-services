package com.veritel.test_services.businessinquiry;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BusinessInquiryRepository extends JpaRepository<BusinessInquiry, Long> {
    List<BusinessInquiry> findTop200ByContactEmailOrderByCreatedAtDesc(String contactEmail);
    List<BusinessInquiry> findTop200ByCompanyNameContainingIgnoreCaseOrderByCreatedAtDesc(String companyName);
    List<BusinessInquiry> findTop200ByInquiryStatusOrderByCreatedAtDesc(String inquiryStatus);
    boolean existsByInquiryNumber(String inquiryNumber);
}

