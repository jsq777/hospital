package com.hospital.dao;

import com.hospital.entity.Position;
import com.hospital.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PositionDAO implements BaseDAO<Position> {

    @Override
    public boolean save(Position position) {
        String sql = "INSERT INTO positions (position_code, position_name, department_id) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, position.getPositionCode());
            pstmt.setString(2, position.getPositionName());
            pstmt.setInt(3, position.getDepartmentId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("保存岗位失败: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Position position) {
        String sql = "UPDATE positions SET position_code=?, position_name=?, department_id=? WHERE id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, position.getPositionCode());
            pstmt.setString(2, position.getPositionName());
            pstmt.setInt(3, position.getDepartmentId());
            pstmt.setInt(4, position.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("更新岗位失败: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM positions WHERE id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("删除岗位失败: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Position findById(Integer id) {
        String sql = "SELECT * FROM positions WHERE id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Position pos = new Position();
                    pos.setId(rs.getInt("id"));
                    pos.setPositionCode(rs.getString("position_code"));
                    pos.setPositionName(rs.getString("position_name"));
                    pos.setDepartmentId(rs.getInt("department_id"));
                    return pos;
                }
            }
        } catch (SQLException e) {
            System.err.println("查询岗位ID=" + id + "失败: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Position> findAll() {
        String sql = "SELECT * FROM positions ORDER BY position_name";
        List<Position> positions = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Position pos = new Position();
                pos.setId(rs.getInt("id"));
                pos.setPositionCode(rs.getString("position_code"));
                pos.setPositionName(rs.getString("position_name"));
                pos.setDepartmentId(rs.getInt("department_id"));
                positions.add(pos);
            }
        } catch (SQLException e) {
            System.err.println("查询所有岗位失败: " + e.getMessage());
        }
        return positions;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM positions";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("统计岗位数量失败: " + e.getMessage());
        }
        return 0;
    }

    public Position findByName(String name) {
        String sql = "SELECT * FROM positions WHERE position_name=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Position pos = new Position();
                    pos.setId(rs.getInt("id"));
                    pos.setPositionCode(rs.getString("position_code"));
                    pos.setPositionName(rs.getString("position_name"));
                    pos.setDepartmentId(rs.getInt("department_id"));
                    return pos;
                }
            }
        } catch (SQLException e) {
            System.err.println("查询岗位名称=" + name + "失败: " + e.getMessage());
        }
        return null;
    }
}