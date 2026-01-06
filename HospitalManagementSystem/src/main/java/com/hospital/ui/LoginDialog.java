package com.hospital.ui;

import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * 登录对话框
 */
public class LoginDialog extends JDialog {
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;
    
    private boolean loginSuccess = false;
    private Doctor currentDoctor;
    
    private final DoctorService doctorService;
    
    public LoginDialog(JFrame parent) {
        super(parent, "登录", true);
        this.doctorService = new DoctorService();
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }
    
    private void initializeComponents() {
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("登录");
        cancelButton = new JButton("取消");
        
        // 设置默认按钮
        getRootPane().setDefaultButton(loginButton);
    }
    
    private void setupLayout() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // 标题
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JLabel titleLabel = new JLabel("医院管理系统登录");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        titleLabel.setForeground(new Color(25, 118, 210));
        mainPanel.add(titleLabel, gbc);
        
        // 用户名标签和输入框
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(new JLabel("用户名:"), gbc);
        
        gbc.gridx = 1;
        mainPanel.add(usernameField, gbc);
        
        // 密码标签和输入框
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(new JLabel("密码:"), gbc);
        
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);
        
        // 按钮面板
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel, gbc);
        
        // 默认账号提示
        gbc.gridy = 4;
        gbc.insets = new Insets(15, 5, 5, 5);
        JLabel hintLabel = new JLabel("默认账号: zhangdoctor 密码: 123456");
        hintLabel.setForeground(Color.GRAY);
        hintLabel.setFont(new Font("宋体", Font.PLAIN, 12));
        mainPanel.add(hintLabel, gbc);
        
        add(mainPanel);
    }
    
    private void setupEventHandlers() {
        // 登录按钮事件
        loginButton.addActionListener(e -> performLogin());
        
        // 取消按钮事件
        cancelButton.addActionListener(e -> {
            loginSuccess = false;
            dispose();
        });
        
        // 回车键登录
        KeyAdapter keyAdapter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        };
        
        usernameField.addKeyListener(keyAdapter);
        passwordField.addKeyListener(keyAdapter);
    }
    
    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        // 输入验证
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入用户名", "提示", JOptionPane.WARNING_MESSAGE);
            usernameField.requestFocus();
            return;
        }
        
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入密码", "提示", JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return;
        }
        
        // 尝试登录
        currentDoctor = doctorService.authenticate(username, password);
        
        if (currentDoctor != null) {
            loginSuccess = true;
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "用户名或密码错误", "登录失败", 
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }
    
    public boolean isLoginSuccess() {
        return loginSuccess;
    }
    
    public Doctor getCurrentDoctor() {
        return currentDoctor;
    }
}