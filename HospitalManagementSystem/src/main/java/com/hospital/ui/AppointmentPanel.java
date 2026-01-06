package com.hospital.ui;

import com.hospital.entity.Appointment;
import com.hospital.service.AppointmentService;
import com.hospital.service.DoctorService;
import com.hospital.service.PatientService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 预约管理面板
 */
public class AppointmentPanel extends JPanel {
    
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton, addButton, editButton, deleteButton, refreshButton;
    private JComboBox<String> statusFilterComboBox;
    
    private final AppointmentService appointmentService;
    private final DoctorService doctorService;
    private final PatientService patientService;
    
    public AppointmentPanel() {
        this.appointmentService = new AppointmentService();
        this.doctorService = new DoctorService();
        this.patientService = new PatientService();
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadData();
    }
    
    private void initializeComponents() {
        // 创建表格
        String[] columnNames = {"ID", "预约编号", "患者姓名", "医生姓名", "预约日期", "预约时间", "类型", "状态", "描述"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        appointmentTable = new JTable(tableModel);
        appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        appointmentTable.getTableHeader().setReorderingAllowed(false);
        
        // 设置列宽
        appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        appointmentTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        appointmentTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        appointmentTable.getColumnModel().getColumn(5).setPreferredWidth(80);
        appointmentTable.getColumnModel().getColumn(6).setPreferredWidth(80);
        appointmentTable.getColumnModel().getColumn(7).setPreferredWidth(80);
        
        // 创建搜索组件
        searchField = new JTextField(20);
        searchButton = new JButton("搜索");
        
        // 状态筛选
        statusFilterComboBox = new JComboBox<>(new String[]{"全部", "预约中", "已完成", "已取消", "已过期"});
        
        // 创建功能按钮
        addButton = new JButton("添加");
        editButton = new JButton("编辑");
        deleteButton = new JButton("删除");
        refreshButton = new JButton("刷新");
        
        // 设置按钮图标
        searchButton.setText("🔍 " + searchButton.getText());
        addButton.setText("➕ " + addButton.getText());
        editButton.setText("✏️ " + editButton.getText());
        deleteButton.setText("🗑️ " + deleteButton.getText());
        refreshButton.setText("🔄 " + refreshButton.getText());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // 搜索面板
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("搜索:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(new JLabel("状态:"));
        searchPanel.add(statusFilterComboBox);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        // 顶部面板
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        // 表格面板
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("预约列表"));
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // 搜索按钮事件
        searchButton.addActionListener(e -> searchAppointments());
        
        // 回车键搜索
        searchField.addActionListener(e -> searchAppointments());
        
        // 状态筛选
        statusFilterComboBox.addActionListener(e -> filterByStatus());
        
        // 添加按钮事件
        addButton.addActionListener(e -> showAddDialog());
        
        // 编辑按钮事件
        editButton.addActionListener(e -> showEditDialog());
        
        // 删除按钮事件
        deleteButton.addActionListener(e -> deleteAppointment());
        
        // 刷新按钮事件
        refreshButton.addActionListener(e -> loadData());
        
        // 表格双击编辑
        appointmentTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    showEditDialog();
                }
            }
        });
    }
    
    public void refreshData() {
        loadData();
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        List<Appointment> appointments = appointmentService.findAll();
        
        for (Appointment appointment : appointments) {
            Object[] row = {
                appointment.getId(),
                appointment.getAppointmentNo(),
                appointment.getPatient() != null ? appointment.getPatient().getName() : "",
                appointment.getDoctor() != null ? appointment.getDoctor().getName() : "",
                appointment.getAppointmentDate().format(DateTimeFormatter.ISO_DATE),
                appointment.getAppointmentTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                appointment.getType() != null ? appointment.getType() : "",
                appointment.getStatus(),
                appointment.getDescription() != null ? appointment.getDescription() : ""
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchAppointments() {
        String keyword = searchField.getText().trim();
        tableModel.setRowCount(0);
        
        List<Appointment> appointments;
        if (keyword.isEmpty()) {
            appointments = appointmentService.findAll();
        } else {
            // 这里可以按患者姓名或医生姓名搜索
            appointments = appointmentService.findAll(); // 简化实现
        }
        
        for (Appointment appointment : appointments) {
            Object[] row = {
                appointment.getId(),
                appointment.getAppointmentNo(),
                appointment.getPatient() != null ? appointment.getPatient().getName() : "",
                appointment.getDoctor() != null ? appointment.getDoctor().getName() : "",
                appointment.getAppointmentDate().format(DateTimeFormatter.ISO_DATE),
                appointment.getAppointmentTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                appointment.getType() != null ? appointment.getType() : "",
                appointment.getStatus(),
                appointment.getDescription() != null ? appointment.getDescription() : ""
            };
            tableModel.addRow(row);
        }
    }
    
    private void filterByStatus() {
        String selectedStatus = (String) statusFilterComboBox.getSelectedItem();
        if ("全部".equals(selectedStatus)) {
            loadData();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Appointment> appointments = appointmentService.findAll();
        
        for (Appointment appointment : appointments) {
            if (selectedStatus.equals(appointment.getStatus())) {
                Object[] row = {
                    appointment.getId(),
                    appointment.getAppointmentNo(),
                    appointment.getPatient() != null ? appointment.getPatient().getName() : "",
                    appointment.getDoctor() != null ? appointment.getDoctor().getName() : "",
                    appointment.getAppointmentDate().format(DateTimeFormatter.ISO_DATE),
                    appointment.getAppointmentTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                    appointment.getType() != null ? appointment.getType() : "",
                    appointment.getStatus(),
                    appointment.getDescription() != null ? appointment.getDescription() : ""
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void showAddDialog() {
        AppointmentDialog dialog = new AppointmentDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                "添加预约", null, doctorService, patientService);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void showEditDialog() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的预约", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer appointmentId = (Integer) tableModel.getValueAt(selectedRow, 0);
        Appointment appointment = appointmentService.findById(appointmentId);
        
        AppointmentDialog dialog = new AppointmentDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                "编辑预约", appointment, doctorService, patientService);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void deleteAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的预约", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer appointmentId = (Integer) tableModel.getValueAt(selectedRow, 0);
        String appointmentNo = (String) tableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "确定要删除预约 '" + appointmentNo + "' 吗？", 
                "确认删除", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (appointmentService.delete(appointmentId)) {
                JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}