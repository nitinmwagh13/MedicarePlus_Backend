package com.example.medicareplus.repository;

import com.example.medicareplus.model.Role;
import com.example.medicareplus.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<User> userRowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setUserId(rs.getLong("user_id"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setRole(Role.valueOf(rs.getString("role")));
        user.setPhone(rs.getString("phone"));
        user.setIsActive(rs.getBoolean("is_active"));
        if (rs.getTimestamp("created_at") != null) {
            user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        }
        return user;
    };

    public Long save(User user) {
        String sql = "INSERT INTO users (full_name, email, password, role, phone, is_active) VALUES (?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole().name());
            ps.setString(5, user.getPhone());
            ps.setBoolean(6, user.getIsActive() != null ? user.getIsActive() : true);
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    public Optional<User> findByEmail(String email) {
        List<User> users = jdbcTemplate.query(
                "SELECT * FROM users WHERE email = ?",
                userRowMapper,
                email
        );
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }

    public Optional<User> findById(Long id) {
        List<User> users = jdbcTemplate.query(
                "SELECT * FROM users WHERE user_id = ?",
                userRowMapper,
                id
        );
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }
    public int updateRole(Long userId, String role) {
        String sql = "UPDATE users SET role = ? WHERE user_id = ?";
        return jdbcTemplate.update(sql, role, userId);
    }

    public int updateStatus(Long userId, boolean active) {
        String sql = "UPDATE users SET is_active = ? WHERE user_id = ?";
        return jdbcTemplate.update(sql, active, userId);
    }

    public int delete(Long userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        return jdbcTemplate.update(sql, userId);
    }
    
 // ================= COUNT METHODS =================
    public int countByRole(String role) {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE role = ?",
                Integer.class,
                role
        );
    }
 // ================= SYSTEM CONTROL =================
    public int countActiveUsers() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE is_active = 1",
            Integer.class
        );
    }

    public int updateAllDoctorsStatus(boolean active) {
        return jdbcTemplate.update(
            "UPDATE users SET is_active = ? WHERE role = 'DOCTOR'",
            active
        );
    }
    public int countAllUsers() {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users",
                Integer.class
        );
    }
    public List<User> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM users ORDER BY user_id",
                userRowMapper
        );
    }
}
