package com.thinking.machines.hr.pl.ui;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.thinking.machines.hr.bl.services.*;
// Yahan hum BackupService (BL) ko call kar rahe hain


import com.thinking.machines.hr.dl.dao.*; // Tera manager

public class DriveSetupScreen extends JFrame {

    public DriveSetupScreen() {
        setTitle("PathoDesk - Cloud Backup Setup");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblInfo = new JLabel("Securely backup your lab data to Google Drive.");
        lblInfo.setBounds(40, 30, 300, 25);
        add(lblInfo);

        JButton btnConnectDrive = new JButton("Connect with Google");
        btnConnectDrive.setBounds(90, 80, 200, 40);
        btnConnectDrive.setFocusPainted(false);
        add(btnConnectDrive);

        // Jab user button dabayega
        btnConnectDrive.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Button dabte hi hum sirf connection call kar rahe hain
                    // Agar pehli baar hai, toh yeh browser khol dega permission ke liye
                    System.out.println("Initiating Google Drive Auth...");
// Yahan hum BackupService (BL) ko call kar rahe hain
BackupService.authenticateDrive();
                    
                    JOptionPane.showMessageDialog(DriveSetupScreen.this, 
                        "Google Drive Connected Successfully!\nYour data is now safe.", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                        
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(DriveSetupScreen.this, 
                        "Connection Failed: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    
}