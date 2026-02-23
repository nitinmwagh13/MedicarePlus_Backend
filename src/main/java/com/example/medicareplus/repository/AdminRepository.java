package com.example.medicareplus.repository;

import com.example.medicareplus.model.Admin;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AdminRepository {

    private final JdbcTemplate jdbcTemplate;

    public AdminRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Admin> rowMapper = (rs, rowNum) -> {
        Admin admin = new Admin();
        admin.setAdminId(rs.getLong("admin_id"));
        admin.setUserId(rs.getLong("user_id"));
        admin.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return admin;
    };

    public void save(Long userId) {
        String sql = "INSERT INTO admins (user_id) VALUES (?)";
        jdbcTemplate.update(sql, userId);
    }
    public void deleteByUserId(Long userId) {
        jdbcTemplate.update("DELETE FROM admins WHERE user_id = ?", userId);
    }

    public Optional<Admin> findByUserId(Long userId) {
        List<Admin> list = jdbcTemplate.query(
                "SELECT * FROM admins WHERE user_id = ?",
                rowMapper,
                userId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }
}