package com.veritel.test_services.plans;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
@CrossOrigin(origins = "*") // allow frontend
public class PlansController {
    private final PlansService plansService;

    public PlansController(PlansService plansService) {
        this.plansService = plansService;
    }

    @GetMapping
    public List<Plan> getAllPlans() {
        return plansService.getAllPlans();
    }

    @GetMapping("/{id}")
    public Plan getPlanById(@PathVariable String id) {
        return plansService.getPlanById(id);
    }

    @GetMapping("/type/{type}")
    public List<Plan> getPlansByType(@PathVariable Plan.PlanType type) {
        return plansService.getPlansByType(type);
    }
}
