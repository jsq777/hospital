package com.hospital.ui;

import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;

import javax.swing.*;
import java.awt.*;
/**
 * 主窗口
 */
public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Doctor currentDoctor;

    private PatientPanel patientPanel;
    private DoctorPanel doctorPanel;
    private AppointmentPanel appointmentPanel;
    private MedicalRecordPanel medicalRecordPanel;

    public MainFrame() {
        setupWindowIcon();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        showLoginDialog();
    }
    private void setupWindowIcon() {
        try {
            Image iconImage = null;
            // 从资源目录加载图标
            java.net.URL iconUrl = MainFrame.class.getResource("/icons/hospital.ico");
            if (iconUrl != null) {
                iconImage = Toolkit.getDefaultToolkit().getImage(iconUrl);
            } else {
                // 调试用绝对路径（替换为你的图标实际路径）
                iconImage = Toolkit.getDefaultToolkit().getImage("D:/hospital.ico");
                System.out.println("资源目录未找到图标，使用绝对路径加载");
            }

            // 仅设置窗口左上角图标（兼容所有JDK版本）
            if (iconImage != null) {
                this.setIconImage(iconImage);
            } else {
                System.err.println("图标文件未找到，请检查路径！");
            }
        } catch (Exception e) {
            System.err.println("加载窗口图标失败: " + e.getMessage());
        }
    }
    private void initializeComponents() {
        setTitle("医院管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 调大主窗口尺寸
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setResizable(true);

        // 创建主面板
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // 创建各个功能面板
        patientPanel = new PatientPanel();
        doctorPanel = new DoctorPanel();
        appointmentPanel = new AppointmentPanel();
        medicalRecordPanel = new MedicalRecordPanel();

        // 添加到主面板
        mainPanel.add(createWelcomePanel(), "welcome");
        mainPanel.add(patientPanel, "patient");
        mainPanel.add(doctorPanel, "doctor");
        mainPanel.add(appointmentPanel, "appointment");
        mainPanel.add(medicalRecordPanel, "medicalRecord");
    }

    private void setupLayout() {
        // 创建菜单栏
        JMenuBar menuBar = new JMenuBar();
        menuBar.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        // 系统菜单
        JMenu systemMenu = new JMenu("系统");
        JMenuItem loginItem = new JMenuItem("重新登录");
        JMenuItem exitItem = new JMenuItem("退出");
        loginItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        exitItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        systemMenu.add(loginItem);
        systemMenu.addSeparator();
        systemMenu.add(exitItem);

        // 功能菜单
        JMenu functionMenu = new JMenu("功能");
        JMenuItem patientItem = new JMenuItem("患者管理");
        JMenuItem doctorItem = new JMenuItem("医生管理");
        JMenuItem appointmentItem = new JMenuItem("预约管理");
        JMenuItem medicalRecordItem = new JMenuItem("病历管理");
        patientItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        doctorItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        appointmentItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        medicalRecordItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        functionMenu.add(patientItem);
        functionMenu.add(doctorItem);
        functionMenu.add(appointmentItem);
        functionMenu.add(medicalRecordItem);

        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        helpMenu.add(aboutItem);

        menuBar.add(systemMenu);
        menuBar.add(functionMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        // 添加主面板
        add(mainPanel);
    }

    private void setupEventHandlers() {
        // 获取菜单项
        JMenuItem loginItem = getMenuItem("系统", "重新登录");
        JMenuItem exitItem = getMenuItem("系统", "退出");
        JMenuItem patientItem = getMenuItem("功能", "患者管理");
        JMenuItem doctorItem = getMenuItem("功能", "医生管理");
        JMenuItem appointmentItem = getMenuItem("功能", "预约管理");
        JMenuItem medicalRecordItem = getMenuItem("功能", "病历管理");
        JMenuItem aboutItem = getMenuItem("帮助", "关于");

        // 事件处理
        loginItem.addActionListener(e -> showLoginDialog());
        exitItem.addActionListener(e -> System.exit(0));

        patientItem.addActionListener(e -> showPanel("patient"));
        doctorItem.addActionListener(e -> showPanel("doctor"));
        appointmentItem.addActionListener(e -> showPanel("appointment"));
        medicalRecordItem.addActionListener(e -> showPanel("medicalRecord"));

        aboutItem.addActionListener(e -> showAboutDialog());
    }

    private JMenuItem getMenuItem(String menuName, String itemName) {
        JMenuBar menuBar = getJMenuBar();
        for (int i = 0; i < menuBar.getMenuCount(); i++) {
            JMenu menu = menuBar.getMenu(i);
            if (menu.getText().equals(menuName)) {
                for (int j = 0; j < menu.getItemCount(); j++) {
                    JMenuItem item = menu.getItem(j);
                    if (item != null && item.getText().equals(itemName)) {
                        return item;
                    }
                }
            }
        }
        return null;
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        JLabel titleLabel = new JLabel("欢迎使用医院管理系统", JLabel.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 48));
        titleLabel.setForeground(new Color(25, 118, 210));

        JLabel subtitleLabel = new JLabel("Hospital Management System", JLabel.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        subtitleLabel.setForeground(new Color(66, 133, 244));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 15, 15));
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        // 功能按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 40));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(80, 0, 0, 0));

        // 移除emoji，仅传文字
        JButton patientBtn = createWelcomeButton("患者管理");
        JButton doctorBtn = createWelcomeButton("医生管理");
        JButton appointmentBtn = createWelcomeButton("预约管理");
        JButton medicalRecordBtn = createWelcomeButton("病历管理");

        buttonPanel.add(patientBtn);
        buttonPanel.add(doctorBtn);
        buttonPanel.add(appointmentBtn);
        buttonPanel.add(medicalRecordBtn);

        // 添加事件监听
        patientBtn.addActionListener(e -> showPanel("patient"));
        doctorBtn.addActionListener(e -> showPanel("doctor"));
        appointmentBtn.addActionListener(e -> showPanel("appointment"));
        medicalRecordBtn.addActionListener(e -> showPanel("medicalRecord"));

        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        return panel;
    }

    // 核心修改：移除emoji参数，仅保留文字
    private JButton createWelcomeButton(String text) {
        JButton button = new JButton(text); // 仅显示中文，无emoji
        // 放大文字（26号加粗，更醒目）
        button.setFont(new Font("微软雅黑", Font.BOLD, 26));
        // 按钮尺寸（宽280，高120）
        button.setPreferredSize(new Dimension(280, 120));
        // 浅蓝色底色（固定样式）
        button.setBackground(new Color(173, 216, 230));
        // 白色文字
        button.setForeground(Color.WHITE);
        // 去掉焦点边框，添加圆角边框
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 235), 3, true));

        // 可选：悬停时背景色轻微加深
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(135, 206, 235));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(173, 216, 230));
            }
        });

        return button;
    }

    private void showLoginDialog() {
        LoginDialog loginDialog = new LoginDialog(this);
        loginDialog.setSize(500, 400);
        loginDialog.setLocationRelativeTo(this);
        loginDialog.setVisible(true);

        if (loginDialog.isLoginSuccess()) {
            currentDoctor = loginDialog.getCurrentDoctor();
            updateUIAfterLogin();
        } else {
            System.exit(0);
        }
    }

    private void updateUIAfterLogin() {
        if (currentDoctor != null) {
            setTitle("医院管理系统 - " + currentDoctor.getName() + " (" + currentDoctor.getTitle() + ")");
        }
    }

    private void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);

        // 刷新对应面板的数据
        switch (panelName) {
            case "patient":
                patientPanel.refreshData();
                break;
            case "doctor":
                doctorPanel.refreshData();
                break;
            case "appointment":
                appointmentPanel.refreshData();
                break;
            case "medicalRecord":
                medicalRecordPanel.refreshData();
                break;
        }
    }

    private void showAboutDialog() {
        String message = "医院管理系统 v1.0\n\n" +
                "基于Java Swing和MySQL开发\n\n" +
                "功能包括：\n" +
                "• 患者管理\n" +
                "• 医生管理\n" +
                "• 预约管理\n" +
                "• 病历管理\n\n" +
                "© 2025 Hospital Management System";

        JOptionPane.showMessageDialog(this, message, "关于",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // 设置系统外观
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 创建并显示主窗口
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}