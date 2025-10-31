package com.gym.dao.impl;

import com.gym.dao.MemberDao;
import com.gym.db.Database;
import com.gym.model.Member;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberDaoImpl implements MemberDao {
    @Override
    public Member create(Member member) {
        String sql = "INSERT INTO members(full_name, phone, email, plan_id, start_date, end_date) VALUES(?,?,?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, member.getFullName());
            ps.setString(2, member.getPhone());
            ps.setString(3, member.getEmail());
            if (member.getPlanId() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, member.getPlanId());
            ps.setString(5, member.getStartDate() == null ? null : member.getStartDate().toString());
            ps.setString(6, member.getEndDate() == null ? null : member.getEndDate().toString());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) member.setId(rs.getInt(1));
            }
            return member;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Member member) {
        String sql = "UPDATE members SET full_name=?, phone=?, email=?, plan_id=?, start_date=?, end_date=? WHERE id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, member.getFullName());
            ps.setString(2, member.getPhone());
            ps.setString(3, member.getEmail());
            if (member.getPlanId() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, member.getPlanId());
            ps.setString(5, member.getStartDate() == null ? null : member.getStartDate().toString());
            ps.setString(6, member.getEndDate() == null ? null : member.getEndDate().toString());
            ps.setInt(7, member.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM members WHERE id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Member findById(int id) {
        String sql = "SELECT * FROM members WHERE id=?";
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
    public List<Member> findAll(String searchQuery) {
        String base = "SELECT * FROM members";
        boolean has = searchQuery != null && !searchQuery.isBlank();
        String sql = has ? base + " WHERE full_name LIKE ? OR phone LIKE ? OR email LIKE ? ORDER BY id DESC" : base + " ORDER BY id DESC";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (has) {
                String like = "%" + searchQuery.trim() + "%";
                ps.setString(1, like);
                ps.setString(2, like);
                ps.setString(3, like);
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<Member> list = new ArrayList<>();
                while (rs.next()) list.add(map(rs));
                return list;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Member map(ResultSet rs) throws SQLException {
        Member m = new Member();
        m.setId(rs.getInt("id"));
        m.setFullName(rs.getString("full_name"));
        m.setPhone(rs.getString("phone"));
        m.setEmail(rs.getString("email"));
        int planVal = rs.getInt("plan_id");
        m.setPlanId(rs.wasNull() ? null : planVal);
        String sd = rs.getString("start_date");
        String ed = rs.getString("end_date");
        m.setStartDate(sd == null ? null : LocalDate.parse(sd));
        m.setEndDate(ed == null ? null : LocalDate.parse(ed));
        return m;
    }
}


