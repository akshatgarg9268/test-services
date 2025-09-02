package com.veritel.test_services.services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ServiceInquiryRepository extends JpaRepository<ServiceInquiry, String> {
    List<ServiceInquiry> findByCustomerId(Long customerId);
    List<ServiceInquiry> findByStatus(String status);
}
