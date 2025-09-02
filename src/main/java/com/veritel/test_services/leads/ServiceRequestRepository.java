package com.veritel.test_services.leads;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
    List<ServiceRequest> findByMsisdnOrderByCreatedAtDesc(String msisdn);
}
