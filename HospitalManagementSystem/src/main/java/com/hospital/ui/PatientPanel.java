package com.hospital.ui;

import com.hospital.entity.Patient;
import com.hospital.service.PatientService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 患者管理面板
 */
public class PatientPanel extends JPanel {
    
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton, addButton, editButton, deleteButton, refreshButton;
    
    private final PatientService patientService;
    
    public PatientPanel() {
        this.patientService = new PatientService();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadData();
    }
    
    private void initializeComponents() {
        // 创建表格
        String[] columnNames = {"ID", "患者编号", "姓名", "性别", "年龄", "联系电话", "身份证号", "出生日期", "血型", "紧急联系人"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        patientTable = new JTable(tableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.getTableHeader().setReorderingAllowed(false);
        
        // 设置列宽
        patientTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        patientTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        patientTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        patientTable.getColumnModel().getColumn(3).setPreferredWidth(50);
        patientTable.getColumnModel().getColumn(4).setPreferredWidth(50);
        patientTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        patientTable.getColumnModel().getColumn(6).setPreferredWidth(150);
        
        // 创建搜索组件
        searchField = new JTextField(20);
        searchButton = new JButton("搜索");
        
        // 创建功能按钮
        addButton = new JButton("添加");
        editButton = new JButton("编辑");
        deleteButton = new JButton("删除");
        refreshButton = new JButton("刷新");
        
        // 设置按钮图标（使用Unicode表情符号）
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
        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("患者列表"));
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // 搜索按钮事件
        searchButton.addActionListener(e -> searchPatients());
        
        // 回车键搜索
        searchField.addActionListener(e -> searchPatients());
        
        // 添加按钮事件
        addButton.addActionListener(e -> showAddDialog());
        
        // 编辑按钮事件
        editButton.addActionListener(e -> showEditDialog());
        
        // 删除按钮事件
        deleteButton.addActionListener(e -> deletePatient());
        
        // 刷新按钮事件
        refreshButton.addActionListener(e -> loadData());
        
        // 表格双击编辑
        patientTable.addMouseListener(new java.awt.event.MouseAdapter() {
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
        List<Patient> patients = patientService.findAll();
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getId(),
                patient.getPatientNo(),
                patient.getName(),
                patient.getGender(),
                patient.getAge(),
                patient.getPhone(),
                patient.getIdCard(),
                patient.getBirthDate() != null ? patient.getBirthDate().format(DateTimeFormatter.ISO_DATE) : "",
                patient.getBloodType(),
                patient.getEmergencyContact()
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchPatients() {
        String keyword = searchField.getText().trim();
        tableModel.setRowCount(0);
        
        List<Patient> patients;
        if (keyword.isEmpty()) {
            patients = patientService.findAll();
        } else {
            patients = patientService.findByName(keyword);
        }
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getId(),
                patient.getPatientNo(),
                patient.getName(),
                patient.getGender(),
                patient.getAge(),
                patient.getPhone(),
                patient.getIdCard(),
                patient.getBirthDate() != null ? patient.getBirthDate().format(DateTimeFormatter.ISO_DATE) : "",
                patient.getBloodType(),
                patient.getEmergencyContact()
            };
            tableModel.addRow(row);
        }
    }
    
    private void showAddDialog() {
        PatientDialog dialog = new PatientDialog((JFrame) SwingUtilities.getWindowAncestor(this), "添加患者", null);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void showEditDialog() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的患者", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer patientId = (Integer) tableModel.getValueAt(selectedRow, 0);
        Patient patient = patientService.findById(patientId);
        
        PatientDialog dialog = new PatientDialog((JFrame) SwingUtilities.getWindowAncestor(this), "编辑患者", patient);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的患者", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer patientId = (Integer) tableModel.getValueAt(selectedRow, 0);
        String patientName = (String) tableModel.getValueAt(selectedRow, 2);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "确定要删除患者 '" + patientName + "' 吗？", 
                "确认删除", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (patientService.delete(patientId)) {
                JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}