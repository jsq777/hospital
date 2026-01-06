package com.hospital.ui;

import com.hospital.entity.MedicalRecord;
import com.hospital.entity.Patient;
import com.hospital.entity.Doctor;
import com.hospital.service.MedicalRecordService;
import com.hospital.service.PatientService;
import com.hospital.service.DoctorService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 病历信息对话框
 */
public class MedicalRecordDialog extends JDialog {

    private JTextField recordNoField, diagnosisDateField, followUpDateField;
    // 1. 替换为下拉框（核心修改）
    private JComboBox<Patient> patientComboBox;
    private JComboBox<Doctor> doctorComboBox;
    private JTextArea chiefComplaintArea, presentIllnessArea, pastHistoryArea;
    private JTextArea physicalExaminationArea, diagnosisArea, treatmentPlanArea;
    private JTextArea prescriptionArea, notesArea;
    private JComboBox<String> statusComboBox;
    private JButton saveButton, cancelButton;

    private final MedicalRecordService medicalRecordService;
    private final PatientService patientService; // 新增患者服务
    private final DoctorService doctorService;   // 新增医生服务
    private final MedicalRecord medicalRecord;
    private boolean saved = false;

    public MedicalRecordDialog(JFrame parent, String title, MedicalRecord medicalRecord) {
        super(parent, title, true);
        this.medicalRecord = medicalRecord;
        this.medicalRecordService = new MedicalRecordService();
        this.patientService = new PatientService(); // 初始化患者服务
        this.doctorService = new DoctorService();   // 初始化医生服务

        initializeComponents();
        setupLayout();
        setupEventHandlers();

        if (medicalRecord != null) {
            loadMedicalRecordData();
        } else {
            generateRecordNo(); // 新增病历自动生成编号
            diagnosisDateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_DATE));
        }

        setSize(900, 600);
        setLocationRelativeTo(parent);
        setResizable(true);
    }

    private void initializeComponents() {
        // 基本信息字段
        recordNoField = new JTextField(20);
        // 2. 新增病历允许编辑编号（或自动生成后设为只读）
        recordNoField.setEditable(medicalRecord == null);
        diagnosisDateField = new JTextField(15);
        followUpDateField = new JTextField(15);

        // 3. 替换患者/医生输入框为下拉框（核心修改）
        patientComboBox = new JComboBox<>();
        doctorComboBox = new JComboBox<>();
        // 加载患者/医生数据到下拉框
        loadPatientData();
        loadDoctorData();

        // 病历内容
        chiefComplaintArea = new JTextArea(3, 40);
        presentIllnessArea = new JTextArea(3, 40);
        pastHistoryArea = new JTextArea(3, 40);
        physicalExaminationArea = new JTextArea(3, 40);
        diagnosisArea = new JTextArea(3, 40);
        treatmentPlanArea = new JTextArea(3, 40);
        prescriptionArea = new JTextArea(3, 40);
        notesArea = new JTextArea(2, 40);

        // 设置文本区域自动换行
        chiefComplaintArea.setLineWrap(true);
        presentIllnessArea.setLineWrap(true);
        pastHistoryArea.setLineWrap(true);
        physicalExaminationArea.setLineWrap(true);
        diagnosisArea.setLineWrap(true);
        treatmentPlanArea.setLineWrap(true);
        prescriptionArea.setLineWrap(true);
        notesArea.setLineWrap(true);

        // 状态选择
        statusComboBox = new JComboBox<>(new String[]{"初诊", "复诊", "转科", "出院"});

        // 按钮
        saveButton = new JButton("保存");
        cancelButton = new JButton("取消");
    }

    // 4. 加载患者数据到下拉框
    private void loadPatientData() {
        List<Patient> patients = patientService.findAll(); // 查询所有患者
        DefaultComboBoxModel<Patient> model = new DefaultComboBoxModel<>();
        model.addElement(null); // 空选项，提示选择
        for (Patient p : patients) {
            model.addElement(p);
        }
        patientComboBox.setModel(model);
        // 下拉框显示患者姓名
        patientComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Patient) {
                    setText(((Patient) value).getName());
                } else {
                    setText("-- 请选择患者 --");
                }
                return this;
            }
        });
    }

    // 5. 加载医生数据到下拉框
    private void loadDoctorData() {
        List<Doctor> doctors = doctorService.findAll(); // 查询所有医生
        DefaultComboBoxModel<Doctor> model = new DefaultComboBoxModel<>();
        model.addElement(null); // 空选项，提示选择
        for (Doctor d : doctors) {
            model.addElement(d);
        }
        doctorComboBox.setModel(model);
        // 下拉框显示医生姓名
        doctorComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Doctor) {
                    setText(((Doctor) value).getName());
                } else {
                    setText("-- 请选择医生 --");
                }
                return this;
            }
        });
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // 创建选项卡面板
        JTabbedPane tabbedPane = new JTabbedPane();

        // 基本信息面板
        JPanel basicPanel = createBasicInfoPanel();
        tabbedPane.addTab("基本信息", basicPanel);

        // 病历内容面板
        JPanel contentPanel = createMedicalContentPanel();
        tabbedPane.addTab("病历内容", contentPanel);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(tabbedPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createBasicInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // 病历编号
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("病历编号:*"), gbc);

        gbc.gridx = 1;
        panel.add(recordNoField, gbc);

        // 诊断日期
        gbc.gridx = 2;
        panel.add(new JLabel("诊断日期:*"), gbc);

        gbc.gridx = 3;
        panel.add(diagnosisDateField, gbc);

        gbc.gridx = 4;
        panel.add(new JLabel("(YYYY-MM-DD)"), gbc);

        // 患者姓名（替换为下拉框）
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("患者姓名:*"), gbc);

        gbc.gridx = 1;
        panel.add(patientComboBox, gbc);

        // 医生姓名（替换为下拉框）
        gbc.gridx = 2;
        panel.add(new JLabel("医生姓名:*"), gbc);

        gbc.gridx = 3;
        panel.add(doctorComboBox, gbc);

        // 复诊日期
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("复诊日期:"), gbc);

        gbc.gridx = 1;
        panel.add(followUpDateField, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("(YYYY-MM-DD)"), gbc);

        // 状态
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("状态:"), gbc);

        gbc.gridx = 1;
        panel.add(statusComboBox, gbc);

        return panel;
    }

    // 以下方法仅修改关键逻辑，其余保持不变
    private JPanel createMedicalContentPanel() {
        // 原代码不变，直接复用
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;

        // 主诉
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("主诉:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(chiefComplaintArea), gbc);

        // 现病史
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(new JLabel("现病史:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(presentIllnessArea), gbc);

        // 既往史
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        panel.add(new JLabel("既往史:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(pastHistoryArea), gbc);

        // 体格检查
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        panel.add(new JLabel("体格检查:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(physicalExaminationArea), gbc);

        // 诊断结果
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        panel.add(new JLabel("诊断结果:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(diagnosisArea), gbc);

        // 治疗方案
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        panel.add(new JLabel("治疗方案:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(treatmentPlanArea), gbc);

        // 处方
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        panel.add(new JLabel("处方:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(prescriptionArea), gbc);

        // 备注
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        panel.add(new JLabel("备注:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panel.add(new JScrollPane(notesArea), gbc);

        return panel;
    }

    private void setupEventHandlers() {
        saveButton.addActionListener(e -> saveMedicalRecord());
        cancelButton.addActionListener(e -> dispose());
    }

    private void loadMedicalRecordData() {
        if (medicalRecord != null) {
            recordNoField.setText(medicalRecord.getRecordNo());
            recordNoField.setEditable(false); // 编辑时编号只读
            diagnosisDateField.setText(medicalRecord.getDiagnosisDate().format(DateTimeFormatter.ISO_DATE));

            if (medicalRecord.getFollowUpDate() != null) {
                followUpDateField.setText(medicalRecord.getFollowUpDate().format(DateTimeFormatter.ISO_DATE));
            }

            // 编辑时选中对应患者/医生
            if (medicalRecord.getPatient() != null) {
                patientComboBox.setSelectedItem(medicalRecord.getPatient());
            }

            if (medicalRecord.getDoctor() != null) {
                doctorComboBox.setSelectedItem(medicalRecord.getDoctor());
            }

            statusComboBox.setSelectedItem(medicalRecord.getStatus());

            // 病历内容
            chiefComplaintArea.setText(medicalRecord.getChiefComplaint());
            presentIllnessArea.setText(medicalRecord.getPresentIllness());
            pastHistoryArea.setText(medicalRecord.getPastHistory());
            physicalExaminationArea.setText(medicalRecord.getPhysicalExamination());
            diagnosisArea.setText(medicalRecord.getDiagnosis());
            treatmentPlanArea.setText(medicalRecord.getTreatmentPlan());
            prescriptionArea.setText(medicalRecord.getPrescription());
            notesArea.setText(medicalRecord.getNotes());
        }
    }

    // 6. 自动生成唯一病历编号（示例逻辑）
    private void generateRecordNo() {
        if (medicalRecord == null) {
            String prefix = "MR" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            // 调用服务生成自增后缀（如MR20251210001）
            String recordNo = medicalRecordService.generateRecordNo();
            recordNoField.setText(recordNo);
        }
    }

    private void saveMedicalRecord() {
        // 补充患者/医生选择校验
        if (patientComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "请选择患者", "提示", JOptionPane.WARNING_MESSAGE);
            patientComboBox.requestFocus();
            return;
        }

        if (doctorComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "请选择医生", "提示", JOptionPane.WARNING_MESSAGE);
            doctorComboBox.requestFocus();
            return;
        }

        // 原有的日期/主诉/诊断校验
        if (diagnosisDateField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入诊断日期", "提示", JOptionPane.WARNING_MESSAGE);
            diagnosisDateField.requestFocus();
            return;
        }

        if (chiefComplaintArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入主诉", "提示", JOptionPane.WARNING_MESSAGE);
            chiefComplaintArea.requestFocus();
            return;
        }

        if (diagnosisArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入诊断结果", "提示", JOptionPane.WARNING_MESSAGE);
            diagnosisArea.requestFocus();
            return;
        }

        try {
            // 创建或更新病历对象
            MedicalRecord recordToSave = medicalRecord != null ? medicalRecord : new MedicalRecord();

            // 设置基本信息
            recordToSave.setRecordNo(recordNoField.getText().trim()); // 绑定病历编号
            recordToSave.setPatient((Patient) patientComboBox.getSelectedItem()); // 绑定患者
            recordToSave.setDoctor((Doctor) doctorComboBox.getSelectedItem());   // 绑定医生
            recordToSave.setChiefComplaint(chiefComplaintArea.getText().trim());
            recordToSave.setPresentIllness(presentIllnessArea.getText().trim());
            recordToSave.setPastHistory(pastHistoryArea.getText().trim());
            recordToSave.setPhysicalExamination(physicalExaminationArea.getText().trim());
            recordToSave.setDiagnosis(diagnosisArea.getText().trim());
            recordToSave.setTreatmentPlan(treatmentPlanArea.getText().trim());
            recordToSave.setPrescription(prescriptionArea.getText().trim());
            recordToSave.setNotes(notesArea.getText().trim());
            recordToSave.setStatus((String) statusComboBox.getSelectedItem());

            // 设置日期
            LocalDate diagnosisDate = LocalDate.parse(diagnosisDateField.getText().trim(), DateTimeFormatter.ISO_DATE);
            recordToSave.setDiagnosisDate(diagnosisDate);

            if (!followUpDateField.getText().trim().isEmpty()) {
                LocalDate followUpDate = LocalDate.parse(followUpDateField.getText().trim(), DateTimeFormatter.ISO_DATE);
                recordToSave.setFollowUpDate(followUpDate);
            }

            // 保存病历信息
            boolean success = medicalRecord == null ?
                    medicalRecordService.save(recordToSave) :
                    medicalRecordService.update(recordToSave);

            if (success) {
                saved = true;
                JOptionPane.showMessageDialog(this, "保存成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "保存失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "保存时发生错误: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public boolean isSaved() {
        return saved;
    }
}