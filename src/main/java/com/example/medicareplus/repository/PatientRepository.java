package com.example.medicareplus.repository;

import com.example.medicareplus.model.Patient;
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
public class PatientRepository {

    private final JdbcTemplate jdbcTemplate;

    public PatientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final String BASE_SELECT =
            "SELECT p.*, u.full_name, u.email, u.phone " +
            "FROM patients p JOIN users u ON p.user_id = u.user_id ";

    private final RowMapper<Patient> rowMapper = (rs, rowNum) -> {
        Patient p = new Patient();
        p.setPatientId(rs.getLong("patient_id"));
        p.setUserId(rs.getLong("user_id"));
        p.setDateOfBirth(rs.getDate("date_of_birth") != null ?
                rs.getDate("date_of_birth").toLocalDate() : null);
        p.setGender(rs.getString("gender"));
        p.setBloodGroup(rs.getString("blood_group"));
        p.setAddress(rs.getString("address"));
        p.setEmergencyContact(rs.getString("emergency_contact"));

        p.setFullName(rs.getString("full_name"));
        p.setEmail(rs.getString("email"));
        p.setPhone(rs.getString("phone"));

        return p;
    };

    // ✅ SAVE
    public Long save(Patient patient) {

        String sql = """
            INSERT INTO patients
            (user_id, date_of_birth, gender, blood_group, address, emergency_contact)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps =
                    con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setLong(1, patient.getUserId());
            ps.setObject(2, patient.getDateOfBirth());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getBloodGroup());
            ps.setString(5, patient.getAddress());
            ps.setString(6, patient.getEmergencyContact());

            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    // ✅ FIND ALL
    public List<Patient> findAll() {
        return jdbcTemplate.query(
                BASE_SELECT + "ORDER BY p.patient_id",
                rowMapper
        );
    }

    // ✅ FIND BY ID
    public Optional<Patient> findById(Long id) {
        List<Patient> list = jdbcTemplate.query(
                BASE_SELECT + "WHERE p.patient_id = ?",
                rowMapper,
                id
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    // ✅ FIND BY USER ID
    public Optional<Patient> findByUserId(Long userId) {
        List<Patient> list = jdbcTemplate.query(
                BASE_SELECT + "WHERE p.user_id = ?",
                rowMapper,
                userId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    // ✅ UPDATE
    public int update(Patient patient) {

        String sql = """
            UPDATE patients
            SET date_of_birth = ?, gender = ?, blood_group = ?, address = ?, emergency_contact = ?
            WHERE patient_id = ?
        """;

        return jdbcTemplate.update(sql,
                patient.getDateOfBirth(),
                patient.getGender(),
                patient.getBloodGroup(),
                patient.getAddress(),
                patient.getEmergencyContact(),
                patient.getPatientId()
        );
    }

    // ✅ DELETE
    public int delete(Long patientId) {
        return jdbcTemplate.update(
                "DELETE FROM patients WHERE patient_id = ?",
                patientId
        );
    }
}