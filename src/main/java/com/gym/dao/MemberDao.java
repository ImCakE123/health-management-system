package com.gym.dao;

import com.gym.model.Member;
import java.util.List;

public interface MemberDao {
    Member create(Member member);
    void update(Member member);
    void delete(int id);
    Member findById(int id);
    List<Member> findAll(String searchQuery);
}


