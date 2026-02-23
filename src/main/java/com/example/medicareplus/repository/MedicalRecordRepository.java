package com.example.medicareplus.repository;

import com.example.medicareplus.model.MedicalRecord;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class MedicalRecordRepository {

    private final JdbcTemplate jdbcTemplate;

    public MedicalRecordRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<MedicalRecord> rowMapper = (rs, rowNum) -> {
        MedicalRecord mr = new MedicalRecord();
        mr.setRecordId(rs.getLong("record_id"));
        mr.setAppointmentId(rs.getLong("appointment_id"));
        mr.setDiagnosis(rs.getString("diagnosis"));
        mr.setPrescription(rs.getString("prescription"));
        mr.setNotes(rs.getString("notes"));
        mr.setFollowUpDate(
                rs.getDate("follow_up_date") != null ?
                        rs.getDate("follow_up_date").toLocalDate() : null
        );
        return mr;
    };

    public Long save(MedicalRecord record) {

        String sql = "INSERT INTO medical_records " +
                "(appointment_id, diagnosis, prescription, notes, follow_up_date) " +
                "VALUES (?,?,?,?,?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps =
                    con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setLong(1, record.getAppointmentId());
            ps.setString(2, record.getDiagnosis());
            ps.setString(3, record.getPrescription());
            ps.setString(4, record.getNotes());
            ps.setDate(5,
                    record.getFollowUpDate() != null ?
                            Date.valueOf(record.getFollowUpDate()) : null);

            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    public Optional<MedicalRecord> findById(Long recordId) {
        List<MedicalRecord> list = jdbcTemplate.query(
                "SELECT * FROM medical_records WHERE record_id = ?",
                rowMapper,
                recordId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    public Optional<MedicalRecord> findByAppointmentId(Long appointmentId) {
        List<MedicalRecord> list = jdbcTemplate.query(
                "SELECT * FROM medical_records WHERE appointment_id = ?",
                rowMapper,
                appointmentId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    public List<MedicalRecord> findByPatientId(Long patientId) {
        return jdbcTemplate.query(
                "SELECT * FROM medical_records ORDER BY record_id DESC",
                rowMapper
        );
    }

    public List<MedicalRecord> findByDoctorId(Long doctorId) {
        return jdbcTemplate.query(
                "SELECT * FROM medical_records ORDER BY record_id DESC",
                rowMapper
        );
    }

    public int update(MedicalRecord record) {
        String sql = "UPDATE medical_records " +
                "SET diagnosis=?, prescription=?, notes=?, follow_up_date=? " +
                "WHERE record_id=?";

        return jdbcTemplate.update(
                sql,
                record.getDiagnosis(),
                record.getPrescription(),
                record.getNotes(),
                record.getFollowUpDate() != null ?
                        Date.valueOf(record.getFollowUpDate()) : null,
                record.getRecordId()
        );
    }

    public boolean existsByAppointmentId(Long appointmentId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM medical_records WHERE appointment_id = ?",
                Integer.class,
                appointmentId
        );
        return count != null && count > 0;
    }
}
