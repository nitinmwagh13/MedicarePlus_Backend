package com.example.medicareplus.repository;

import com.example.medicareplus.model.SuperAdmin;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SuperAdminRepository {

    private final JdbcTemplate jdbcTemplate;

    public SuperAdminRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<SuperAdmin> rowMapper = (rs, rowNum) -> {
        SuperAdmin sa = new SuperAdmin();
        sa.setSuperAdminId(rs.getLong("super_admin_id"));
        sa.setUserId(rs.getLong("user_id"));
        sa.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return sa;
    };

    public Optional<SuperAdmin> findByUserId(Long userId) {
        List<SuperAdmin> list = jdbcTemplate.query(
                "SELECT * FROM super_admins WHERE user_id = ?",
                rowMapper,
                userId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }
}