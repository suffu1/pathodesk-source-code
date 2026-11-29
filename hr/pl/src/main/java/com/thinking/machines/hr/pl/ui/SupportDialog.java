package com.thinking.machines.hr.pl.ui; 
import javax.swing.*;
import java.awt.*;

public class SupportDialog extends JDialog {
    private JTextField emailField;
    private JTextField subjectField;
    private JTextArea messageArea;
    private JButton sendButton;

    public SupportDialog(Frame owner) {
        super(owner, "Contact PathoDesk Support", true);
        setLayout(new BorderLayout(10, 10));
        setSize(450, 420);
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Email Field
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Your Email:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);

        // 2. Subject Field
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Subject:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        subjectField = new JTextField(20);
        formPanel.add(subjectField, gbc);

        // 3. Message Area
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Issue / Query:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        messageArea = new JTextArea(6, 20);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(messageArea), gbc);

        add(formPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sendButton = new JButton("Send Message");
        JButton cancelButton = new JButton("Cancel");

        buttonPanel.add(cancelButton);
        buttonPanel.add(sendButton);
        add(buttonPanel, BorderLayout.SOUTH);

        cancelButton.addActionListener(e -> dispose());
        sendButton.addActionListener(e -> handleSubmit());
    }

    private void handleSubmit() {
        String email = emailField.getText().trim();
        String subject = subjectField.getText().trim();
        String message = messageArea.getText().trim();

        if (email.isEmpty() || !email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a subject.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please describe your issue.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        sendButton.setEnabled(false);
        sendButton.setText("Sending...");

        // Background thread me email bhej rahe hain taaki UI freeze na ho
        new Thread(() -> {
            try {


                            java.io.File tempFile = java.io.File.createTempFile("redirect_", ".html");
                            tempFile.deleteOnExit();
                            long timestamp = System.currentTimeMillis();
                            String targetUrl = "http://localhost:8080/pathodeskPage/contactSupport"; //?v=" + timestamp;

                            String htmlContent = "<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>"
                                    + "<form id='contactSupportForm' action='" + targetUrl + "' method='POST'>"
                                    + "<input type='hidden' name='email' value='" + email + "'/>"
                                    + "<input type='hidden' name='subject' value='" +subject+ "'/>"
                                    + "<input type='hidden' name='message' value='" +message+ "'/>"
                                    + "</form>"
                                    + "<script>document.getElementById('contactSupportForm').submit();</script>"
                                    + "</body></html>";

                            java.nio.file.Files.write(tempFile.toPath(), htmlContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                            java.awt.Desktop.getDesktop().browse(tempFile.toURI());


                // EmailUtil.sendSupportEmail(email, subject, message);
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, "Your message has been sent successfully!\nWe will get back to you at " + email, "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, "Failed to send message: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    sendButton.setEnabled(true);
                    sendButton.setText("Send Message");
                });
            }
        }).start();
    }
}