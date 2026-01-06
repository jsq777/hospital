package com.hospital.service;

import com.hospital.dao.PatientDAO;
import com.hospital.entity.Patient;

import java.util.List;

/**
 * 患者业务逻辑服务
 */
public class PatientService implements BaseService<Patient> {

    private final PatientDAO patientDAO;

    public PatientService() {
        this.patientDAO = new PatientDAO();
    }

    @Override
    public boolean save(Patient patient) {
        if (!validate(patient)) {
            return false;
        }

        // 检查患者编号是否已存在
        if (patientDAO.findByPatientNo(patient.getPatientNo()) != null) {
            System.err.println("患者编号已存在: " + patient.getPatientNo());
            return false;
        }

        // 检查身份证号是否已存在
        if (patient.getIdCard() != null && !patient.getIdCard().trim().isEmpty()) {
            if (patientDAO.findByIdCard(patient.getIdCard()) != null) {
                System.err.println("身份证号已存在: " + patient.getIdCard());
                return false;
            }
        }

        return patientDAO.save(patient);
    }

    @Override
    public boolean update(Patient patient) {
        if (!validate(patient)) {
            return false;
        }

        // 检查患者是否存在
        Patient existingPatient = patientDAO.findById(patient.getId());
        if (existingPatient == null) {
            System.err.println("患者不存在: " + patient.getId());
            return false;
        }

        return patientDAO.update(patient);
    }

    @Override
    public boolean delete(Integer id) {
        if (id == null || id <= 0) {
            System.err.println("患者ID不合法: " + id);
            return false;
        }

        // 检查患者是否存在
        Patient existingPatient = patientDAO.findById(id);
        if (existingPatient == null) {
            System.err.println("患者不存在: " + id);
            return false;
        }

        return patientDAO.delete(id);
    }

    @Override
    public Patient findById(Integer id) {
        if (id == null || id <= 0) {
            return null;
        }
        return patientDAO.findById(id);
    }

    @Override
    public List<Patient> findAll() {
        return patientDAO.findAll();
    }

    @Override
    public int count() {
        return patientDAO.count();
    }

    @Override
    public boolean validate(Patient patient) {
        if (patient == null) {
            System.err.println("患者对象不能为空");
            return false;
        }

        // 姓名验证
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            System.err.println("患者姓名不能为空");
            return false;
        }

        // 患者编号验证
        if (patient.getPatientNo() == null || patient.getPatientNo().trim().isEmpty()) {
            System.err.println("患者编号不能为空");
            return false;
        }

        // 性别验证
        if (patient.getGender() == null || (!patient.getGender().equals("男") && !patient.getGender().equals("女"))) {
            System.err.println("性别格式不正确，只能是男/女");
            return false;
        }

        // 手机号验证
        if (patient.getPhone() == null || patient.getPhone().trim().isEmpty()) {
            System.err.println("联系电话不能为空");
            return false;
        }
        if (!patient.getPhone().matches("^1[3-9]\\d{9}$")) {
            System.err.println("手机号格式不正确，应为11位有效手机号");
            return false;
        }

        // 身份证号验证（可选填，但填了就要符合格式）
        if (patient.getIdCard() != null && !patient.getIdCard().trim().isEmpty()) {
            if (!patient.getIdCard().matches("^\\d{17}[0-9Xx]$")) {
                System.err.println("身份证号格式不正确");
                return false;
            }
        }

        return true;
    }

    /**
     * 根据患者编号查询患者
     */
    public Patient findByPatientNo(String patientNo) {
        if (patientNo == null || patientNo.trim().isEmpty()) {
            return null;
        }
        return patientDAO.findByPatientNo(patientNo);
    }

    /**
     * 根据身份证号查询患者
     */
    public Patient findByIdCard(String idCard) {
        if (idCard == null || idCard.trim().isEmpty()) {
            return null;
        }
        return patientDAO.findByIdCard(idCard);
    }

    /**
     * 根据姓名模糊查询患者
     */
    public List<Patient> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return patientDAO.findAll();
        }
        return patientDAO.findByName(name);
    }

    /**
     * 根据手机号查询患者
     */
    public Patient findByPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return null;
        }
        return patientDAO.findByPhone(phone);
    }

    /**
     * 生成患者编号
     */
    public String generatePatientNo() {
        // 生成格式：P + 年月日 + 4位序号
        String prefix = "P" + java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
        int count = patientDAO.count();
        return prefix + String.format("%04d", count + 1);
    }
}