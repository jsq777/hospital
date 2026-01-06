package com.hospital.ui;

import com.hospital.entity.Appointment;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.service.AppointmentService;
import com.hospital.service.DoctorService;
import com.hospital.service.PatientService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 预约信息对话框
 */
public class AppointmentDialog extends JDialog {
    
    private JComboBox<String> patientComboBox, doctorComboBox;
    private JTextField dateField, timeField, typeField;
    private JTextArea descriptionField;
    private JTextField durationField;
    private JButton saveButton, cancelButton;
    
    private final AppointmentService appointmentService;
    private final DoctorService doctorService;
    private final PatientService patientService;
    
    private final Appointment appointment;
    private boolean saved = false;
    
    public AppointmentDialog(JFrame parent, String title, Appointment appointment, 
                           DoctorService doctorService, PatientService patientService) {
        super(parent, title, true);
        this.appointment = appointment;
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.appointmentService = new AppointmentService();
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        loadComboBoxData();
        
        if (appointment != null) {
            loadAppointmentData();
        } else {
            generateAppointmentNo();
        }
        
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
    }
    
    private void initializeComponents() {
        // 下拉框（增大宽度）
        patientComboBox = new JComboBox<>();
        patientComboBox.setPreferredSize(new Dimension(250, 25)); // 下拉框更宽
        doctorComboBox = new JComboBox<>();
        doctorComboBox.setPreferredSize(new Dimension(250, 25));

        // 日期时间字段（放大宽度）
        dateField = new JTextField(20); // 原15 → 20
        timeField = new JTextField(20); // 原15 → 20

        // 其他字段（放大宽度）
        typeField = new JTextField(20); // 原20 → 20（保持，配合布局）
        descriptionField = new JTextArea(3, 30); // 原JTextField → JTextArea
        durationField = new JTextField(10); // 原10 → 10（保持）

        // 设置默认值
        durationField.setText("30");
        dateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_DATE));
        timeField.setText("09:00");

        // 按钮（增大尺寸）
        saveButton = new JButton("保存");
        cancelButton = new JButton("取消");
        saveButton.setPreferredSize(new Dimension(80, 30));
        cancelButton.setPreferredSize(new Dimension(80, 30));
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // 主面板
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8); // 增大组件间距
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL; // 组件水平填满单元格
        gbc.weightx = 1.0; // 分配剩余水平空间

        // 第一行：患者
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("患者:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3; // 占3列，让下拉框更宽
        mainPanel.add(patientComboBox, gbc);

        // 第二行：医生
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("医生:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        mainPanel.add(doctorComboBox, gbc);

        // 第三行：预约日期
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("预约日期:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2; // 日期输入框占2列
        mainPanel.add(dateField, gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE; // 提示文本不拉伸
        mainPanel.add(new JLabel("(YYYY-MM-DD)"), gbc);
        gbc.fill = GridBagConstraints.HORIZONTAL; // 恢复拉伸

        // 第四行：预约时间
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("预约时间:*"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        mainPanel.add(timeField, gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("(HH:MM)"), gbc);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 第五行：时长和类型
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("时长(分钟):"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(durationField, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("类型:"), gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 1;
        mainPanel.add(typeField, gbc);

        // 第六行：描述（改为多行文本框，更易输入）
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        mainPanel.add(new JLabel("描述:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        // 替换为JTextArea（原JTextField），支持多行输入
        JScrollPane descScroll = new JScrollPane(descriptionField);
        descScroll.setPreferredSize(new Dimension(300, 80)); // 设置高度
        mainPanel.add(descScroll, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventHandlers() {
        saveButton.addActionListener(e -> saveAppointment());
        cancelButton.addActionListener(e -> dispose());
    }
    
    private void loadComboBoxData() {
        // 加载患者数据
        List<Patient> patients = patientService.findAll();
        for (Patient patient : patients) {
            patientComboBox.addItem(patient.getName() + " (" + patient.getPatientNo() + ")");
        }
        
        // 加载医生数据
        List<Doctor> doctors = doctorService.findAll();
        for (Doctor doctor : doctors) {
            doctorComboBox.addItem(doctor.getName() + " (" + doctor.getTitle() + ")");
        }
    }
    
    private void loadAppointmentData() {
        if (appointment != null) {
            // 设置患者
            if (appointment.getPatient() != null) {
                String patientInfo = appointment.getPatient().getName() + " (" + appointment.getPatient().getPatientNo() + ")";
                patientComboBox.setSelectedItem(patientInfo);
            }
            
            // 设置医生
            if (appointment.getDoctor() != null) {
                String doctorInfo = appointment.getDoctor().getName() + " (" + appointment.getDoctor().getTitle() + ")";
                doctorComboBox.setSelectedItem(doctorInfo);
            }
            
            // 设置日期时间
            dateField.setText(appointment.getAppointmentDate().format(DateTimeFormatter.ISO_DATE));
            timeField.setText(appointment.getAppointmentTime().format(DateTimeFormatter.ofPattern("HH:mm")));
            
            // 设置其他字段
            typeField.setText(appointment.getType());
            descriptionField.setText(appointment.getDescription()); // 直接设置，JTextArea支持setText
            durationField.setText(String.valueOf(appointment.getDuration()));
        }
    }
    
    private void generateAppointmentNo() {
        // 这里只是显示，实际编号在保存时生成
    }
    
    private void saveAppointment() {
        // 数据验证
        if (patientComboBox.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "请选择患者", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (doctorComboBox.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "请选择医生", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // 验证日期格式
        LocalDate date;
        try {
            date = LocalDate.parse(dateField.getText().trim(), DateTimeFormatter.ISO_DATE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "日期格式不正确 (YYYY-MM-DD)", "提示", JOptionPane.WARNING_MESSAGE);
            dateField.requestFocus();
            return;
        }
        
        // 验证时间格式
        LocalTime time;
        try {
            time = LocalTime.parse(timeField.getText().trim(), DateTimeFormatter.ofPattern("HH:mm"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "时间格式不正确 (HH:MM)", "提示", JOptionPane.WARNING_MESSAGE);
            timeField.requestFocus();
            return;
        }
        
        // 验证时长
        int duration;
        try {
            duration = Integer.parseInt(durationField.getText().trim());
            if (duration <= 0 || duration > 120) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "时长必须是1-120之间的数字", "提示", JOptionPane.WARNING_MESSAGE);
            durationField.requestFocus();
            return;
        }
        
        try {
            // 创建或更新预约对象
            Appointment appointmentToSave = appointment != null ? appointment : new Appointment();
            
            // 获取选中的患者和医生
            String selectedPatient = (String) patientComboBox.getSelectedItem();
            String selectedDoctor = (String) doctorComboBox.getSelectedItem();
            
            // 解析患者信息
            String patientName = selectedPatient.substring(0, selectedPatient.indexOf("(")).trim();
            Patient patient = patientService.findByName(patientName).get(0);
            appointmentToSave.setPatientId(patient.getId());
            
            // 解析医生信息
            String doctorName = selectedDoctor.substring(0, selectedDoctor.indexOf("(")).trim();
            Doctor doctor = doctorService.findByName(doctorName).get(0);
            appointmentToSave.setDoctorId(doctor.getId());
            
            // 设置预约信息
            appointmentToSave.setAppointmentDate(date);
            appointmentToSave.setAppointmentTime(time);
            appointmentToSave.setDuration(duration);
            appointmentToSave.setType(typeField.getText().trim());
            appointmentToSave.setDescription(descriptionField.getText().trim());
            
            // 如果是新预约，生成编号
            if (appointment == null) {
                appointmentToSave.setAppointmentNo(appointmentService.generateAppointmentNo());
            }
            
            // 检查时间段是否可用
            if (!appointmentService.isTimeSlotAvailable(doctor.getId(), date, time)) {
                JOptionPane.showMessageDialog(this, "该时间段已被预约", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 保存预约信息
            boolean success = appointment == null ? 
                appointmentService.save(appointmentToSave) : 
                appointmentService.update(appointmentToSave);
            
            if (success) {
                saved = true;
                JOptionPane.showMessageDialog(this, "保存成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "保存失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "保存时发生错误: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isSaved() {
        return saved;
    }
}