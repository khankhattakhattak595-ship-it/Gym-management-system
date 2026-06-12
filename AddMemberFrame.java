/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmanagementsystem;


import javax.swing.*;
import java.io.FileWriter;

public class AddMemberFrame extends JFrame {

    public AddMemberFrame() {

        setTitle("Add Member");
        setSize(400, 400);
        setLayout(null);

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField weight = new JTextField();
        JTextField height = new JTextField();
        JTextField type = new JTextField();

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(40, 40, 100, 30);
        add(l1);
        name.setBounds(140, 40, 150, 30);
        add(name);

        JLabel l2 = new JLabel("Age:");
        l2.setBounds(40, 80, 100, 30);
        add(l2);
        age.setBounds(140, 80, 150, 30);
        add(age);

        JLabel l3 = new JLabel("Weight:");
        l3.setBounds(40, 120, 100, 30);
        add(l3);
        weight.setBounds(140, 120, 150, 30);
        add(weight);

        JLabel l4 = new JLabel("Height:");
        l4.setBounds(40, 160, 100, 30);
        add(l4);
        height.setBounds(140, 160, 150, 30);
        add(height);

        JLabel l5 = new JLabel("Level:");
        l5.setBounds(40, 200, 100, 30);
        add(l5);
        type.setBounds(140, 200, 150, 30);
        add(type);

        JButton save = new JButton("Save");
        save.setBounds(140, 260, 100, 30);
        add(save);

        save.addActionListener(e -> {

            try {
                double w = Double.parseDouble(weight.getText());
                double h = Double.parseDouble(height.getText());

                double bmi = w / (h * h);

                String category =
                        bmi < 18.5 ? "Underweight" :
                        bmi < 24.9 ? "Normal" :
                        bmi < 29.9 ? "Overweight" : "Obese";

                String workout =
                        type.getText().equalsIgnoreCase("beginner") ? "Walking + Light Gym" :
                        type.getText().equalsIgnoreCase("intermediate") ? "Cardio + Weights" :
                        "Heavy Training + HIIT";

                String data =
                        name.getText() + "," +
                        age.getText() + "," +
                        bmi + "(" + category + ")," +
                        workout + "\n";

                FileWriter fw = new FileWriter("members.txt", true);
                fw.write(data);
                fw.close();

                JOptionPane.showMessageDialog(this,
                        "Saved!\nBMI: " + bmi +
                        "\nCategory: " + category +
                        "\nWorkout: " + workout);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}