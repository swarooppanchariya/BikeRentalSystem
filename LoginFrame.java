package com.bikeapp;

import javax.swing.*;

public class LoginFrame extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Bike Rental Login");
        setSize(350, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title
        JLabel title = new JLabel("Login");
        title.setBounds(140, 10, 100, 30);
        add(title);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 60, 100, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(120, 60, 160, 25);
        add(emailField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 100, 100, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 100, 160, 25);
        add(passwordField);

        // Login Button
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(60, 150, 100, 30);
        add(loginBtn);

        // Register Button
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(180, 150, 100, 30);
        add(registerBtn);

        // Button Actions
        loginBtn.addActionListener(e -> loginUser());
        registerBtn.addActionListener(e -> new RegisterFrame());

        setVisible(true);
    }

    void loginUser() {

        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        // simple validation
        if (email.equals("") || password.equals("")) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            ApiHelper api = new ApiHelper();

            String data =
                    "email=" + email +
                    "&password=" + password;

            String response = api.postData("login.php", data);

            // SUCCESS|id|role
            if (response.startsWith("SUCCESS")) {

                String parts[] = response.split("\\|");
                String userId = parts[1];

                // if role exists
                if (parts.length > 2 && parts[2].equals("admin")) {
                    new AdminFrame();   // admin panel
                } else {
                    new UserFrame(userId); // user panel
                }

                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Email or Password");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Server Error");
            System.out.println(e);
        }
    }
}