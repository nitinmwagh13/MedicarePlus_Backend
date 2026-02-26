//package com.example.medicareplus.repository;
//
//import com.example.medicareplus.model.Billing;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.core.RowMapper;
//import org.springframework.jdbc.support.GeneratedKeyHolder;
//import org.springframework.jdbc.support.KeyHolder;
//import org.springframework.stereotype.Repository;
//
//import java.math.BigDecimal;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class BillingRepository {
//
//    private final JdbcTemplate jdbcTemplate;
//
//    public BillingRepository(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    private final RowMapper<Billing> rowMapper = (rs, rowNum) -> {
//        Billing b = new Billing();
//        b.setBillId(rs.getLong("bill_id"));
//        b.setAppointmentId(rs.getLong("appointment_id"));
//        b.setAmount(rs.getBigDecimal("amount"));
//        b.setPaymentStatus(rs.getString("payment_status"));
//        b.setPaymentMethod(rs.getString("payment_method"));
//        return b;
//    };
//
//    public Long save(Billing billing) {
//        String sql = "INSERT INTO billing (appointment_id, amount, payment_status, payment_method) VALUES (?,?,?,?)";
//        KeyHolder keyHolder = new GeneratedKeyHolder();
//
//        jdbcTemplate.update(con -> {
//            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
//            ps.setLong(1, billing.getAppointmentId());
//            ps.setBigDecimal(2, billing.getAmount());
//            ps.setString(3, "PENDING");
//            ps.setString(4, "CASH");
//            return ps;
//        }, keyHolder);
//
//        return keyHolder.getKey().longValue();
//    }
// // ================= FIND BY PATIENT =================
//    public List<Billing> findByPatientId(Long patientId) {
//        String sql = """
//            SELECT b.* FROM billing b
//            JOIN appointments a ON b.appointment_id = a.appointment_id
//            WHERE a.patient_id = ?
//            ORDER BY b.bill_id DESC
//            """;
//
//        return jdbcTemplate.query(sql, rowMapper, patientId);
//    }
//    public Optional<Billing> findById(Long billId) {
//        List<Billing> list = jdbcTemplate.query(
//                "SELECT * FROM billing WHERE bill_id = ?",
//                rowMapper,
//                billId
//        );
//        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
//    }
// // ================= TOTAL BILLING =================
//    public java.math.BigDecimal getTotalBillingAmount() {
//        return jdbcTemplate.queryForObject(
//                "SELECT IFNULL(SUM(amount),0) FROM billing WHERE payment_status = 'PAID'",
//                java.math.BigDecimal.class
//        );
//    }
//
//    public List<Billing> findAll() {
//        return jdbcTemplate.query(
//                "SELECT * FROM billing ORDER BY bill_id DESC",
//                rowMapper
//        );
//    }
//
//    public int updatePaymentStatus(Long billId, String status, String method) {
//        String sql = """
//            UPDATE billing 
//            SET payment_status = ?, 
//                payment_method = ?, 
//                payment_date = IF(? = 'PAID', NOW(), payment_date)
//            WHERE bill_id = ?
//            """;
//
//        return jdbcTemplate.update(sql, status, method, status, billId);
//    }
//}
package com.example.medicareplus.repository;

import com.example.medicareplus.model.Billing;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class BillingRepository {

    private final JdbcTemplate jdbcTemplate;

    public BillingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Billing> rowMapper = (rs, rowNum) -> {
        Billing b = new Billing();
        b.setBillId(rs.getLong("bill_id"));
        b.setAppointmentId(rs.getLong("appointment_id"));
        b.setAmount(rs.getBigDecimal("amount"));
        b.setPaymentStatus(rs.getString("payment_status"));
        b.setPaymentMethod(rs.getString("payment_method"));
        b.setPaymentDate(
                rs.getTimestamp("payment_date") != null
                        ? rs.getTimestamp("payment_date").toLocalDateTime()
                        : null
        );
        b.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return b;
    };

    // ================= CREATE BILL IF NOT EXISTS =================
    public void createBillIfNotExists(Long appointmentId, BigDecimal amount) {

        String checkSql = "SELECT COUNT(*) FROM billing WHERE appointment_id = ?";
        Integer count = jdbcTemplate.queryForObject(checkSql, Integer.class, appointmentId);

        if (count != null && count == 0) {

            String insertSql = """
                INSERT INTO billing (appointment_id, amount, payment_status, payment_method)
                VALUES (?, ?, 'PENDING', 'CASH')
            """;

            jdbcTemplate.update(insertSql, appointmentId, amount);
        }
    }

    // ================= FIND BY ID =================
    public Optional<Billing> findById(Long billId) {
        List<Billing> list = jdbcTemplate.query(
                "SELECT * FROM billing WHERE bill_id = ?",
                rowMapper,
                billId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    // ================= FIND BY APPOINTMENT =================
    public Optional<Billing> findByAppointmentId(Long appointmentId) {
        List<Billing> list = jdbcTemplate.query(
                "SELECT * FROM billing WHERE appointment_id = ?",
                rowMapper,
                appointmentId
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    // ================= FIND BY PATIENT =================
    public List<Billing> findByPatientId(Long patientId) {

        String sql = """
            SELECT b.* FROM billing b
            JOIN appointments a ON b.appointment_id = a.appointment_id
            WHERE a.patient_id = ?
            ORDER BY b.created_at DESC
        """;

        return jdbcTemplate.query(sql, rowMapper, patientId);
    }

    // ================= FIND ALL =================
    public List<Billing> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM billing ORDER BY created_at DESC",
                rowMapper
        );
    }

    // ================= UPDATE PAYMENT =================
    public void updatePaymentStatus(Long billId,
                                    String status,
                                    String method,
                                    LocalDateTime paymentDate) {

        String sql = """
            UPDATE billing
            SET payment_status = ?,
                payment_method = ?,
                payment_date = ?
            WHERE bill_id = ?
        """;

        jdbcTemplate.update(sql,
                status,
                method,
                Timestamp.valueOf(paymentDate),
                billId);
    }

    // ================= TOTAL REVENUE =================
    public BigDecimal getTotalBillingAmount() {
        return jdbcTemplate.queryForObject(
                "SELECT IFNULL(SUM(amount),0) FROM billing WHERE payment_status='PAID'",
                BigDecimal.class
        );
    }
}