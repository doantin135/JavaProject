package com.mycompany.snakegame;

import java.io.*;
import java.util.*;

public class ScoreManager {
    private static final String FILE_NAME = "highscore.txt";

    public static void saveScore(String name, int score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(name + ":" + score);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> getTopScores() {
        List<String> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                scores.add(line);
            }
        } catch (IOException e) {
            // file chưa tồn tại
        }

        // Sắp xếp điểm cao → thấp
        scores.sort((a, b) -> Integer.compare(
                Integer.parseInt(b.split(":")[1]),
                Integer.parseInt(a.split(":")[1])
        ));

        // Trả về top 5
        return scores.subList(0, Math.min(5, scores.size()));
    }
}
