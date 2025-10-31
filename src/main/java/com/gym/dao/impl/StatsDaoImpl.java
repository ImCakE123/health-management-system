package com.gym.dao.impl;

import com.gym.dao.StatsDao;
import com.gym.db.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatsDaoImpl implements StatsDao {
    @Override
    public int countMembersRegisteredLast7Days() {
        String sql = "SELECT COUNT(*) FROM members WHERE start_date IS NOT NULL AND date(start_date) >= date('now','-6 days')";
        return singleInt(sql);
    }

    @Override
    public int countMembersRegisteredThisMonth() {
        String sql = "SELECT COUNT(*) FROM members WHERE start_date IS NOT NULL AND date(start_date) >= date('now','start of month')";
        return singleInt(sql);
    }

    @Override
    public int countMembersWithExpiredPlans() {
        String sql = "SELECT COUNT(*) FROM members WHERE end_date IS NOT NULL AND date(end_date) < date('now')";
        return singleInt(sql);
    }

    private int singleInt(String sql) {
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


