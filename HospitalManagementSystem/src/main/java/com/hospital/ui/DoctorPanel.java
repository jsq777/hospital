package com.hospital.ui;

import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 医生管理面板
 */
public class DoctorPanel extends JPanel {
    
    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton, addButton, editButton, deleteButton, refreshButton;
    
    private final DoctorService doctorService;
    
    public DoctorPanel() {
        this.doctorService = new DoctorService();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadData();
    }
    
    private void initializeComponents() {
        // 创建表格
        String[] columnNames = {"ID", "医生编号", "姓名", "性别", "年龄", "职称", "科室", "联系电话", "状态"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        doctorTable = new JTable(tableModel);
        doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        doctorTable.getTableHeader().setReorderingAllowed(false);
        
        // 设置列宽
        doctorTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        doctorTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        doctorTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        doctorTable.getColumnModel().getColumn(3).setPreferredWidth(50);
        doctorTable.getColumnModel().getColumn(4).setPreferredWidth(50);
        doctorTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        doctorTable.getColumnModel().getColumn(6).setPreferredWidth(100);
        doctorTable.getColumnModel().getColumn(7).setPreferredWidth(100);
        doctorTable.getColumnModel().getColumn(8).setPreferredWidth(80);
        
        // 创建搜索组件
        searchField = new JTextField(20);
        searchButton = new JButton("搜索");
        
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
        JScrollPane scrollPane = new JScrollPane(doctorTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("医生列表"));
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // 搜索按钮事件
        searchButton.addActionListener(e -> searchDoctors());
        
        // 回车键搜索
        searchField.addActionListener(e -> searchDoctors());
        
        // 添加按钮事件
        addButton.addActionListener(e -> showAddDialog());
        
        // 编辑按钮事件
        editButton.addActionListener(e -> showEditDialog());
        
        // 删除按钮事件
        deleteButton.addActionListener(e -> deleteDoctor());
        
        // 刷新按钮事件
        refreshButton.addActionListener(e -> loadData());
        
        // 表格双击编辑
        doctorTable.addMouseListener(new java.awt.event.MouseAdapter() {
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
        List<Doctor> doctors = doctorService.findAll();
        
        for (Doctor doctor : doctors) {
            Object[] row = {
                doctor.getId(),
                doctor.getDoctorNo(),
                doctor.getName(),
                doctor.getGender(),
                doctor.getAge(),
                doctor.getTitle(),
                doctor.getDepartment() != null ? doctor.getDepartment().getName() : "",
                doctor.getPhone(),
                doctor.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchDoctors() {
        String keyword = searchField.getText().trim();
        tableModel.setRowCount(0);
        
        List<Doctor> doctors;
        if (keyword.isEmpty()) {
            doctors = doctorService.findAll();
        } else {
            doctors = doctorService.findByName(keyword);
        }
        
        for (Doctor doctor : doctors) {
            Object[] row = {
                doctor.getId(),
                doctor.getDoctorNo(),
                doctor.getName(),
                doctor.getGender(),
                doctor.getAge(),
                doctor.getTitle(),
                doctor.getDepartment() != null ? doctor.getDepartment().getName() : "",
                doctor.getPhone(),
                doctor.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void showAddDialog() {
        DoctorDialog dialog = new DoctorDialog((JFrame) SwingUtilities.getWindowAncestor(this), "添加医生", null);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void showEditDialog() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要编辑的医生", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer doctorId = (Integer) tableModel.getValueAt(selectedRow, 0);
        Doctor doctor = doctorService.findById(doctorId);
        
        DoctorDialog dialog = new DoctorDialog((JFrame) SwingUtilities.getWindowAncestor(this), "编辑医生", doctor);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadData();
        }
    }
    
    private void deleteDoctor() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请选择要删除的医生", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Integer doctorId = (Integer) tableModel.getValueAt(selectedRow, 0);
        String doctorName = (String) tableModel.getValueAt(selectedRow, 2);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "确定要删除医生 '" + doctorName + "' 吗？", 
                "确认删除", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (doctorService.delete(doctorId)) {
                JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}