package com.gym.dao;

import com.gym.model.MembershipPlan;
import java.util.List;

public interface PlanDao {
    MembershipPlan create(MembershipPlan plan);
    void update(MembershipPlan plan);
    void delete(int id);
    MembershipPlan findById(int id);
    List<MembershipPlan> findAll(String searchQuery);
}


