package com.planmgmt.service;

import com.planmgmt.model.Plan;
import com.planmgmt.repository.PlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanService {
    private final PlanRepository planRepository;

    public Plan createPlan(Plan plan) {
        return planRepository.save(plan);
    }

    public List<Plan> getAllActivePlans() {
        return planRepository.findByIsActiveTrue();
    }

    public Plan getPlanById(Long id) {
        return planRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new RuntimeException("Plan not found"));
    }

    public Plan updatePlan(Long id, Plan planDetails) {
        Plan plan = getPlanById(id);
        plan.setName(planDetails.getName());
        plan.setDescription(planDetails.getDescription());
        plan.setPrice(planDetails.getPrice());
        plan.setDuration(planDetails.getDuration());
        plan.setFeatures(planDetails.getFeatures());
        plan.setUpdatedAt(LocalDateTime.now()); // ✅ FIXED
        return planRepository.save(plan);
    }

    public void deletePlan(Long id) {
        Plan plan = getPlanById(id);
        plan.setActive(false); // ✅ FIXED
        planRepository.save(plan);
    }
}
