package com.bikeapp;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class UserFrame extends JFrame {

    String userId;

    JComboBox<String> bikeBox;
    JLabel imageLabel;
    JTextArea detailsArea;
    JTextArea messageArea;

    public UserFrame(String id) {

        userId = id;

        setTitle("User Dashboard");
        setSize(800, 560);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Available Bikes");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(300, 20, 250, 30);
        add(title);

        JLabel selectLabel = new JLabel("Select Bike:");
        selectLabel.setBounds(40, 80, 100, 25);
        add(selectLabel);

        bikeBox = new JComboBox<>();
        bikeBox.setBounds(130, 80, 250, 25);
        add(bikeBox);

        imageLabel = new JLabel("Bike Image");
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imageLabel.setBounds(450, 80, 250, 180);
        add(imageLabel);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane detailScroll = new JScrollPane(detailsArea);
        detailScroll.setBounds(40, 130, 340, 160);
        add(detailScroll);

        JLabel msgLabel = new JLabel("Write Enquiry:");
        msgLabel.setBounds(40, 320, 150, 25);
        add(msgLabel);

        messageArea = new JTextArea();
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        JScrollPane msgScroll = new JScrollPane(messageArea);
        msgScroll.setBounds(40, 350, 450, 80);
        add(msgScroll);

        JButton sendBtn = new JButton("Send Enquiry");
        sendBtn.setBounds(520, 350, 150, 35);
        add(sendBtn);

        JButton refreshBtn = new JButton("Refresh Bikes");
        refreshBtn.setBounds(520, 400, 150, 35);
        add(refreshBtn);

        JButton myBtn = new JButton("My Enquiries");
        myBtn.setBounds(520, 450, 150, 35);
        add(myBtn);

        bikeBox.addActionListener(e -> showSelectedBike());
        sendBtn.addActionListener(e -> sendEnquiry());
        refreshBtn.addActionListener(e -> loadBikes());
        myBtn.addActionListener(e -> showMyEnquiries());

        loadBikes();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void loadBikes() {
        try {
            bikeBox.removeAllItems();

            ApiHelper api = new ApiHelper();
            String data = api.getData("getbike.php");

            String lines[] = data.split("\n");

            for (String line : lines) {
                if (!line.trim().equals("")) {
                    bikeBox.addItem(line);
                }
            }

            if (bikeBox.getItemCount() > 0) {
                bikeBox.setSelectedIndex(0);
                showSelectedBike();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Bikes not loaded");
        }
    }

    void showSelectedBike() {
        try {
            String selected = (String) bikeBox.getSelectedItem();

            if (selected == null) {
                return;
            }

            String p[] = selected.split("\\|\\|");

            if (p.length < 7) {
                detailsArea.setText(selected);
                return;
            }

            String id = p[0];
            String name = p[1];
            String brand = p[2];
            String price = p[3];
            String availability = p[4];
            String description = p[5];
            String image = p[6];

            detailsArea.setText(
                    "Bike ID: " + id + "\n" +
                    "Bike Name: " + name + "\n" +
                    "Brand: " + brand + "\n" +
                    "Price Per Day: ₹" + price + "\n" +
                    "Availability: " + availability + "\n" +
                    "Description: " + description
            );

            try {
                String imageUrl = "http://localhost/bike_api/images/" + image;
                ImageIcon icon = new ImageIcon(new URL(imageUrl));
                Image img = icon.getImage().getScaledInstance(250, 180, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(img));
                imageLabel.setText("");
            } catch (Exception ex) {
                imageLabel.setIcon(null);
                imageLabel.setText("No Image");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void sendEnquiry() {
        try {
            String selected = (String) bikeBox.getSelectedItem();
            String msg = messageArea.getText();

            if (selected == null || msg.equals("")) {
                JOptionPane.showMessageDialog(this, "Select bike and write message");
                return;
            }

            String p[] = selected.split("\\|\\|");
            String bikeId = p[0];

            ApiHelper api = new ApiHelper();

            String data =
                    "user_id=" + userId +
                    "&bike_id=" + bikeId +
                    "&message=" + msg;

            String res = api.postData("submit_enquiry.php", data);

            JOptionPane.showMessageDialog(this, res);
            messageArea.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enquiry not sent");
        }
    }

    void showMyEnquiries() {
        try {
            ApiHelper api = new ApiHelper();

            String data = api.getData("get_my_enquiries.php?user_id=" + userId);

            if (data.trim().equals("")) {
                JOptionPane.showMessageDialog(this, "No enquiries found");
                return;
            }

            String lines[] = data.split("\n");
            String output = "";

            for (String line : lines) {
                if (line.trim().equals("")) {
                    continue;
                }

                String p[] = line.split("\\|\\|");

                if (p.length >= 4) {
                    output += "Enquiry ID: " + p[0] + "\n";
                    output += "Bike: " + p[1] + "\n";
                    output += "Message: " + p[2] + "\n";
                    output += "Status: " + p[3] + "\n";
                    output += "-----------------------\n";
                }
            }

            JOptionPane.showMessageDialog(this, output);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading enquiries");
        }
    }
}