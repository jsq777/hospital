package com.hospital.dao;

import com.hospital.entity.MedicalRecord;
import com.hospital.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.hospital.entity.Patient;
import com.hospital.entity.Doctor;
/**
 * 病历数据访问对象
 */
public class MedicalRecordDAO implements BaseDAO<MedicalRecord> {

    @Override
    public boolean save(MedicalRecord record) {
        String sql = "INSERT INTO medical_records (" +
                "record_no, patient_id, doctor_id, appointment_id, diagnosis_date, " +
                "chief_complaint, present_illness, past_history, " +
                "physical_examination, diagnosis, treatment_plan, " +
                "prescription, notes, follow_up_date, status" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, record.getRecordNo());
            pstmt.setInt(2, record.getPatientId());
            pstmt.setInt(3, record.getDoctorId());
            pstmt.setObject(4, record.getAppointmentId(), Types.INTEGER);
            pstmt.setDate(5, Date.valueOf(record.getDiagnosisDate()));
            pstmt.setString(6, record.getChiefComplaint());
            pstmt.setString(7, record.getPresentIllness());
            pstmt.setString(8, record.getPastHistory());
            pstmt.setString(9, record.getPhysicalExamination());
            pstmt.setString(10, record.getDiagnosis());
            pstmt.setString(11, record.getTreatmentPlan());
            pstmt.setString(12, record.getPrescription());
            pstmt.setString(13, record.getNotes());
            pstmt.setObject(14, record.getFollowUpDate());
            pstmt.setString(15, record.getStatus() != null ? record.getStatus() : "初诊");

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("保存病历信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean update(MedicalRecord record) {
        String sql = "UPDATE medical_records SET record_no=?, patient_id=?, doctor_id=?, appointment_id=?, " +
                    "diagnosis_date=?, chief_complaint=?, present_illness=?, past_history=?, " +
                    "physical_examination=?, diagnosis=?, treatment_plan=?, prescription=?, notes=?, " +
                    "follow_up_date=?, status=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, record.getRecordNo());
            pstmt.setInt(2, record.getPatientId());
            pstmt.setInt(3, record.getDoctorId());
            pstmt.setObject(4, record.getAppointmentId(), Types.INTEGER);
            pstmt.setDate(5, Date.valueOf(record.getDiagnosisDate()));
            pstmt.setString(6, record.getChiefComplaint());
            pstmt.setString(7, record.getPresentIllness());
            pstmt.setString(8, record.getPastHistory());
            pstmt.setString(9, record.getPhysicalExamination());
            pstmt.setString(10, record.getDiagnosis());
            pstmt.setString(11, record.getTreatmentPlan());
            pstmt.setString(12, record.getPrescription());
            pstmt.setString(13, record.getNotes());
            pstmt.setObject(14, record.getFollowUpDate());
            pstmt.setString(15, record.getStatus());
            pstmt.setInt(16, record.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("更新病历信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM medical_records WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("删除病历信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public MedicalRecord findById(Integer id) {
        String sql = "SELECT mr.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM medical_records mr " +
                    "LEFT JOIN patients p ON mr.patient_id = p.id " +
                    "LEFT JOIN doctors d ON mr.doctor_id = d.id " +
                    "WHERE mr.id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("查询病历信息失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    @Override
    public List<MedicalRecord> findAll() {
        String sql = "SELECT mr.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM medical_records mr " +
                    "LEFT JOIN patients p ON mr.patient_id = p.id " +
                    "LEFT JOIN doctors d ON mr.doctor_id = d.id " +
                    "ORDER BY mr.diagnosis_date DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<MedicalRecord> records = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                records.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("查询所有病历信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        
        return records;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM medical_records";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e) {
            System.err.println("统计病历数量失败: " + e.getMessage());
            return 0;
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
    }

    /**
     * 根据病历编号查询病历
     */
    public MedicalRecord findByRecordNo(String recordNo) {
        String sql = "SELECT mr.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM medical_records mr " +
                    "LEFT JOIN patients p ON mr.patient_id = p.id " +
                    "LEFT JOIN doctors d ON mr.doctor_id = d.id " +
                    "WHERE mr.record_no=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, recordNo);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("根据病历编号查询病历失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 根据患者ID查询病历
     */
    public List<MedicalRecord> findByPatientId(Integer patientId) {
        String sql = "SELECT mr.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM medical_records mr " +
                    "LEFT JOIN patients p ON mr.patient_id = p.id " +
                    "LEFT JOIN doctors d ON mr.doctor_id = d.id " +
                    "WHERE mr.patient_id=? ORDER BY mr.diagnosis_date DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<MedicalRecord> records = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, patientId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                records.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据患者ID查询病历失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return records;
    }

    /**
     * 根据医生ID查询病历
     */
    public List<MedicalRecord> findByDoctorId(Integer doctorId) {
        String sql = "SELECT mr.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM medical_records mr " +
                    "LEFT JOIN patients p ON mr.patient_id = p.id " +
                    "LEFT JOIN doctors d ON mr.doctor_id = d.id " +
                    "WHERE mr.doctor_id=? ORDER BY mr.diagnosis_date DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<MedicalRecord> records = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, doctorId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                records.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据医生ID查询病历失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return records;
    }

    /**
     * 根据日期查询病历
     */
    public List<MedicalRecord> findByDate(LocalDate date) {
        String sql = "SELECT mr.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM medical_records mr " +
                    "LEFT JOIN patients p ON mr.patient_id = p.id " +
                    "LEFT JOIN doctors d ON mr.doctor_id = d.id " +
                    "WHERE mr.diagnosis_date=? ORDER BY mr.diagnosis_date DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<MedicalRecord> records = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setDate(1, Date.valueOf(date));
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                records.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据日期查询病历失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return records;
    }

    /**
     * 从ResultSet中提取病历对象
     */
    private MedicalRecord extractFromResultSet(ResultSet rs) throws SQLException {
        MedicalRecord record = new MedicalRecord();
        record.setId(rs.getInt("id"));
        record.setRecordNo(rs.getString("record_no"));
        record.setPatientId(rs.getInt("patient_id"));
        record.setDoctorId(rs.getInt("doctor_id"));
        record.setAppointmentId(rs.getInt("appointment_id"));
        
        // 处理日期
        Date diagnosisDate = rs.getDate("diagnosis_date");
        if (diagnosisDate != null) {
            record.setDiagnosisDate(diagnosisDate.toLocalDate());
        }
        Date followUpDate = rs.getDate("follow_up_date");
        if (followUpDate != null) {
            record.setFollowUpDate(followUpDate.toLocalDate());
        }
        
        record.setChiefComplaint(rs.getString("chief_complaint"));
        record.setPresentIllness(rs.getString("present_illness"));
        record.setPastHistory(rs.getString("past_history"));
        record.setPhysicalExamination(rs.getString("physical_examination"));
        record.setDiagnosis(rs.getString("diagnosis"));
        record.setTreatmentPlan(rs.getString("treatment_plan"));
        record.setPrescription(rs.getString("prescription"));
        record.setNotes(rs.getString("notes"));
        record.setStatus(rs.getString("status"));
        
        // 处理时间戳
        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (createdAt != null) {
            record.setCreatedAt(createdAt.toLocalDateTime());
        }
        if (updatedAt != null) {
            record.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        // 设置关联的患者和医生信息
        PatientDAO patientDao = new PatientDAO();
        DoctorDAO doctorDao = new DoctorDAO();
        
        Patient patient = new Patient();
        patient.setId(rs.getInt("patient_id"));
        patient.setPatientNo(rs.getString("patient_no"));
        patient.setName(rs.getString("patient_name"));
        record.setPatient(patient);
        
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("doctor_id"));
        doctor.setDoctorNo(rs.getString("doctor_no"));
        doctor.setName(rs.getString("doctor_name"));
        record.setDoctor(doctor);
        
        return record;
    }
}