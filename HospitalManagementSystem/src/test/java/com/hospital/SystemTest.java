package com.hospital;

import com.hospital.service.DoctorService;
import com.hospital.util.DatabaseUtil;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * 系统测试类
 */
public class SystemTest {
    
    private DoctorService doctorService;
    
    @Before
    public void setUp() {
        doctorService = new DoctorService();
    }
    
    @Test
    public void testDatabaseConnection() {
        // 测试数据库连接
        assertTrue("数据库连接应该成功", DatabaseUtil.testConnection());
    }
    
    @Test
    public void testDoctorAuthentication() {
        // 测试医生登录认证
        assertNotNull("医生登录应该成功", 
            doctorService.authenticate("zhangdoctor", "123456"));
        
        assertNull("错误的密码应该登录失败", 
            doctorService.authenticate("zhangdoctor", "wrongpassword"));
    }
    
    @Test
    public void testDoctorCount() {
        // 测试医生数量统计
        int count = doctorService.count();
        assertTrue("医生数量应该大于0", count > 0);
    }
}