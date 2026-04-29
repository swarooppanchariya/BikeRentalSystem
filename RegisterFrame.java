package com.bikeapp;

import javax.swing.*;

public class RegisterFrame extends JFrame {

    JTextField nameField, emailField;
    JPasswordField passwordField;

    public RegisterFrame() {

        setTitle("Register");
        setSize(350, 300);
        setLayout(null);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(40, 40, 100, 25);
        add(l1);

        nameField = new JTextField();
        nameField.setBounds(120, 40, 150, 25);
        add(nameField);

        JLabel l2 = new JLabel("Email:");
        l2.setBounds(40, 80, 100, 25);
        add(l2);

        emailField = new JTextField();
        emailField.setBounds(120, 80, 150, 25);
        add(emailField);

        JLabel l3 = new JLabel("Password:");
        l3.setBounds(40, 120, 100, 25);
        add(l3);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 120, 150, 25);
        add(passwordField);

        JButton btn = new JButton("Register");
        btn.setBounds(110, 180, 100, 30);
        add(btn);

        btn.addActionListener(e -> registerUser());

        setVisible(true);
    }

    void registerUser() {

        try {
            ApiHelper api = new ApiHelper();

            String data =
                    "name=" + nameField.getText() +
                    "&email=" + emailField.getText() +
                    "&password=" + new String(passwordField.getPassword());

            String res = api.postData("register.php", data);

            JOptionPane.showMessageDialog(this, res);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}