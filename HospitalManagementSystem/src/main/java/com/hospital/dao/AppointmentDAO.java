package com.hospital.dao;

import com.hospital.entity.Appointment;
import com.hospital.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import com.hospital.entity.Patient;
import com.hospital.entity.Doctor;
/**
 * 预约数据访问对象
 */
public class AppointmentDAO implements BaseDAO<Appointment> {

    @Override
    public boolean save(Appointment appointment) {
        String sql = "INSERT INTO appointments (appointment_no, patient_id, doctor_id, appointment_date, " +
                    "appointment_time, duration, type, status, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, appointment.getAppointmentNo());
            pstmt.setInt(2, appointment.getPatientId());
            pstmt.setInt(3, appointment.getDoctorId());
            pstmt.setDate(4, Date.valueOf(appointment.getAppointmentDate()));
            pstmt.setTime(5, Time.valueOf(appointment.getAppointmentTime()));
            pstmt.setObject(6, appointment.getDuration(), Types.INTEGER);
            pstmt.setString(7, appointment.getType());
            pstmt.setString(8, appointment.getStatus() != null ? appointment.getStatus() : "预约中");
            pstmt.setString(9, appointment.getDescription());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("保存预约信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean update(Appointment appointment) {
        String sql = "UPDATE appointments SET appointment_no=?, patient_id=?, doctor_id=?, appointment_date=?, " +
                    "appointment_time=?, duration=?, type=?, status=?, description=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, appointment.getAppointmentNo());
            pstmt.setInt(2, appointment.getPatientId());
            pstmt.setInt(3, appointment.getDoctorId());
            pstmt.setDate(4, Date.valueOf(appointment.getAppointmentDate()));
            pstmt.setTime(5, Time.valueOf(appointment.getAppointmentTime()));
            pstmt.setObject(6, appointment.getDuration(), Types.INTEGER);
            pstmt.setString(7, appointment.getType());
            pstmt.setString(8, appointment.getStatus());
            pstmt.setString(9, appointment.getDescription());
            pstmt.setInt(10, appointment.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("更新预约信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM appointments WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("删除预约信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public Appointment findById(Integer id) {
        String sql = "SELECT a.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient_id = p.id " +
                    "LEFT JOIN doctors d ON a.doctor_id = d.id " +
                    "WHERE a.id=?";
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
            System.err.println("查询预约信息失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    @Override
    public List<Appointment> findAll() {
        String sql = "SELECT a.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient_id = p.id " +
                    "LEFT JOIN doctors d ON a.doctor_id = d.id " +
                    "ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<Appointment> appointments = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                appointments.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("查询所有预约信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        
        return appointments;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM appointments";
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
            System.err.println("统计预约数量失败: " + e.getMessage());
            return 0;
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
    }

    /**
     * 根据日期查询预约
     */
    public List<Appointment> findByDate(LocalDate date) {
        String sql = "SELECT a.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient_id = p.id " +
                    "LEFT JOIN doctors d ON a.doctor_id = d.id " +
                    "WHERE a.appointment_date=? ORDER BY a.appointment_time";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Appointment> appointments = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setDate(1, Date.valueOf(date));
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                appointments.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据日期查询预约失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return appointments;
    }

    /**
     * 根据医生ID查询预约
     */
    public List<Appointment> findByDoctorId(Integer doctorId) {
        String sql = "SELECT a.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient_id = p.id " +
                    "LEFT JOIN doctors d ON a.doctor_id = d.id " +
                    "WHERE a.doctor_id=? ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Appointment> appointments = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, doctorId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                appointments.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据医生ID查询预约失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return appointments;
    }

    /**
     * 根据患者ID查询预约
     */
    public List<Appointment> findByPatientId(Integer patientId) {
        String sql = "SELECT a.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient_id = p.id " +
                    "LEFT JOIN doctors d ON a.doctor_id = d.id " +
                    "WHERE a.patient_id=? ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Appointment> appointments = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, patientId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                appointments.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("根据患者ID查询预约失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        
        return appointments;
    }

    /**
     * 根据预约编号查询预约
     */
    public Appointment findByAppointmentNo(String appointmentNo) {
        String sql = "SELECT a.*, p.name as patient_name, p.patient_no, d.name as doctor_name, d.doctor_no " +
                    "FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient_id = p.id " +
                    "LEFT JOIN doctors d ON a.doctor_id = d.id " +
                    "WHERE a.appointment_no=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, appointmentNo);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("根据预约编号查询预约失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 检查时间段是否可用
     */
    public boolean isTimeSlotAvailable(Integer doctorId, LocalDate date, LocalTime time) {
        String sql = "SELECT COUNT(*) FROM appointments WHERE doctor_id=? AND appointment_date=? AND appointment_time=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, doctorId);
            pstmt.setDate(2, Date.valueOf(date));
            pstmt.setTime(3, Time.valueOf(time));
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) == 0;
            }
            return true;
        } catch (SQLException e) {
            System.err.println("检查时间段可用性失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 从ResultSet中提取预约对象
     */
    private Appointment extractFromResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getInt("id"));
        appointment.setAppointmentNo(rs.getString("appointment_no"));
        appointment.setPatientId(rs.getInt("patient_id"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        
        // 处理日期时间
        Date appointmentDate = rs.getDate("appointment_date");
        Time appointmentTime = rs.getTime("appointment_time");
        if (appointmentDate != null) {
            appointment.setAppointmentDate(appointmentDate.toLocalDate());
        }
        if (appointmentTime != null) {
            appointment.setAppointmentTime(appointmentTime.toLocalTime());
        }
        
        appointment.setDuration(rs.getInt("duration"));
        appointment.setType(rs.getString("type"));
        appointment.setStatus(rs.getString("status"));
        appointment.setDescription(rs.getString("description"));
        
        // 处理时间戳
        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (createdAt != null) {
            appointment.setCreatedAt(createdAt.toLocalDateTime());
        }
        if (updatedAt != null) {
            appointment.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        // 设置关联的患者和医生信息
        PatientDAO patientDao = new PatientDAO();
        DoctorDAO doctorDao = new DoctorDAO();
        
        Patient patient = new Patient();
        patient.setId(rs.getInt("patient_id"));
        patient.setPatientNo(rs.getString("patient_no"));
        patient.setName(rs.getString("patient_name"));
        appointment.setPatient(patient);
        
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("doctor_id"));
        doctor.setDoctorNo(rs.getString("doctor_no"));
        doctor.setName(rs.getString("doctor_name"));
        appointment.setDoctor(doctor);
        
        return appointment;
    }
}