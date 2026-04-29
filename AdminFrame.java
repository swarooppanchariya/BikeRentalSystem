package com.bikeapp;

import javax.swing.*;
import java.io.FileWriter;

public class AdminFrame extends JFrame {

    JTextArea area;
    JTextField idField;

    public AdminFrame() {

        setTitle("Admin Panel");
        setSize(600, 450);
        setLayout(null);

        area = new JTextArea();
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(30, 30, 520, 220);
        add(sp);

        JButton loadBtn = new JButton("Load Enquiries");
        loadBtn.setBounds(30, 270, 150, 30);
        add(loadBtn);

        JLabel idLabel = new JLabel("Enquiry ID:");
        idLabel.setBounds(30, 320, 100, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(120, 320, 80, 25);
        add(idField);

        JButton acceptBtn = new JButton("Accept");
        acceptBtn.setBounds(220, 320, 100, 25);
        add(acceptBtn);

        JButton rejectBtn = new JButton("Reject");
        rejectBtn.setBounds(340, 320, 100, 25);
        add(rejectBtn);

        JButton downloadBtn = new JButton("Download Accepted List");
        downloadBtn.setBounds(180, 370, 220, 30);
        add(downloadBtn);

        loadBtn.addActionListener(e -> loadEnquiries());
        acceptBtn.addActionListener(e -> updateStatus("Accepted"));
        rejectBtn.addActionListener(e -> updateStatus("Rejected"));
        downloadBtn.addActionListener(e -> downloadAccepted());

        setVisible(true);
    }

    void loadEnquiries() {
        ApiHelper api = new ApiHelper();
        String data = api.getData("get_enquiries.php");
        area.setText(data);
    }

    void updateStatus(String status) {
        ApiHelper api = new ApiHelper();

        String id = idField.getText();

        if (id.equals("")) {
            JOptionPane.showMessageDialog(this, "Enter enquiry id");
            return;
        }

        String data = "id=" + id + "&status=" + status;
        String res = api.postData("update_status.php", data);

        JOptionPane.showMessageDialog(this, res);
        loadEnquiries();
    }

    void downloadAccepted() {
        try {
            ApiHelper api = new ApiHelper();
            String data = api.getData("download_accepted.php");

            FileWriter fw = new FileWriter("accepted_enquiries.csv");
            fw.write(data);
            fw.close();

            JOptionPane.showMessageDialog(this, "File downloaded as accepted_enquiries.csv");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Download error");
        }
    }
}