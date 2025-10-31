package com.gym.dao.impl;

import com.gym.dao.PlanDao;
import com.gym.db.Database;
import com.gym.model.MembershipPlan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlanDaoImpl implements PlanDao {
    @Override
    public MembershipPlan create(MembershipPlan plan) {
        String sql = "INSERT INTO membership_plans(name, duration_months, price, description) VALUES(?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, plan.getName());
            ps.setInt(2, plan.getDurationMonths());
            ps.setDouble(3, plan.getPrice());
            ps.setString(4, plan.getDescription());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) plan.setId(rs.getInt(1));
            }
            return plan;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(MembershipPlan plan) {
        String sql = "UPDATE membership_plans SET name=?, duration_months=?, price=?, description=? WHERE id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, plan.getName());
            ps.setInt(2, plan.getDurationMonths());
            ps.setDouble(3, plan.getPrice());
            ps.setString(4, plan.getDescription());
            ps.setInt(5, plan.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM membership_plans WHERE id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public MembershipPlan findById(int id) {
        String sql = "SELECT * FROM membership_plans WHERE id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<MembershipPlan> findAll(String searchQuery) {
        String base = "SELECT * FROM membership_plans";
        boolean has = searchQuery != null && !searchQuery.isBlank();
        String sql = has ? base + " WHERE name LIKE ? ORDER BY price" : base + " ORDER BY price";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (has) {
                String like = "%" + searchQuery.trim() + "%";
                ps.setString(1, like);
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<MembershipPlan> list = new ArrayList<>();
                while (rs.next()) list.add(map(rs));
                return list;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private MembershipPlan map(ResultSet rs) throws SQLException {
        return new MembershipPlan(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getInt("duration_months"),
            rs.getDouble("price"),
            rs.getString("description")
        );
    }
}


