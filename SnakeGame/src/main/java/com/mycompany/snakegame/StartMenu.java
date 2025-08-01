package com.mycompany.snakegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StartMenu extends JFrame {

    private Image backgroundImage;

    public StartMenu() {
        this.setTitle("Snake Game - Start Menu");
        this.setSize(600, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        // Tải ảnh nền
        backgroundImage = new ImageIcon("background.jpg").getImage();

        // Panel chính có background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        mainPanel.setLayout(new BorderLayout());

        // Tiêu đề
        JLabel titleLabel = new JLabel("🐍 SNAKE GAME", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Ink Free", Font.BOLD, 50));
        titleLabel.setForeground(Color.YELLOW);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel chứa nút
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false); // trong suốt để thấy nền
        buttonPanel.setLayout(new GridLayout(2, 1, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(80, 150, 80, 150));

        // Nút Start
        JButton startButton = createStyledButton("▶ Start Game", new Color(34, 177, 76));
        startButton.addActionListener(e -> {
            this.dispose();
            new GameFrame();
        });

        // Nút Exit
        JButton exitButton = createStyledButton("✖ Exit", new Color(200, 0, 0));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(startButton);
        buttonPanel.add(exitButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        this.add(mainPanel);
        this.setVisible(true);
    }

    // Hàm tạo nút đẹp với bo góc và hiệu ứng hover
    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.setBackground(baseColor);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
        button.setOpaque(true);

        // Bo tròn
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        // Hiệu ứng hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(baseColor.darker());
                button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                button.setBackground(baseColor);
                button.setCursor(Cursor.getDefaultCursor());
            }
        });

        return button;
    }
}
