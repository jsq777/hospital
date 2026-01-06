package com.hospital;

import com.hospital.ui.MainFrame;

import javax.swing.*;
import java.awt.*;

/**
 * 医院管理系统主类（兼容JDK 8）
 */
public class Main {

    public static void main(String[] args) {
        // 设置系统外观（JDK 8兼容）
        try {
            // 使用系统默认外观，避免跨平台样式差异
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("设置系统外观失败: " + e.getMessage());
        }

        // 加载全局应用图标（JDK 8兼容方式）
        final Image appIcon = loadAppIcon();

        // 在事件调度线程中创建和显示GUI（Swing规范要求）
        SwingUtilities.invokeLater(() -> {
            try {
                // 创建主窗口
                MainFrame frame = new MainFrame();
                // 设置主窗口图标（JDK 8支持窗口图标）
                if (appIcon != null) {
                    frame.setIconImage(appIcon);
                }
                frame.setVisible(true);
            } catch (Exception e) {
                System.err.println("启动应用程序失败: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    /**
     * 加载应用图标（兼容JDK 8，处理资源路径问题）
     * @return 图标Image对象，加载失败返回null
     */
    private static Image loadAppIcon() {
        try {
            // 优先从资源目录加载（推荐方式，适合打包后运行）
            // 图标存放路径：src/main/resources/icons/hospital.ico
            java.net.URL iconUrl = Main.class.getClassLoader().getResource("icons/hospital.ico");

            if (iconUrl != null) {
                return Toolkit.getDefaultToolkit().getImage(iconUrl);
            } else {
                // 资源目录未找到时，尝试绝对路径（仅用于本地调试，发布前删除）
                System.out.println("资源目录未找到图标，尝试绝对路径加载...");
                String absolutePath = "D:/hospital.ico"; // 替换为你的本地图标路径
                return Toolkit.getDefaultToolkit().getImage(absolutePath);
            }
        } catch (Exception e) {
            System.err.println("图标加载失败: " + e.getMessage());
            return null; // 加载失败时返回null，不影响程序启动
        }
    }
}