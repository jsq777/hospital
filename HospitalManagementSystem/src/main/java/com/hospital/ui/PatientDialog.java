package com.hospital.ui;

import com.hospital.entity.Patient;
import com.hospital.service.PatientService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 患者信息对话框
 */
public class PatientDialog extends JDialog {

    private JTextField nameField, ageField, phoneField, emailField, addressField;
    private JTextField idCardField, emergencyContactField, emergencyPhoneField;
    private JComboBox<String> genderComboBox, bloodTypeComboBox;
    private JTextArea allergiesArea, medicalHistoryArea;
    private JButton saveButton, cancelButton;

    private final PatientService patientService;
    private final Patient patient;
    private boolean saved = false;

    public PatientDialog(JFrame parent, String title, Patient patient) {
        super(parent, title, true);
        this.patientService = new PatientService();
        this.patient = patient;

        initializeComponents();
        setupLayout();
        setupEventHandlers();

        if (patient != null) {
            loadPatientData();
        } else {
            generatePatientNo();
        }

        setSize(800, 600);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void initializeComponents() {
        // 基本信息字段
        nameField = new JTextField(25);
        ageField = new JTextField(15);
        phoneField = new JTextField(25);
        emailField = new JTextField(25);
        addressField = new JTextField(40);

        // 身份证和紧急联系人
        idCardField = new JTextField(20);
        emergencyContactField = new JTextField(25);
        emergencyPhoneField = new JTextField(25);

        // 下拉框
        genderComboBox = new JComboBox<>(new String[]{"男", "女"});
        bloodTypeComboBox = new JComboBox<>(new String[]{"", "A", "B", "AB", "O"});

        // 文本区域
        allergiesArea = new JTextArea(4, 40);
        medicalHistoryArea = new JTextArea(4, 40);
        allergiesArea.setLineWrap(true);
        medicalHistoryArea.setLineWrap(true);

        // 按钮
        saveButton = new JButton("保存");
        cancelButton = new JButton("取消");

        // 设置默认值
        ageField.setText("0");
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // 主面板
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL; //让组件水平填满单元格（关键）
        gbc.weightx = 1.0; //分配剩余水平空间（关键）
        // 第一行：姓名、性别
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("姓名:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(nameField, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("性别:*"), gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        mainPanel.add(genderComboBox, gbc);
        // 第二行：年龄、联系电话
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("年龄:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(ageField, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("联系电话:*"), gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        mainPanel.add(phoneField, gbc);
        // 第三行：身份证号、邮箱
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("身份证号:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(idCardField, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("邮箱:"), gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        mainPanel.add(emailField, gbc);

        // 第四行：地址
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("地址:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3; // 占3列（从x=1到x=3）
        mainPanel.add(addressField, gbc);

        // 第五行：紧急联系人、血型
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("紧急联系人:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(emergencyContactField, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("血型:"), gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        mainPanel.add(bloodTypeComboBox, gbc);

        // 第六行：紧急联系电话
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("紧急联系电话:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        mainPanel.add(emergencyPhoneField, gbc);

        // 第七行：过敏史
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("过敏史:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        mainPanel.add(new JScrollPane(allergiesArea), gbc);

        // 第八行：既往病史
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("既往病史:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        mainPanel.add(new JScrollPane(medicalHistoryArea), gbc);


        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        saveButton.addActionListener(e -> savePatient());
        cancelButton.addActionListener(e -> dispose());
    }

    private void loadPatientData() {
        if (patient != null) {
            nameField.setText(patient.getName());
            genderComboBox.setSelectedItem(patient.getGender());
            ageField.setText(patient.getAge() != null ? String.valueOf(patient.getAge()) : "0");
            phoneField.setText(patient.getPhone());
            emailField.setText(patient.getEmail());
            addressField.setText(patient.getAddress());
            idCardField.setText(patient.getIdCard());
            emergencyContactField.setText(patient.getEmergencyContact());
            emergencyPhoneField.setText(patient.getEmergencyPhone());
            bloodTypeComboBox.setSelectedItem(patient.getBloodType());
            allergiesArea.setText(patient.getAllergies());
            medicalHistoryArea.setText(patient.getMedicalHistory());
        }
    }

    private void generatePatientNo() {
        // 这里只是显示，实际编号在保存时生成
    }

    private void savePatient() {
        // 数据验证
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入姓名", "提示", JOptionPane.WARNING_MESSAGE);
            nameField.requestFocus();
            return;
        }

        if (phoneField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入联系电话", "提示", JOptionPane.WARNING_MESSAGE);
            phoneField.requestFocus();
            return;
        }

        // 验证手机号格式
        String phone = phoneField.getText().trim();
        if (!phone.matches("^1[3-9]\\d{9}$")) {
            JOptionPane.showMessageDialog(this, "手机号格式不正确", "提示", JOptionPane.WARNING_MESSAGE);
            phoneField.requestFocus();
            return;
        }

        // 验证身份证号格式
        String idCard = idCardField.getText().trim();
        if (!idCard.isEmpty() && !idCard.matches("^\\d{17}[0-9Xx]$")) {
            JOptionPane.showMessageDialog(this, "身份证号格式不正确", "提示", JOptionPane.WARNING_MESSAGE);
            idCardField.requestFocus();
            return;
        }

        try {
            // 创建或更新患者对象
            Patient patientToSave = patient != null ? patient : new Patient();

            patientToSave.setName(nameField.getText().trim());
            patientToSave.setGender((String) genderComboBox.getSelectedItem());
            patientToSave.setAge(Integer.parseInt(ageField.getText().trim()));
            patientToSave.setPhone(phone);
            patientToSave.setEmail(emailField.getText().trim());
            patientToSave.setAddress(addressField.getText().trim());
            patientToSave.setIdCard(idCard);
            patientToSave.setEmergencyContact(emergencyContactField.getText().trim());
            patientToSave.setEmergencyPhone(emergencyPhoneField.getText().trim());
            patientToSave.setBloodType((String) bloodTypeComboBox.getSelectedItem());
            patientToSave.setAllergies(allergiesArea.getText().trim());
            patientToSave.setMedicalHistory(medicalHistoryArea.getText().trim());

            // 如果是新患者，生成编号
            if (patient == null) {
                patientToSave.setPatientNo(patientService.generatePatientNo());
            }

            // 保存患者信息
            boolean success = patient == null ?
                    patientService.save(patientToSave) :
                    patientService.update(patientToSave);

            if (success) {
                saved = true;
                JOptionPane.showMessageDialog(this, "保存成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "保存失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "年龄必须是数字", "提示", JOptionPane.WARNING_MESSAGE);
            ageField.requestFocus();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "保存时发生错误: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return saved;
    }
}