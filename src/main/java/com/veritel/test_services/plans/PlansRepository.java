package com.veritel.test_services.plans;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlansRepository extends JpaRepository<Plan, String> {
    List<Plan> findByStatus(Plan.Status status);
    List<Plan> findByPlanType(Plan.PlanType planType);
	List<?> findTop10ByOrderByPriceAsc();
}
