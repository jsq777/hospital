package com.hospital.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 医生实体类
 */
public class Doctor {
    private Integer id;
    private String doctorNo; // 员工号（原doctorNo）
    private String name;
    private String gender;
    private Integer age;
    private String title; // 职务（原title）
    private Integer departmentId; // 所属部门ID
    private String education; // 新增：学历（如本科、硕士）
    private String nation; // 新增：民族
    private String nativePlace; // 新增：籍贯
    private String idCard; // 新增：身份证号
    private String maritalStatus; // 新增：婚姻状况（未婚/已婚）
    private String healthStatus; // 新增：健康状况
    private LocalDate workStartDate; // 新增：参加工作时间
    private String employeeStatus; // 新增：员工状态（在职/离职）
    private String homeAddress; // 新增：家庭住址
    private String phone;
    private String email;
    private Integer positionId; // 新增：工作岗位ID
    private LocalDate hireDate; // 入职日期
    private String status; // 原状态（可与employeeStatus合并，这里保留兼容）
    private String username;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 关联对象
    private Department department;
    private Position position;

    // 构造方法
    public Doctor() {
    }

    public Doctor(String doctorNo, String name, String gender, Integer age, String title,
                  Integer departmentId, String education, String nation, String nativePlace,
                  String idCard, String maritalStatus, String healthStatus, LocalDate workStartDate,
                  String employeeStatus, String homeAddress, String phone, String email,
                  Integer positionId, LocalDate hireDate, String username, String password) {
        this.doctorNo = doctorNo;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.title = title;
        this.departmentId = departmentId;
        this.education = education;
        this.nation = nation;
        this.nativePlace = nativePlace;
        this.idCard = idCard;
        this.maritalStatus = maritalStatus;
        this.healthStatus = healthStatus;
        this.workStartDate = workStartDate;
        this.employeeStatus = employeeStatus;
        this.homeAddress = homeAddress;
        this.phone = phone;
        this.email = email;
        this.positionId = positionId;
        this.hireDate = hireDate;
        this.username = username;
        this.password = password;
    }

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDoctorNo() {
        return doctorNo;
    }

    public void setDoctorNo(String doctorNo) {
        this.doctorNo = doctorNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getNation() {
        return nation;
    }

    public void setNation(String nation) {
        this.nation = nation;
    }

    public String getNativePlace() {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace) {
        this.nativePlace = nativePlace;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public LocalDate getWorkStartDate() {
        return workStartDate;
    }

    public void setWorkStartDate(LocalDate workStartDate) {
        this.workStartDate = workStartDate;
    }

    public String getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(String employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getPositionId() {
        return positionId;
    }

    public void setPositionId(Integer positionId) {
        this.positionId = positionId;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return name + " (" + title + ")";

    }
}