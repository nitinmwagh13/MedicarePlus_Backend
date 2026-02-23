package com.example.medicareplus.repository;

import com.example.medicareplus.model.Doctor;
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
public class DoctorRepository {

    private final JdbcTemplate jdbcTemplate;

    public DoctorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Doctor> doctorRowMapper = (rs, rowNum) -> {
        Doctor d = new Doctor();
        d.setDoctorId(rs.getLong("doctor_id"));
        d.setUserId(rs.getLong("user_id"));
        d.setSpecialization(rs.getString("specialization"));
        d.setExperienceYears(rs.getInt("experience_years"));
        d.setConsultationFee(rs.getBigDecimal("consultation_fee"));
        d.setAvailabilityStatus(rs.getBoolean("availability_status"));
        d.setBio(rs.getString("bio"));
        d.setFullName(rs.getString("full_name"));
        d.setEmail(rs.getString("email"));
        d.setPhone(rs.getString("phone"));
        return d;
    };
    public int delete(Long doctorId) {
        return jdbcTemplate.update(
                "DELETE FROM doctors WHERE doctor_id = ?",
                doctorId
        );
    }

    private static final String BASE_SELECT =
            "SELECT d.*, u.full_name, u.email, u.phone " +
            "FROM doctors d JOIN users u ON d.user_id = u.user_id ";

    // ✅ SAVE METHOD
    public Long save(Doctor doctor) {

        String sql = "INSERT INTO doctors (user_id, specialization, experience_years, consultation_fee, availability_status, bio) VALUES (?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, doctor.getUserId());
            ps.setString(2, doctor.getSpecialization());
            ps.setInt(3, doctor.getExperienceYears());
            ps.setBigDecimal(4, doctor.getConsultationFee());
            ps.setBoolean(5, doctor.getAvailabilityStatus());
            ps.setString(6, doctor.getBio());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }
    public int update(Doctor doctor) {
        String sql = """
            UPDATE doctors
            SET specialization = ?, experience_years = ?, consultation_fee = ?,
                availability_status = ?, bio = ?
            WHERE doctor_id = ?
        """;

        return jdbcTemplate.update(sql,
                doctor.getSpecialization(),
                doctor.getExperienceYears(),
                doctor.getConsultationFee(),
                doctor.getAvailabilityStatus(),
                doctor.getBio(),
                doctor.getDoctorId()
        );
    }
    public Optional<Doctor> findById(Long id) {
        List<Doctor> list = jdbcTemplate.query(
                BASE_SELECT + "WHERE d.doctor_id = ?",
                doctorRowMapper,
                id
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    public List<Doctor> findAll() {
        return jdbcTemplate.query(
                BASE_SELECT + "ORDER BY d.doctor_id",
                doctorRowMapper
        );
    }
}
