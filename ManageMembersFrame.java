/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmanagementsystem;


import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class ManageMembersFrame extends JFrame {

    public ManageMembersFrame() {

        setTitle("Members");
        setSize(400, 350);
        setLayout(null);

        JTextArea area = new JTextArea();
        area.setBounds(20, 20, 340, 250);
        add(area);

        JButton load = new JButton("Load Data");
        load.setBounds(120, 280, 120, 30);
        add(load);

        load.addActionListener(e -> {
            try {
                BufferedReader br = new BufferedReader(new FileReader("members.txt"));
                String line;
                area.setText("");

                while ((line = br.readLine()) != null) {

                    if (line.contains("Obese") || line.contains("Overweight")) {
                        area.append("⚠ " + line + "\n");
                    } else {
                        area.append(line + "\n");
                    }
                }

                br.close();

            } catch (Exception ex) {
                area.setText("No Data Found");
            }
        });

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}