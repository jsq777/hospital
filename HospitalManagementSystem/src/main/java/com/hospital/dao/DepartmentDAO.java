package com.hospital.dao;

import com.hospital.entity.Department;
import com.hospital.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 科室数据访问对象
 */
public class DepartmentDAO implements BaseDAO<Department> {

    @Override
    public boolean save(Department department) {
        String sql = "INSERT INTO departments (name, description, head_doctor, phone) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, department.getName());
            pstmt.setString(2, department.getDescription());
            pstmt.setString(3, department.getHeadDoctor());
            pstmt.setString(4, department.getPhone());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("保存科室信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean update(Department department) {
        String sql = "UPDATE departments SET name=?, description=?, head_doctor=?, phone=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, department.getName());
            pstmt.setString(2, department.getDescription());
            pstmt.setString(3, department.getHeadDoctor());
            pstmt.setString(4, department.getPhone());
            pstmt.setInt(5, department.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("更新科室信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM departments WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("删除科室信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }

    @Override
    public Department findById(Integer id) {
        String sql = "SELECT * FROM departments WHERE id=?";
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
            System.err.println("查询科室信息失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    @Override
    public List<Department> findAll() {
        String sql = "SELECT * FROM departments ORDER BY name";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<Department> departments = new ArrayList<>();
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                departments.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("查询所有科室信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        
        return departments;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM departments";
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
            System.err.println("统计科室数量失败: " + e.getMessage());
            return 0;
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
    }

    /**
     * 根据名称查询科室
     */
    public Department findByName(String name) {
        String sql = "SELECT * FROM departments WHERE name=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            System.err.println("根据名称查询科室失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }

    /**
     * 从ResultSet中提取科室对象
     */
    private Department extractFromResultSet(ResultSet rs) throws SQLException {
        Department department = new Department();
        department.setId(rs.getInt("id"));
        department.setName(rs.getString("name"));
        department.setDescription(rs.getString("description"));
        department.setHeadDoctor(rs.getString("head_doctor"));
        department.setPhone(rs.getString("phone"));
        
        // 处理时间戳
        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (createdAt != null) {
            department.setCreatedAt(createdAt.toLocalDateTime());
        }
        if (updatedAt != null) {
            department.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return department;
    }
}