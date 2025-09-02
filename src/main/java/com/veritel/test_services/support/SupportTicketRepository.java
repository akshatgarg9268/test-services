package com.veritel.test_services.support;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {


List<SupportTicket> findByMsisdnOrderByCreatedAtDesc(String msisdn);
}