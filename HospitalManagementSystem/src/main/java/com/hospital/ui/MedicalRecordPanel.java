package com.hospital.ui;

import com.hospital.entity.MedicalRecord;
import com.hospital.service.MedicalRecordService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 病历管理面板
 */
public class MedicalRecordPanel extends JPanel {
    
    private JTable medicalRecordTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton, addButton, editButton, deleteButton, refreshButton;
    private JComboBox<String> statusFilterComboBox;
    
    private final MedicalRecordService medicalRecordService;
    
    public MedicalRecordPanel() {
        this.medicalRecordService = new MedicalRecordService();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadData();
    }
    
    private void initializeComponents() {
        // 创建表格
        String[] columnNames = {"ID", "病历编号", "患者ID","患者姓名", "医生姓名", "诊断日期", "诊断结果", "状态"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        medicalRecordTable = new JTable(tableModel);
        medicalRecordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medicalRecordTable.getTableHeader().setReorderingAllowed(false);
        
        // 设置列宽
        medicalRecordTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        medicalRecordTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        medicalRecordTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        medicalRecordTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        medicalRecordTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        medicalRecordTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        medicalRecordTable.getColumnModel().getColumn(5).setPreferredWidth(200);
        medicalRecordTable.getColumnModel().getColumn(6).setPreferredWidth(80);
        
        // 创建搜索组件
        searchField = new JTextField(20);
        searchButton = new JButton("搜索");
        
        // 状态筛选
        statusFilterComboBox = new JComboBox<>(new String[]{"全部", "初诊", "复诊", "转科", "出院"});
        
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
        JScrollPane scrollPane = new JScrollPane(medicalRecordTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("病历列表"));
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // 搜索按钮事件
        searchButton.addActionListener(e -> searchMedicalRecords());
        
        // 回车键搜索
        searchField.addActionListener(e -> searchMedicalRecords());
        
        // 状态筛选
        statusFilterComboBox.addActionListener(e -> filterByStatus());
        
        // 添加按钮事件
        addButton.addActionListener(e -> showAddDialog());
        
        // 编辑按钮事件
        editButton.addActionListener(e -> showEditDialog());
        
        // 删除按钮事件
        deleteButton.addActionListener(e -> deleteMedicalRecord());
        
        // 刷新按钮事件
        refreshButton.addActionListener(e -> loadData());
        
        // 表格双击编辑
        medicalRecordTable.addMouseListener(new java.awt.event.MouseAdapter() {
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
        List<MedicalRecord> records = medicalRecordService.findAll();
        
        for (MedicalRecord record : records) {
            Object[] row = {
                record.getId(),
                record.getRecordNo(),
                record.getPatient() != null ? record.getPatient().getName() : "",
                record.getDoctor() != null ? record.getDoctor().getName() : "",
                record.getDiagnosisDate().format(DateTimeFormatter.ISO_DATE),
                record.getDiagnosis(),
                record.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchMedicalRecords() {
        String keyword = searchField.getText().trim();
        tableModel.setRowCount(0);
        
        List<MedicalRecord> records;
        if (keyword.isEmpty()) {
            records = medicalRecordService.findAll();
        } else {
            // 这里可以按患者姓名或医生姓名搜索
            records = medicalRecordService.findAll(); // 简化实现
        }
        
        for (MedicalRecord record : records) {
            Object[] row = {
                record.getId(),
                record.getRecordNo(),
                record.getPatient() != null ? record.getPatient().getName() : "",
                record.getDoctor() != null ? record.getDoctor().getName() : "",
                record.getDiagnosisDate().format(DateTimeFormatter.ISO_DATE),
                record.getDiagnosis(),
                record.getStatus()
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
        List<MedicalRecord> records = medicalRecordService.findAll();
        
        for (MedicalRecord record : records) {
            if (selectedStatus.equals(record.getStatus())) {
                Object[] row = {
                    record.getId(),
                    record.getRecordNo(),
                    record.getPatient() != null ? record.getPatient().getName() : "",
                    record.getDoctor() != null ? record.getDoctor().getName() : "",
                    record.getDiagnosisDate().format(DateTimeFormatter.ISO_DATE),
                    record.getDiagnosis(),
                    record.getStatus()
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void showAddDialog() {
        MedicalRecordDialog dialog = new MedicalRecordDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                "添加病历", null);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void showEditDialog() {
        int selectedRow = medicalRecordTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的病历", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer recordId = (Integer) tableModel.getValueAt(selectedRow, 0);
        MedicalRecord record = medicalRecordService.findById(recordId);
        
        MedicalRecordDialog dialog = new MedicalRecordDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                "编辑病历", record);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void deleteMedicalRecord() {
        int selectedRow = medicalRecordTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的病历", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer recordId = (Integer) tableModel.getValueAt(selectedRow, 0);
        String recordNo = (String) tableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "确定要删除病历 '" + recordNo + "' 吗？", 
                "确认删除", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (medicalRecordService.delete(recordId)) {
                JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}