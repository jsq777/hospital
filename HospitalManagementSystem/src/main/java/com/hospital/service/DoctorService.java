package com.hospital.service;

import com.hospital.dao.DoctorDAO;
import com.hospital.entity.Doctor;

import java.util.List;

public class DoctorService implements BaseService<Doctor> {
    private final DoctorDAO doctorDAO;

    public DoctorService() {
        this.doctorDAO = new DoctorDAO();
    }

    @Override
    public boolean save(Doctor doctor) {
        if (!validate(doctor)) return false;
        if (doctorDAO.findByUsername(doctor.getUsername()) != null) {
            System.err.println("用户名已存在: " + doctor.getUsername());
            return false;
        }
        return doctorDAO.save(doctor);
    }

    @Override
    public boolean update(Doctor doctor) {
        if (!validate(doctor)) return false;
        if (doctorDAO.findById(doctor.getId()) == null) {
            System.err.println("医生不存在: " + doctor.getId());
            return false;
        }
        return doctorDAO.update(doctor);
    }

    @Override
    public boolean delete(Integer id) {
        if (id == null || id <= 0) return false;
        if (doctorDAO.findById(id) == null) {
            System.err.println("医生不存在: " + id);
            return false;
        }
        return doctorDAO.delete(id);
    }

    @Override
    public Doctor findById(Integer id) {
        if (id == null || id <= 0) return null;
        return doctorDAO.findById(id);
    }

    @Override
    public List<Doctor> findAll() {
        return doctorDAO.findAll();
    }

    @Override
    public int count() {
        return doctorDAO.count();
    }

    @Override
    public boolean validate(Doctor doctor) {
        if (doctor == null) return false;
        if (doctor.getName() == null || doctor.getName().trim().isEmpty()) {
            System.err.println("医生姓名不能为空");
            return false;
        }
        if (doctor.getDoctorNo() == null || doctor.getDoctorNo().trim().isEmpty()) {
            System.err.println("医生编号不能为空");
            return false;
        }
        if (doctor.getGender() == null || (!doctor.getGender().equals("男") && !doctor.getGender().equals("女"))) {
            System.err.println("性别格式不正确，只能是男/女");
            return false;
        }
        if (doctor.getUsername() == null || doctor.getUsername().trim().isEmpty()) {
            System.err.println("用户名不能为空");
            return false;
        }
        if (doctor.getPassword() == null || doctor.getPassword().length() < 6) {
            System.err.println("密码长度不能少于6位");
            return false;
        }
        return true;
    }

    public Doctor authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return null;
        }
        return doctorDAO.authenticate(username, password);
    }

    public Doctor findByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        return doctorDAO.findByUsername(username);
    }

    public List<Doctor> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return doctorDAO.findAll();
        }
        return doctorDAO.findByName(name);
    }

    public boolean changePassword(Integer doctorId, String oldPassword, String newPassword) {
        if (doctorId == null || doctorId <= 0 || oldPassword == null || newPassword == null) {
            return false;
        }
        Doctor doctor = doctorDAO.findById(doctorId);
        if (doctor == null || !doctor.getPassword().equals(oldPassword)) {
            return false;
        }
        if (newPassword.length() < 6) {
            System.err.println("新密码长度不能少于6位");
            return false;
        }
        doctor.setPassword(newPassword);
        return doctorDAO.update(doctor);
    }
}