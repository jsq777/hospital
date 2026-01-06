package com.hospital.service;

import com.hospital.dao.MedicalRecordDAO;
import com.hospital.entity.MedicalRecord;

import java.time.LocalDate;
import java.util.List;

/**
 * 病历业务逻辑服务
 */
public class MedicalRecordService implements BaseService<MedicalRecord> {
    
    private final MedicalRecordDAO medicalRecordDAO;
    
    public MedicalRecordService() {
        this.medicalRecordDAO = new MedicalRecordDAO();
    }

    @Override
    public boolean save(MedicalRecord record) {
        if (!validate(record)) {
            return false;
        }
        
        // 检查病历编号是否已存在
        if (medicalRecordDAO.findByRecordNo(record.getRecordNo()) != null) {
            System.err.println("病历编号已存在: " + record.getRecordNo());
            return false;
        }
        
        return medicalRecordDAO.save(record);
    }

    @Override
    public boolean update(MedicalRecord record) {
        if (!validate(record)) {
            return false;
        }
        
        // 检查病历是否存在
        MedicalRecord existingRecord = medicalRecordDAO.findById(record.getId());
        if (existingRecord == null) {
            System.err.println("病历不存在: " + record.getId());
            return false;
        }
        
        return medicalRecordDAO.update(record);
    }

    @Override
    public boolean delete(Integer id) {
        // 检查病历是否存在
        MedicalRecord existingRecord = medicalRecordDAO.findById(id);
        if (existingRecord == null) {
            System.err.println("病历不存在: " + id);
            return false;
        }
        
        return medicalRecordDAO.delete(id);
    }

    @Override
    public MedicalRecord findById(Integer id) {
        return medicalRecordDAO.findById(id);
    }

    @Override
    public List<MedicalRecord> findAll() {
        return medicalRecordDAO.findAll();
    }

    @Override
    public int count() {
        return medicalRecordDAO.count();
    }

    @Override
    public boolean validate(MedicalRecord record) {
        if (record == null) {
            System.err.println("病历对象不能为空");
            return false;
        }
        
        if (record.getRecordNo() == null || record.getRecordNo().trim().isEmpty()) {
            System.err.println("病历编号不能为空");
            return false;
        }
        
        if (record.getPatientId() == null || record.getPatientId() <= 0) {
            System.err.println("患者ID不能为空");
            return false;
        }
        
        if (record.getDoctorId() == null || record.getDoctorId() <= 0) {
            System.err.println("医生ID不能为空");
            return false;
        }
        
        if (record.getDiagnosisDate() == null) {
            System.err.println("诊断日期不能为空");
            return false;
        }
        
        if (record.getDiagnosis() == null || record.getDiagnosis().trim().isEmpty()) {
            System.err.println("诊断结果不能为空");
            return false;
        }
        
        return true;
    }

    /**
     * 根据病历编号查询病历
     */
    public MedicalRecord findByRecordNo(String recordNo) {
        if (recordNo == null || recordNo.trim().isEmpty()) {
            return null;
        }
        
        return medicalRecordDAO.findByRecordNo(recordNo);
    }

    /**
     * 根据患者ID查询病历
     */
    public List<MedicalRecord> findByPatientId(Integer patientId) {
        if (patientId == null || patientId <= 0) {
            return medicalRecordDAO.findAll();
        }
        
        return medicalRecordDAO.findByPatientId(patientId);
    }

    /**
     * 根据医生ID查询病历
     */
    public List<MedicalRecord> findByDoctorId(Integer doctorId) {
        if (doctorId == null || doctorId <= 0) {
            return medicalRecordDAO.findAll();
        }
        
        return medicalRecordDAO.findByDoctorId(doctorId);
    }

    /**
     * 根据日期查询病历
     */
    public List<MedicalRecord> findByDate(LocalDate date) {
        if (date == null) {
            return medicalRecordDAO.findAll();
        }
        
        return medicalRecordDAO.findByDate(date);
    }

    /**
     * 生成病历编号
     */
    public String generateRecordNo() {
        // 生成格式：MR + 年月日 + 4位序号
        String prefix = "MR" + java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
        int count = medicalRecordDAO.count();
        return prefix + String.format("%04d", count + 1);
    }
}