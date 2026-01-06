package com.hospital.dao;

import com.hospital.entity.Doctor;
import com.hospital.entity.Department;
import com.hospital.entity.Position;
import com.hospital.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO implements BaseDAO<Doctor> {

    @Override
    public boolean save(Doctor doctor) {
        String sql = "INSERT INTO doctors (" +
                "doctor_no, name, gender, age, title, department_id, " +
                "education, nation, native_place, id_card, marital_status, " +
                "health_status, work_start_date, employee_status, home_address, " +
                "phone, email, position_id, hire_date, username, password" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, doctor.getDoctorNo());
            pstmt.setString(2, doctor.getName());
            pstmt.setString(3, doctor.getGender());
            pstmt.setInt(4, doctor.getAge());
            pstmt.setString(5, doctor.getTitle());
            pstmt.setInt(6, doctor.getDepartmentId());
            pstmt.setString(7, doctor.getEducation());
            pstmt.setString(8, doctor.getNation());
            pstmt.setString(9, doctor.getNativePlace());
            pstmt.setString(10, doctor.getIdCard());
            pstmt.setString(11, doctor.getMaritalStatus());
            pstmt.setString(12, doctor.getHealthStatus());
            pstmt.setDate(13, Date.valueOf(doctor.getWorkStartDate()));
            pstmt.setString(14, doctor.getEmployeeStatus());
            pstmt.setString(15, doctor.getHomeAddress());
            pstmt.setString(16, doctor.getPhone());
            pstmt.setString(17, doctor.getEmail());
            pstmt.setInt(18, doctor.getPositionId());
            pstmt.setDate(19, Date.valueOf(doctor.getHireDate()));
            pstmt.setString(20, doctor.getUsername());
            pstmt.setString(21, doctor.getPassword());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("保存医生失败: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Doctor doctor) {
        String sql = "UPDATE doctors SET " +
                "doctor_no=?, name=?, gender=?, age=?, title=?, department_id=?, " +
                "education=?, nation=?, native_place=?, id_card=?, marital_status=?, " +
                "health_status=?, work_start_date=?, employee_status=?, home_address=?, " +
                "phone=?, email=?, position_id=?, hire_date=?, username=?, password=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, doctor.getDoctorNo());
            pstmt.setString(2, doctor.getName());
            pstmt.setString(3, doctor.getGender());
            pstmt.setInt(4, doctor.getAge());
            pstmt.setString(5, doctor.getTitle());
            pstmt.setInt(6, doctor.getDepartmentId());
            pstmt.setString(7, doctor.getEducation());
            pstmt.setString(8, doctor.getNation());
            pstmt.setString(9, doctor.getNativePlace());
            pstmt.setString(10, doctor.getIdCard());
            pstmt.setString(11, doctor.getMaritalStatus());
            pstmt.setString(12, doctor.getHealthStatus());
            pstmt.setDate(13, Date.valueOf(doctor.getWorkStartDate()));
            pstmt.setString(14, doctor.getEmployeeStatus());
            pstmt.setString(15, doctor.getHomeAddress());
            pstmt.setString(16, doctor.getPhone());
            pstmt.setString(17, doctor.getEmail());
            pstmt.setInt(18, doctor.getPositionId());
            pstmt.setDate(19, Date.valueOf(doctor.getHireDate()));
            pstmt.setString(20, doctor.getUsername());
            pstmt.setString(21, doctor.getPassword());
            pstmt.setInt(22, doctor.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("更新医生失败: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM doctors WHERE id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("删除医生失败: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Doctor findById(Integer id) {
        String sql = "SELECT d.*, dept.name as dept_name, pos.position_name " +
                "FROM doctors d " +
                "LEFT JOIN departments dept ON d.department_id = dept.id " +
                "LEFT JOIN positions pos ON d.position_id = pos.id " +
                "WHERE d.id=?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractDoctorFromRs(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("查询医生ID=" + id + "失败: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Doctor> findAll() {
        String sql = "SELECT d.*, dept.name as dept_name, pos.position_name " +
                "FROM doctors d " +
                "LEFT JOIN departments dept ON d.department_id = dept.id " +
                "LEFT JOIN positions pos ON d.position_id = pos.id " +
                "ORDER BY d.name";

        List<Doctor> doctors = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                doctors.add(extractDoctorFromRs(rs));
            }
        } catch (SQLException e) {
            System.err.println("查询所有医生失败: " + e.getMessage());
        }
        return doctors;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM doctors";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("统计医生数量失败: " + e.getMessage());
        }
        return 0;
    }

    public Doctor findByUsername(String username) {
        String sql = "SELECT d.*, dept.name as dept_name, pos.position_name " +
                "FROM doctors d " +
                "LEFT JOIN departments dept ON d.department_id = dept.id " +
                "LEFT JOIN positions pos ON d.position_id = pos.id " +
                "WHERE d.username=?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractDoctorFromRs(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("查询用户名=" + username + "的医生失败: " + e.getMessage());
        }
        return null;
    }

    public List<Doctor> findByName(String name) {
        String sql = "SELECT d.*, dept.name as dept_name, pos.position_name " +
                "FROM doctors d " +
                "LEFT JOIN departments dept ON d.department_id = dept.id " +
                "LEFT JOIN positions pos ON d.position_id = pos.id " +
                "WHERE d.name LIKE ? " +
                "ORDER BY d.name";

        List<Doctor> doctors = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    doctors.add(extractDoctorFromRs(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("按姓名查询医生失败: " + e.getMessage());
        }
        return doctors;
    }

    public Doctor authenticate(String username, String password) {
        String sql = "SELECT d.*, dept.name as dept_name, pos.position_name " +
                "FROM doctors d " +
                "LEFT JOIN departments dept ON d.department_id = dept.id " +
                "LEFT JOIN positions pos ON d.position_id = pos.id " +
                "WHERE d.username=? AND d.password=? AND d.status='在职'";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractDoctorFromRs(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("医生登录验证失败: " + e.getMessage());
        }
        return null;
    }

    private Doctor extractDoctorFromRs(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("id"));
        doctor.setDoctorNo(rs.getString("doctor_no"));
        doctor.setName(rs.getString("name"));
        doctor.setGender(rs.getString("gender"));
        doctor.setAge(rs.getInt("age"));
        doctor.setTitle(rs.getString("title"));
        doctor.setDepartmentId(rs.getInt("department_id"));
        doctor.setEducation(rs.getString("education"));
        doctor.setNation(rs.getString("nation"));
        doctor.setNativePlace(rs.getString("native_place"));
        doctor.setIdCard(rs.getString("id_card"));
        doctor.setMaritalStatus(rs.getString("marital_status"));
        doctor.setHealthStatus(rs.getString("health_status"));

        Date workStartDate = rs.getDate("work_start_date");
        if (workStartDate != null) {
            doctor.setWorkStartDate(workStartDate.toLocalDate());
        }

        doctor.setEmployeeStatus(rs.getString("employee_status"));
        doctor.setHomeAddress(rs.getString("home_address"));
        doctor.setPhone(rs.getString("phone"));
        doctor.setEmail(rs.getString("email"));
        doctor.setPositionId(rs.getInt("position_id"));

        Date hireDate = rs.getDate("hire_date");
        if (hireDate != null) {
            doctor.setHireDate(hireDate.toLocalDate());
        }

        doctor.setStatus(rs.getString("status"));
        doctor.setUsername(rs.getString("username"));
        doctor.setPassword(rs.getString("password"));

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            doctor.setCreatedAt(createdAt.toLocalDateTime());
        }

        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            doctor.setUpdatedAt(updatedAt.toLocalDateTime());
        }

        // 关联科室
        Department dept = new Department();
        dept.setName(rs.getString("dept_name"));
        doctor.setDepartment(dept);

        // 关联岗位
        Position pos = new Position();
        pos.setPositionName(rs.getString("position_name"));
        doctor.setPosition(pos);

        return doctor;
    }
}