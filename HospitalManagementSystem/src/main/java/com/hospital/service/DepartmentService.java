package com.hospital.service;

import com.hospital.dao.DepartmentDAO;
import com.hospital.entity.Department;

import java.util.List;

/**
 * 科室业务逻辑服务
 */
public class DepartmentService implements BaseService<Department> {
    
    private final DepartmentDAO departmentDAO;
    
    public DepartmentService() {
        this.departmentDAO = new DepartmentDAO();
    }

    @Override
    public boolean save(Department department) {
        if (!validate(department)) {
            return false;
        }
        
        // 检查科室名称是否已存在
        if (departmentDAO.findByName(department.getName()) != null) {
            System.err.println("科室名称已存在: " + department.getName());
            return false;
        }
        
        return departmentDAO.save(department);
    }

    @Override
    public boolean update(Department department) {
        if (!validate(department)) {
            return false;
        }
        
        // 检查科室是否存在
        Department existingDepartment = departmentDAO.findById(department.getId());
        if (existingDepartment == null) {
            System.err.println("科室不存在: " + department.getId());
            return false;
        }
        
        return departmentDAO.update(department);
    }

    @Override
    public boolean delete(Integer id) {
        // 检查科室是否存在
        Department existingDepartment = departmentDAO.findById(id);
        if (existingDepartment == null) {
            System.err.println("科室不存在: " + id);
            return false;
        }
        
        return departmentDAO.delete(id);
    }

    @Override
    public Department findById(Integer id) {
        return departmentDAO.findById(id);
    }

    @Override
    public List<Department> findAll() {
        return departmentDAO.findAll();
    }

    @Override
    public int count() {
        return departmentDAO.count();
    }

    @Override
    public boolean validate(Department department) {
        if (department == null) {
            System.err.println("科室对象不能为空");
            return false;
        }
        
        if (department.getName() == null || department.getName().trim().isEmpty()) {
            System.err.println("科室名称不能为空");
            return false;
        }
        
        if (department.getName().length() > 100) {
            System.err.println("科室名称长度不能超过100个字符");
            return false;
        }
        
        if (department.getHeadDoctor() != null && department.getHeadDoctor().length() > 50) {
            System.err.println("科室主任姓名长度不能超过50个字符");
            return false;
        }
        
        if (department.getPhone() != null && department.getPhone().length() > 20) {
            System.err.println("联系电话长度不能超过20个字符");
            return false;
        }
        
        return true;
    }

    /**
     * 根据名称查询科室
     */
    public Department findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        
        return departmentDAO.findByName(name);
    }
}