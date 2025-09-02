package com.veritel.test_services.mnp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MnpRequestRepository extends JpaRepository<MnpRequest, Long> { 

List<MnpRequest> findByMsisdnOrderBySubmittedAtDesc(String msisdn);
}
