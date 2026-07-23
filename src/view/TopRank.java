/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import data.Top10; // Import lop Top10 de su dung
import javax.swing.*;
import java.util.List;

/**
 * Lop xu ly bang xep hang Top 10
 */
public class TopRank {

    // Phuong thuc nay se duoc goi khi nguoi choi nhan vao "Top Rank"
    public static void showTopRank() {
        // Lay danh sach Top 10 tu lop Top10
        List<Top10.PlayerScore> top10 = Top10.getTop10();

        // Tao cua so moi de hien thi danh sach Top 10
        JFrame top10Frame = new JFrame("Top 10");

        // Chuyen danh sach Top 10 thanh mang String de hien thi trong JList
        String[] top10Array = new String[top10.size()];
        for (int i = 0; i < top10.size(); i++) {
            top10Array[i] = top10.get(i).toString();
        }

        // Hien thi danh sach Top 10 trong JList
        JList<String> top10List = new JList<>(top10Array);
        top10Frame.add(new JScrollPane(top10List));

        top10Frame.setSize(300, 200);
        top10Frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        top10Frame.setVisible(true);  // Dam bao cua so duoc hien thi
    }
}

