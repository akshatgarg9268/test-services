package com.veritel.test_services.saleslead;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalesLeadRepository extends JpaRepository<SalesLead, Long> {
  boolean existsByRefNumber(String refNumber);
  List<SalesLead> findTop200ByEmailOrderByCreatedAtDesc(String email);
  List<SalesLead> findTop200ByStatusOrderByCreatedAtDesc(String status);
}
