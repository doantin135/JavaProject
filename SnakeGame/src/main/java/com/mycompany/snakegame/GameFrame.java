package com.mycompany.snakegame;

import javax.swing.*;

public class GameFrame extends JFrame {

    // Biến static để truyền tốc độ sang GamePanel
    static int selectedDelay = 175; // mặc định tốc độ trung bình

    GameFrame(){
        // Hộp thoại chọn mức độ chơi
        String[] options = {"Dễ", "Trung bình", "Khó"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Chọn mức độ chơi:",
                "Chế độ chơi",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[1]
        );

        switch (choice) {
            case 0 -> selectedDelay = 250; // dễ
            case 1 -> selectedDelay = 175; // trung bình
            case 2 -> selectedDelay = 100; // khó
            default -> selectedDelay = 175;
        }

        // Khởi tạo GamePanel
        this.add(new GamePanel());
        this.setTitle("Snake");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null);
    }
}
