/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package data;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Top10 {
    private static List<PlayerScore> top10List = new ArrayList<>();
    private static final String FILE_PATH = "top10.txt";  // Duong dan toi tep TXT

    public static class PlayerScore {
        public String playerName;
        public int score;

        public PlayerScore(String playerName, int score) {
            this.playerName = playerName;
            this.score = score;
        }

        @Override
        public String toString() {
            return playerName + " - " + score;
        }
    }

    // Luu Top 10 vao tep TXT
    public static void saveTop10() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (PlayerScore score : top10List) {
                writer.write(score.toString());
                writer.newLine();  // Thêm dòng mới sau mỗi mục
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Doc Top 10 tu tep TXT
    public static void loadTop10() {
        top10List.clear();  // Xoa danh sach truoc khi doc du lieu moi
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" - ");
                if (parts.length == 2) {
                    String playerName = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    top10List.add(new PlayerScore(playerName, score));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Them diem vao Top 10
    public static void addScore(String playerName, int score) {
        top10List.add(new PlayerScore(playerName, score));
        top10List.sort((s1, s2) -> Integer.compare(s2.score, s1.score));  // Sap xep theo diem giam dan

        if (top10List.size() > 10) {
            top10List.remove(10);  // Gioi han Top 10
        }

        saveTop10();  // Sau khi them diem, luu lai
    }

    // Lay danh sach Top 10
    public static List<PlayerScore> getTop10() {
        return top10List;
    }
}
    
