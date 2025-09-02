package com.veritel.test_services.recharges;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RechargeRepository extends JpaRepository<Recharge, Long> {
    boolean existsByTransactionId(String txId);
    List<Recharge> findByMsisdnOrderByCreatedAtDesc(String msisdn);
}


