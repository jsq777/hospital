package com.hospital.util;

import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

/**
 * 数据库工具类
 * 负责数据库连接的管理和资源的释放
 */
public class DatabaseUtil {
    
    private static final String CONFIG_FILE = "/database.properties";
    private static String driver;
    private static String url;
    private static String username;
    private static String password;
    
    static {
        try {
            // 加载配置文件
            InputStream input = DatabaseUtil.class.getResourceAsStream(CONFIG_FILE);
            Properties props = new Properties();
            props.load(input);
            
            driver = props.getProperty("db.driver");
            url = props.getProperty("db.url");
            username = props.getProperty("db.username");
            password = props.getProperty("db.password");
            
            // 加载数据库驱动
            Class.forName(driver);
        } catch (Exception e) {
            throw new RuntimeException("加载数据库配置失败", e);
        }
    }
    
    /**
     * 获取数据库连接
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
    
    /**
     * 关闭数据库资源
     */
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.err.println("关闭数据库资源时出错: " + e.getMessage());
        }
    }
    
    /**
     * 关闭数据库资源（重载方法）
     */
    public static void close(Connection conn, Statement stmt) {
        close(conn, stmt, null);
    }
    
    /**
     * 测试数据库连接
     */
    public static boolean testConnection() {
        Connection conn = null;
        try {
            conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("数据库连接测试失败: " + e.getMessage());
            return false;
        } finally {
            close(conn, null);
        }
    }
    
    /**
     * 初始化数据库表
     */
    public static void initializeDatabase() {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = getConnection();
            stmt = conn.createStatement();
            
            // 这里可以执行数据库初始化脚本
            // 实际项目中应该读取SQL文件并执行
            System.out.println("数据库初始化完成");
            
        } catch (SQLException e) {
            System.err.println("数据库初始化失败: " + e.getMessage());
        } finally {
            close(conn, stmt);
        }
    }
}