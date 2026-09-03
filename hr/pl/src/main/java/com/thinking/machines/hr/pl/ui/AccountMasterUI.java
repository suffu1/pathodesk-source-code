package com.thinking.machines.hr.pl.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AccountMasterUI extends JDialog {
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;
    private Container container;

    // Constructor mein Frame parentFrame aayega kiyonki ye JDialog (Popup) hai
    public AccountMasterUI(Frame parentFrame) {
        super(parentFrame, "Account Master", true); // true = Modal (Piche click nahi hoga)
        initComponent();
        setAppearence();
        addListeners();
    }

    public void initComponent() {
        headerPanel = new HeaderPanel();
        centerPanel = new CenterPanel();
        container = getContentPane();
    }

    public void setAppearence() {
        setLayout(new BorderLayout());
        
        headerPanel.setPreferredSize(new Dimension(450, 40));
        
        container.add(headerPanel, BorderLayout.NORTH);
        container.add(centerPanel, BorderLayout.CENTER);
        
        setSize(450, 300); // Chota aur compact popup
        setResizable(false); // Resize lock
        setLocationRelativeTo(null); // Screen ke beecho-beech
    }

    public void addListeners() {
    }

    // ==========================================
    // HEADER PANEL (Dark Blue with Close Button)
    // ==========================================
    class HeaderPanel extends JPanel {
        private JPanel rightPanel;
        private JButton closeButton;
        private JLabel titleLabel;

        HeaderPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            closeButton = new JButton("Close");
            rightPanel = new JPanel();
            titleLabel = new JLabel("  CREATE NEW ACCOUNT");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
            closeButton.setBounds(10, 10, 70, 20);
            rightPanel.add(closeButton);
            rightPanel.setPreferredSize(new Dimension(90, 40)); 

            titleLabel.setForeground(Color.WHITE);
            titleLabel.setFont(new Font("Verdana", Font.BOLD, 14));

            add(titleLabel, BorderLayout.WEST);
            add(rightPanel, BorderLayout.EAST);
        }

        public void addListeners() {
            closeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    dispose(); // JDialog ko close karne ka sabse best tareeka
                }
            });
        }
    }

    // ==========================================
    // CENTER PANEL (Entry Form)
    // ==========================================
    class CenterPanel extends JPanel {
        private JLabel accountNameLabel, groupLabel, opBalLabel;
        private JTextField accountNameField, opBalField;
        private JComboBox<String> groupCombo, balTypeCombo;
        private JButton saveButton;

        CenterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            accountNameLabel = new JLabel("Account Name :");
            groupLabel = new JLabel("Under Group :");
            opBalLabel = new JLabel("Opening Balance :");

            accountNameField = new JTextField();
            
            // Accounting ke main groups (Tally wale standard groups)
            String[] groups = {
                "Indirect Expenses", // Kharche (Chai, Safai)
                "Sundry Debtors",    // Jinse paisa lena hai (Patients, Hospitals)
                "Sundry Creditors",  // Jinko paisa dena hai (Doctors, Suppliers)
                "Bank Accounts", 
                "Cash-in-Hand"
            };
            groupCombo = new JComboBox<>(groups);

            opBalField = new JTextField("0.00");
            opBalField.setHorizontalAlignment(SwingConstants.RIGHT);

            // Debit (Dr) = Paisa Lena hai | Credit (Cr) = Paisa Dena hai
            balTypeCombo = new JComboBox<>(new String[]{"Debit", "Credit"});

            saveButton = new JButton("Save Account");
            saveButton.setBackground(new Color(60, 179, 113));
            saveButton.setForeground(Color.WHITE);
            saveButton.setFont(new Font("Verdana", Font.BOLD, 12));
        }

        public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // PathoSync bg
            setLayout(null); // Aapka favorite absolute layout

            int xLbl = 20;
            int xFld = 150;
            int height = 25;

            // Row 1: Name
            accountNameLabel.setBounds(xLbl, 30, 120, height);
            accountNameField.setBounds(xFld, 30, 250, height);

            // Row 2: Group
            groupLabel.setBounds(xLbl, 70, 120, height);
            groupCombo.setBounds(xFld, 70, 250, height);

            // Row 3: Opening Balance & Dr/Cr
            opBalLabel.setBounds(xLbl, 110, 120, height);
            opBalField.setBounds(xFld, 110, 150, height);
            balTypeCombo.setBounds(xFld + 160, 110, 80, height);

            // Row 4: Save Button
            saveButton.setBounds(xFld, 160, 150, 30);

            add(accountNameLabel); add(accountNameField);
            add(groupLabel); add(groupCombo);
            add(opBalLabel); add(opBalField); add(balTypeCombo);
            add(saveButton);
        }

        public void addListeners() {
            // Amount field mein sirf numbers aur dot (.) allow karne ke liye
            opBalField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '.') ev.consume();
                }
            });
        }
    }
}