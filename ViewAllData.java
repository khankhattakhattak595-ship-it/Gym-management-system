/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class ViewAllData extends JFrame {

    JTextArea area;

    ViewAllData() {

        setTitle("View All Stored Data");
        setSize(600, 500);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setEditable(false);

        add(new JScrollPane(area), BorderLayout.CENTER);

        loadData();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void loadData() {

        try {

            area.append("===== TRAINERS =====\n");
            readFile("trainers.txt");

            area.append("\n===== MEMBERS =====\n");
            readFile("members.txt");

            area.append("\n===== FEES =====\n");
            readFile("fees.txt");

        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading data");
        }
    }

    void readFile(String fileName) {

        try {

            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {
                area.append(line + "\n");
            }

            br.close();

        }
        catch(IOException e) {
            area.append("No data found in " + fileName + "\n");
        }
    }

    public static void main(String[] args) {
        new ViewAllData();
    }
}