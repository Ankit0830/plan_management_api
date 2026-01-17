package com.planmgmt.repository;

import com.planmgmt.model.UserPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface UserPlanRepository extends JpaRepository<UserPlan,Long> {
    List<UserPlan> findByUserIdAndIsActiveTrue(Long userId);
    Optional<UserPlan> findByUserIdAndPlanIdAndIsActiveTrue(Long userId, Long planId);
    List<UserPlan> findByUserId(Long userId);
}
