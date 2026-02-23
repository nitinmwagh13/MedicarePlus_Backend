

package com.example.medicareplus.repository;

import com.example.medicareplus.model.Appointment;
import com.example.medicareplus.model.AppointmentStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;
import java.util.Optional;

@Repository
public class AppointmentRepository {

    private final JdbcTemplate jdbcTemplate;

    public AppointmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Appointment> rowMapper = (rs, rowNum) -> {
        Appointment a = new Appointment();
        a.setAppointmentId(rs.getLong("appointment_id"));
        a.setPatientId(rs.getLong("patient_id"));
        a.setDoctorId(rs.getLong("doctor_id"));
        a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
        a.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());
        a.setStatus(AppointmentStatus.valueOf(rs.getString("status")));
        a.setReason(rs.getString("reason"));
        return a;
    };

    // ================= SAVE =================
    public Long save(Appointment apt) {

        String sql = """
                INSERT INTO appointments
                (patient_id, doctor_id, appointment_date, appointment_time, status, reason)
                VALUES (?,?,?,?,?,?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps =
                    con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, apt.getPatientId());
            ps.setLong(2, apt.getDoctorId());
            ps.setDate(3, Date.valueOf(apt.getAppointmentDate()));
            ps.setTime(4, Time.valueOf(apt.getAppointmentTime()));
            ps.setString(5, AppointmentStatus.PENDING.name());
            ps.setString(6, apt.getReason());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    // ================= FIND METHODS =================
    public Optional<Appointment> findById(Long id) {
        List<Appointment> list = jdbcTemplate.query(
                "SELECT * FROM appointments WHERE appointment_id = ?",
                rowMapper,
                id
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    public List<Appointment> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM appointments ORDER BY appointment_date DESC",
                rowMapper
        );
    }

    public List<Appointment> findByPatientId(Long patientId) {
        return jdbcTemplate.query(
                "SELECT * FROM appointments WHERE patient_id = ? ORDER BY appointment_date DESC",
                rowMapper,
                patientId
        );
    }

    public List<Appointment> findByDoctorId(Long doctorId) {
        return jdbcTemplate.query(
                "SELECT * FROM appointments WHERE doctor_id = ? ORDER BY appointment_date DESC",
                rowMapper,
                doctorId
        );
    }

    // ================= UPDATE STATUS =================
    public int updateStatus(Long appointmentId, String status) {
        return jdbcTemplate.update(
                "UPDATE appointments SET status = ? WHERE appointment_id = ?",
                status,
                appointmentId
        );
    }

    // ================= COUNT METHODS (NEW) =================
    public int countAll() {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM appointments",
                Integer.class
        );
    }

    public int countByStatus(String status) {
        return jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM appointments WHERE status = ?",
                Integer.class,
                status
        );
    }
}