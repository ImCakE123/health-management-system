package com.gym.dao;

public interface StatsDao {
    int countMembersRegisteredLast7Days();
    int countMembersRegisteredThisMonth();
    int countMembersWithExpiredPlans();
}


