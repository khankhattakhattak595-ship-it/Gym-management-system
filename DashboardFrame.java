/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmanagementsystem;


import javax.swing.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Dashboard");
        setSize(400, 300);
        setLayout(null);

        JButton add = new JButton("Add Member");
        add.setBounds(120, 40, 150, 40);
        add(add);

        JButton view = new JButton("Manage Members");
        view.setBounds(120, 100, 150, 40);
        add(view);

        JButton bill = new JButton("Billing");
        bill.setBounds(120, 160, 150, 40);
        add(bill);

        JButton exit = new JButton("Exit");
        exit.setBounds(120, 210, 150, 40);
        add(exit);

        add.addActionListener(e -> new AddMemberFrame());
        view.addActionListener(e -> new ManageMembersFrame());
        bill.addActionListener(e -> new BillingFrame());
        exit.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}