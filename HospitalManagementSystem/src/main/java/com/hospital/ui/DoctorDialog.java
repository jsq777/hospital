package com.hospital.ui;

import com.hospital.entity.Doctor;
import com.hospital.entity.Position;
import com.hospital.service.DepartmentService;
import com.hospital.service.DoctorService;
import com.hospital.service.PositionService;
import com.hospital.entity.Department;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 医生信息对话框（扩展字段）
 */
public class DoctorDialog extends JDialog {
    // 原有字段保留，新增扩展字段的组件
    private JTextField nameField, ageField, phoneField, emailField;
    private JTextField doctorNoField, usernameField, titleField, educationField;
    private JTextField nationField, nativePlaceField, idCardField, homeAddressField;
    private JPasswordField passwordField;
    private JComboBox<String> genderComboBox, maritalStatusComboBox, healthStatusComboBox;
    private JComboBox<String> departmentComboBox, positionComboBox, employeeStatusComboBox;
    private JTextField workStartDateField, hireDateField;
    private JButton saveButton, cancelButton;

    private final DoctorService doctorService;
    private final DepartmentService departmentService;
    private final PositionService positionService; // 新增：岗位服务
    private final Doctor doctor;
    private boolean saved = false;

    public DoctorDialog(JFrame parent, String title, Doctor doctor) {
        super(parent, title, true);
        this.doctor = doctor;
        this.doctorService = new DoctorService();
        this.departmentService = new DepartmentService();
        this.positionService = new PositionService(); // 初始化岗位服务

        initializeComponents();
        setupLayout();
        setupEventHandlers();

        loadDepartmentData();
        loadPositionData(); // 新增：加载岗位数据

        if (doctor != null) {
            loadDoctorData();
        } else {
            generateDoctorNo();
        }

        setSize(800, 700); // 放大对话框尺寸
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void initializeComponents() {
        // 原有组件保留，新增扩展字段的组件
        nameField = new JTextField(20);
        ageField = new JTextField(10);
        phoneField = new JTextField(20);
        emailField = new JTextField(20);
        doctorNoField = new JTextField(20);
        doctorNoField.setEditable(false);
        usernameField = new JTextField(20);
        titleField = new JTextField(20);
        educationField = new JTextField(20); // 学历
        nationField = new JTextField(20); // 民族
        nativePlaceField = new JTextField(20); // 籍贯
        idCardField = new JTextField(20); // 身份证号
        homeAddressField = new JTextField(30); // 家庭住址
        passwordField = new JPasswordField(20);

        // 新增下拉框
        genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        maritalStatusComboBox = new JComboBox<>(new String[]{"未婚", "已婚", "离异"}); // 婚姻状况
        healthStatusComboBox = new JComboBox<>(new String[]{"健康", "亚健康", "患病"}); // 健康状况
        employeeStatusComboBox = new JComboBox<>(new String[]{"在职", "离职", "休假"}); // 员工状态
        departmentComboBox = new JComboBox<>();
        positionComboBox = new JComboBox<>(); // 工作岗位

        // 日期字段
        workStartDateField = new JTextField(15); // 参加工作时间
        workStartDateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_DATE));
        hireDateField = new JTextField(15);
        hireDateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_DATE));

        // 按钮
        saveButton = new JButton("保存");
        cancelButton = new JButton("取消");
        ageField.setText("0");
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // 第1行：医生编号、姓名
        gbc.gridx = 0; gbc.gridy = 0; mainPanel.add(new JLabel("员工号:"), gbc);
        gbc.gridx = 1; mainPanel.add(doctorNoField, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("姓名:*"), gbc);
        gbc.gridx = 3; mainPanel.add(nameField, gbc);

        // 第2行：性别、年龄
        gbc.gridx = 0; gbc.gridy = 1; mainPanel.add(new JLabel("性别:*"), gbc);
        gbc.gridx = 1; mainPanel.add(genderComboBox, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("年龄:"), gbc);
        gbc.gridx = 3; mainPanel.add(ageField, gbc);

        // 第3行：职务、学历
        gbc.gridx = 0; gbc.gridy = 2; mainPanel.add(new JLabel("职务:"), gbc);
        gbc.gridx = 1; mainPanel.add(titleField, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("学历:"), gbc);
        gbc.gridx = 3; mainPanel.add(educationField, gbc);

        // 第4行：民族、籍贯
        gbc.gridx = 0; gbc.gridy = 3; mainPanel.add(new JLabel("民族:"), gbc);
        gbc.gridx = 1; mainPanel.add(nationField, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("籍贯:"), gbc);
        gbc.gridx = 3; mainPanel.add(nativePlaceField, gbc);

        // 第5行：身份证号、婚姻状况
        gbc.gridx = 0; gbc.gridy = 4; mainPanel.add(new JLabel("身份证号:"), gbc);
        gbc.gridx = 1; mainPanel.add(idCardField, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("婚姻状况:"), gbc);
        gbc.gridx = 3; mainPanel.add(maritalStatusComboBox, gbc);

        // 第6行：健康状况、参加工作时间
        gbc.gridx = 0; gbc.gridy = 5; mainPanel.add(new JLabel("健康状况:"), gbc);
        gbc.gridx = 1; mainPanel.add(healthStatusComboBox, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("参加工作时间:"), gbc);
        gbc.gridx = 3; mainPanel.add(workStartDateField, gbc);

        // 第7行：所属部门、工作岗位
        gbc.gridx = 0; gbc.gridy = 6; mainPanel.add(new JLabel("所属部门:"), gbc);
        gbc.gridx = 1; mainPanel.add(departmentComboBox, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("工作岗位:"), gbc);
        gbc.gridx = 3; mainPanel.add(positionComboBox, gbc);

        // 第8行：员工状态、入职日期
        gbc.gridx = 0; gbc.gridy = 7; mainPanel.add(new JLabel("员工状态:"), gbc);
        gbc.gridx = 1; mainPanel.add(employeeStatusComboBox, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("入职日期:"), gbc);
        gbc.gridx = 3; mainPanel.add(hireDateField, gbc);

        // 第9行：联系电话、邮箱
        gbc.gridx = 0; gbc.gridy = 8; mainPanel.add(new JLabel("联系电话:"), gbc);
        gbc.gridx = 1; mainPanel.add(phoneField, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("邮箱:"), gbc);
        gbc.gridx = 3; mainPanel.add(emailField, gbc);

        // 第10行：家庭住址
        gbc.gridx = 0; gbc.gridy = 9; mainPanel.add(new JLabel("家庭住址:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; mainPanel.add(homeAddressField, gbc);

        // 第11行：用户名、密码
        gbc.gridx = 0; gbc.gridy = 10; gbc.gridwidth = 1; mainPanel.add(new JLabel("用户名:*"), gbc);
        gbc.gridx = 1; mainPanel.add(usernameField, gbc);
        gbc.gridx = 2; mainPanel.add(new JLabel("密码:*"), gbc);
        gbc.gridx = 3; mainPanel.add(passwordField, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // 新增：加载岗位数据
    private void loadPositionData() {
        List<Position> positions = positionService.findAll();
        positionComboBox.addItem("");
        for (Position position : positions) {
            positionComboBox.addItem(position.getPositionName());
        }
    }

    // 原有loadDepartmentData保留，新增loadPositionData
    private void loadDepartmentData() {
        List<Department> departments = departmentService.findAll();
        departmentComboBox.addItem("");
        for (Department department : departments) {
            departmentComboBox.addItem(department.getName());
        }
    }

    // 加载医生数据（补充扩展字段）
    private void loadDoctorData() {
        if (doctor != null) {
            nameField.setText(doctor.getName());
            genderComboBox.setSelectedItem(doctor.getGender());
            ageField.setText(doctor.getAge() != null ? String.valueOf(doctor.getAge()) : "0");
            titleField.setText(doctor.getTitle());
            educationField.setText(doctor.getEducation());
            nationField.setText(doctor.getNation());
            nativePlaceField.setText(doctor.getNativePlace());
            idCardField.setText(doctor.getIdCard());
            maritalStatusComboBox.setSelectedItem(doctor.getMaritalStatus());
            healthStatusComboBox.setSelectedItem(doctor.getHealthStatus());
            workStartDateField.setText(doctor.getWorkStartDate() != null ?
                    doctor.getWorkStartDate().format(DateTimeFormatter.ISO_DATE) : "");
            employeeStatusComboBox.setSelectedItem(doctor.getEmployeeStatus());
            homeAddressField.setText(doctor.getHomeAddress());
            phoneField.setText(doctor.getPhone());
            emailField.setText(doctor.getEmail());
            hireDateField.setText(doctor.getHireDate() != null ?
                    doctor.getHireDate().format(DateTimeFormatter.ISO_DATE) : "");
            doctorNoField.setText(doctor.getDoctorNo());
            usernameField.setText(doctor.getUsername());
            passwordField.setText(doctor.getPassword());

            // 加载部门和岗位
            if (doctor.getDepartment() != null) {
                departmentComboBox.setSelectedItem(doctor.getDepartment().getName());
            }
            if (doctor.getPosition() != null) {
                positionComboBox.setSelectedItem(doctor.getPosition().getPositionName());
            }
        }
    }

    private void generateDoctorNo() {
        // 原有逻辑保留
    }

    // 保存医生信息（补充扩展字段）
    private void saveDoctor() {
        // 原有验证保留，新增字段验证（如身份证号）
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入姓名", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // 新增身份证号格式验证
        String idCard = idCardField.getText().trim();
        if (!idCard.isEmpty() && !idCard.matches("^\\d{17}[0-9Xx]$")) {
            JOptionPane.showMessageDialog(this, "身份证号格式不正确", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Doctor doctorToSave = doctor != null ? doctor : new Doctor();
            // 设置原有字段
            doctorToSave.setName(nameField.getText().trim());
            doctorToSave.setGender((String) genderComboBox.getSelectedItem());
            doctorToSave.setAge(Integer.parseInt(ageField.getText().trim()));
            doctorToSave.setTitle(titleField.getText().trim());
            doctorToSave.setUsername(usernameField.getText().trim());
            doctorToSave.setPassword(new String(passwordField.getPassword()));
            doctorToSave.setPhone(phoneField.getText().trim());
            doctorToSave.setEmail(emailField.getText().trim());
            // 设置新增字段
            doctorToSave.setEducation(educationField.getText().trim());
            doctorToSave.setNation(nationField.getText().trim());
            doctorToSave.setNativePlace(nativePlaceField.getText().trim());
            doctorToSave.setIdCard(idCard);
            doctorToSave.setMaritalStatus((String) maritalStatusComboBox.getSelectedItem());
            doctorToSave.setHealthStatus((String) healthStatusComboBox.getSelectedItem());
            doctorToSave.setEmployeeStatus((String) employeeStatusComboBox.getSelectedItem());
            doctorToSave.setHomeAddress(homeAddressField.getText().trim());
            // 设置日期
            if (!workStartDateField.getText().trim().isEmpty()) {
                doctorToSave.setWorkStartDate(LocalDate.parse(workStartDateField.getText().trim()));
            }
            if (!hireDateField.getText().trim().isEmpty()) {
                doctorToSave.setHireDate(LocalDate.parse(hireDateField.getText().trim()));
            }
            // 设置部门和岗位
            String deptName = (String) departmentComboBox.getSelectedItem();
            if (deptName != null && !deptName.isEmpty()) {
                doctorToSave.setDepartmentId(departmentService.findByName(deptName).getId());
            }
            String positionName = (String) positionComboBox.getSelectedItem();
            if (positionName != null && !positionName.isEmpty()) {
                doctorToSave.setPositionId(positionService.findByName(positionName).getId());
            }
            // 原有保存逻辑保留
            if (doctor == null) {
                doctorToSave.setDoctorNo(generateDoctorNoInternal());
            }
            boolean success = doctor == null ? doctorService.save(doctorToSave) : doctorService.update(doctorToSave);
            if (success) {
                saved = true;
                JOptionPane.showMessageDialog(this, "保存成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "保存失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String generateDoctorNoInternal() {
        // 原有逻辑保留
        String prefix = "D" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        int count = doctorService.count();
        return prefix + String.format("%04d", count + 1);
    }

    public boolean isSaved() { return saved; }
    private void setupEventHandlers() {
        saveButton.addActionListener(e -> saveDoctor());
        cancelButton.addActionListener(e -> dispose());
    }
}