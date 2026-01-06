package com.hospital.service;

import com.hospital.dao.AppointmentDAO;
import com.hospital.entity.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * 预约业务逻辑服务
 */
public class AppointmentService implements BaseService<Appointment> {
    
    private final AppointmentDAO appointmentDAO;
    
    public AppointmentService() {
        this.appointmentDAO = new AppointmentDAO();
    }

    @Override
    public boolean save(Appointment appointment) {
        if (!validate(appointment)) {
            return false;
        }
        
        // 检查时间段是否可用
        if (!appointmentDAO.isTimeSlotAvailable(appointment.getDoctorId(), 
                appointment.getAppointmentDate(), appointment.getAppointmentTime())) {
            System.err.println("该时间段已被预约");
            return false;
        }
        
        // 检查预约编号是否已存在
        if (appointmentDAO.findByAppointmentNo(appointment.getAppointmentNo()) != null) {
            System.err.println("预约编号已存在: " + appointment.getAppointmentNo());
            return false;
        }
        
        return appointmentDAO.save(appointment);
    }

    @Override
    public boolean update(Appointment appointment) {
        if (!validate(appointment)) {
            return false;
        }
        
        // 检查预约是否存在
        Appointment existingAppointment = appointmentDAO.findById(appointment.getId());
        if (existingAppointment == null) {
            System.err.println("预约不存在: " + appointment.getId());
            return false;
        }
        
        // 检查时间段是否可用（排除当前预约）
        if (!appointment.getAppointmentDate().equals(existingAppointment.getAppointmentDate()) ||
            !appointment.getAppointmentTime().equals(existingAppointment.getAppointmentTime()) ||
            !appointment.getDoctorId().equals(existingAppointment.getDoctorId())) {
            
            if (!appointmentDAO.isTimeSlotAvailable(appointment.getDoctorId(), 
                    appointment.getAppointmentDate(), appointment.getAppointmentTime())) {
                System.err.println("该时间段已被预约");
                return false;
            }
        }
        
        return appointmentDAO.update(appointment);
    }

    @Override
    public boolean delete(Integer id) {
        // 检查预约是否存在
        Appointment existingAppointment = appointmentDAO.findById(id);
        if (existingAppointment == null) {
            System.err.println("预约不存在: " + id);
            return false;
        }
        
        return appointmentDAO.delete(id);
    }

    @Override
    public Appointment findById(Integer id) {
        return appointmentDAO.findById(id);
    }

    @Override
    public List<Appointment> findAll() {
        return appointmentDAO.findAll();
    }

    @Override
    public int count() {
        return appointmentDAO.count();
    }

    @Override
    public boolean validate(Appointment appointment) {
        if (appointment == null) {
            System.err.println("预约对象不能为空");
            return false;
        }
        
        if (appointment.getAppointmentNo() == null || appointment.getAppointmentNo().trim().isEmpty()) {
            System.err.println("预约编号不能为空");
            return false;
        }
        
        if (appointment.getPatientId() == null || appointment.getPatientId() <= 0) {
            System.err.println("患者ID不能为空");
            return false;
        }
        
        if (appointment.getDoctorId() == null || appointment.getDoctorId() <= 0) {
            System.err.println("医生ID不能为空");
            return false;
        }
        
        if (appointment.getAppointmentDate() == null) {
            System.err.println("预约日期不能为空");
            return false;
        }
        
        if (appointment.getAppointmentTime() == null) {
            System.err.println("预约时间不能为空");
            return false;
        }
        
        // 检查预约日期不能是过去的时间
        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            System.err.println("预约日期不能是过去的时间");
            return false;
        }
        
        // 检查预约时间段
        LocalTime time = appointment.getAppointmentTime();
        if (time.isBefore(LocalTime.of(8, 0)) || time.isAfter(LocalTime.of(18, 0))) {
            System.err.println("预约时间必须在8:00-18:00之间");
            return false;
        }
        
        return true;
    }

    /**
     * 根据日期查询预约
     */
    public List<Appointment> findByDate(LocalDate date) {
        if (date == null) {
            return appointmentDAO.findAll();
        }
        
        return appointmentDAO.findByDate(date);
    }

    /**
     * 根据医生ID查询预约
     */
    public List<Appointment> findByDoctorId(Integer doctorId) {
        if (doctorId == null || doctorId <= 0) {
            return appointmentDAO.findAll();
        }
        
        return appointmentDAO.findByDoctorId(doctorId);
    }

    /**
     * 根据患者ID查询预约
     */
    public List<Appointment> findByPatientId(Integer patientId) {
        if (patientId == null || patientId <= 0) {
            return appointmentDAO.findAll();
        }
        
        return appointmentDAO.findByPatientId(patientId);
    }

    /**
     * 根据预约编号查询预约
     */
    public Appointment findByAppointmentNo(String appointmentNo) {
        if (appointmentNo == null || appointmentNo.trim().isEmpty()) {
            return null;
        }
        
        return appointmentDAO.findByAppointmentNo(appointmentNo);
    }

    /**
     * 检查时间段是否可用
     */
    public boolean isTimeSlotAvailable(Integer doctorId, LocalDate date, LocalTime time) {
        if (doctorId == null || doctorId <= 0 || date == null || time == null) {
            return false;
        }
        
        return appointmentDAO.isTimeSlotAvailable(doctorId, date, time);
    }

    /**
     * 生成预约编号
     */
    public String generateAppointmentNo() {
        // 生成格式：A + 年月日 + 4位序号
        String prefix = "A" + java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
        int count = appointmentDAO.count();
        return prefix + String.format("%04d", count + 1);
    }

    /**
     * 取消预约
     */
    public boolean cancelAppointment(Integer id) {
        Appointment appointment = appointmentDAO.findById(id);
        if (appointment == null) {
            System.err.println("预约不存在: " + id);
            return false;
        }
        
        if (!"预约中".equals(appointment.getStatus())) {
            System.err.println("只能取消状态为'预约中'的预约");
            return false;
        }
        
        appointment.setStatus("已取消");
        return appointmentDAO.update(appointment);
    }

    /**
     * 完成预约
     */
    public boolean completeAppointment(Integer id) {
        Appointment appointment = appointmentDAO.findById(id);
        if (appointment == null) {
            System.err.println("预约不存在: " + id);
            return false;
        }
        
        if (!"预约中".equals(appointment.getStatus())) {
            System.err.println("只能完成状态为'预约中'的预约");
            return false;
        }
        
        appointment.setStatus("已完成");
        return appointmentDAO.update(appointment);
    }
}