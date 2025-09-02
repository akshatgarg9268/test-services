package com.veritel.test_services.customers;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;

public interface SimRepository extends JpaRepository<Sim, Long> {

    @Query("select s from Sim s where s.msisdn = :msisdn and s.simStatus = 'active'")
    Optional<Sim> findByMsisdnAndActive(String msisdn);

    boolean existsByIccid(String iccid);
    boolean existsByMsisdn(String msisdn);
    List<Sim> findByMsisdnOrderByCreatedAtDesc(String msisdn);
    List<Sim> findTop20ByOrderByCreatedAtDesc();
}





