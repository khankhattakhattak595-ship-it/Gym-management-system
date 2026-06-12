/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmanagementsystem;


import javax.swing.*;

public class BillingFrame extends JFrame {

    public BillingFrame() {

        setTitle("Billing");
        setSize(300, 250);
        setLayout(null);

        JLabel l = new JLabel("Monthly Fee: 2000 PKR");
        l.setBounds(70, 50, 200, 30);
        add(l);

        JButton pay = new JButton("Pay Now");
        pay.setBounds(80, 120, 120, 30);
        add(pay);

        pay.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Payment Successful!\nReceipt Generated"));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}