package com.hospital.dao;

import com.hospital.entity.Patient;
import com.hospital.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 患者数据访问对象
 */
public class PatientDAO implements BaseDAO<Patient> {

    @Override
    public boolean save(Patient patient) {
        String sql = "INSERT INTO patients (patient_no, name, gender, age, birth_date, id_card, phone, email, " +
                    "address, emergency_contact, emergency_phone, blood_type, allergies, medical_history) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, patient.getPatientNo());
            pstmt.setString(2, patient.getName());
            pstmt.setString(3, patient.getGender());
            pstmt.setObject(4, patient.getAge(), Types.INTEGER);
            pstmt.setObject(5, patient.getBirthDate());
            pstmt.setString(6, patient.getIdCard());
            pstmt.setString(7, patient.getPhone());
            pstmt.setString(8, patient.getEmail());
            pstmt.setString(9, patient.getAddress());
            pstmt.setString(10, patient.getEmergencyContact());
            pstmt.setString(11, patient.getEmergencyPhone());
            pstmt.setString(12, patient.getBloodType());
            pstmt.setString(13, patient.getAllergies());
            pstmt.setString(14, patient.getMedicalHistory());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("保存患者信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean update(Patient patient) {
        String sql = "UPDATE patients SET patient_no=?, name=?, gender=?, age=?, birth_date=?, id_card=?, " +
                    "phone=?, email=?, address=?, emergency_contact=?, emergency_phone=?, blood_type=?, " +
                    "allergies=?, medical_history=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, patient.getPatientNo());
            pstmt.setString(2, patient.getName());
            pstmt.setString(3, patient.getGender());
            pstmt.setObject(4, patient.getAge(), Types.INTEGER);
            pstmt.setObject(5, patient.getBirthDate());
            pstmt.setString(6, patient.getIdCard());
            pstmt.setString(7, patient.getPhone());
            pstmt.setString(8, patient.getEmail());
            pstmt.setString(9, patient.getAddress());
            pstmt.setString(10, patient.getEmergencyContact());
            pstmt.setString(11, patient.getEmergencyPhone());
            pstmt.setString(12, patient.getBloodType());
            pstmt.setString(13, patient.getAllergies());
            pstmt.setString(14, patient.getMedicalHistory());
            pstmt.setInt(15, patient.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("更新患者信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM patients WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("删除患者信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public Patient findById(Integer id) {
        String sql = "SELECT * FROM patients WHERE id=?";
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
            System.err.println("查询患者信息失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    @Override
    public List<Patient> findAll() {
        String sql = "SELECT * FROM patients ORDER BY name";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<Patient> patients = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                patients.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("查询所有患者信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        
        return patients;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM patients";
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
            System.err.println("统计患者数量失败: " + e.getMessage());
            return 0;
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
    }

    /**
     * 根据患者编号查询患者
     */
    public Patient findByPatientNo(String patientNo) {
        String sql = "SELECT * FROM patients WHERE patient_no=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, patientNo);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("根据患者编号查询患者失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 根据身份证号查询患者
     */
    public Patient findByIdCard(String idCard) {
        String sql = "SELECT * FROM patients WHERE id_card=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, idCard);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("根据身份证号查询患者失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 根据姓名模糊查询患者
     */
    public List<Patient> findByName(String name) {
        String sql = "SELECT * FROM patients WHERE name LIKE ? ORDER BY name";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Patient> patients = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + name + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                patients.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据姓名查询患者失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return patients;
    }

    /**
     * 根据手机号查询患者
     */
    public Patient findByPhone(String phone) {
        String sql = "SELECT * FROM patients WHERE phone=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, phone);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("根据手机号查询患者失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 从ResultSet中提取患者对象
     */
    private Patient extractFromResultSet(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("id"));
        patient.setPatientNo(rs.getString("patient_no"));
        patient.setName(rs.getString("name"));
        patient.setGender(rs.getString("gender"));
        patient.setAge(rs.getInt("age"));
        
        // 处理日期
        Date birthDate = rs.getDate("birth_date");
        if (birthDate != null) {
            patient.setBirthDate(birthDate.toLocalDate());
        }
        
        patient.setIdCard(rs.getString("id_card"));
        patient.setPhone(rs.getString("phone"));
        patient.setEmail(rs.getString("email"));
        patient.setAddress(rs.getString("address"));
        patient.setEmergencyContact(rs.getString("emergency_contact"));
        patient.setEmergencyPhone(rs.getString("emergency_phone"));
        patient.setBloodType(rs.getString("blood_type"));
        patient.setAllergies(rs.getString("allergies"));
        patient.setMedicalHistory(rs.getString("medical_history"));
        
        // 处理时间戳
        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (createdAt != null) {
            patient.setCreatedAt(createdAt.toLocalDateTime());
        }
        if (updatedAt != null) {
            patient.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return patient;
    }
}