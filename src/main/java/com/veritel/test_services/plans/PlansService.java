package com.veritel.test_services.plans;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlansService {
    private final PlansRepository plansRepository;

    public PlansService(PlansRepository plansRepository) {
        this.plansRepository = plansRepository;
    }

    public List<Plan> getAllPlans() {
        return plansRepository.findByStatus(Plan.Status.active);
    }

    public Plan getPlanById(String planId) {
        return plansRepository.findById(planId).orElse(null);
    }

    public List<Plan> getPlansByType(Plan.PlanType type) {
        return plansRepository.findByPlanType(type);
    }
}
