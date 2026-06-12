/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmanagementsystem;


import javax.swing.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Gym Login");
        setSize(350, 250);
        setLayout(null);

        JLabel l1 = new JLabel("Username:");
        l1.setBounds(40, 40, 100, 30);
        add(l1);

        JTextField user = new JTextField();
        user.setBounds(130, 40, 150, 30);
        add(user);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(40, 90, 100, 30);
        add(l2);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(130, 90, 150, 30);
        add(pass);

        JButton login = new JButton("Login");
        login.setBounds(130, 140, 100, 30);
        add(login);

        login.addActionListener(e -> {
            if (user.getText().equals("admin") &&
                    new String(pass.getPassword()).equals("123")) {

                dispose();
                new DashboardFrame();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}