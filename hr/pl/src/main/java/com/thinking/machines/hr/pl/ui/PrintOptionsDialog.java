package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.pl.util.*;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.pl.notifications.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.enums.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import javax.swing.table.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class PrintOptionsDialog extends JDialog {

    // --- Colors ---
    private Color darkBlue = new Color(30, 30, 70);
    private Color skyBlue = new Color(230, 240, 250); 

    // --- Panels ---
    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel centerContentPanel; 
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel bottomPanel;

    private JPanel formatPanel;
    private JPanel checkPanel;
    private JPanel buttonPanel;
   private Color defaultBtnBg;
    // --- Header ---
    private JLabel titleLabel;
    private JButton closeButton;

    // --- Left Panel (Tests & Formats) ---
    private JTable testGroupTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    private JLabel formatLabel;
    private JComboBox<String> headerComboBox;
    private JButton addHeaderButton;
    private JButton editHeaderButton;

    // --- Right Panel (QR Code) ---
    private JPanel qrPlaceholderPanel; 
    private JLabel qrCodeLabel; 

    // --- Bottom Panel (Buttons) ---
    private JCheckBox printDirectlyCheckBox;
    private JButton printReportButton;
    private JButton printReceiptButton;
    private JButton emailButton;
    private JButton waPatientButton;
    private JButton waDoctorButton;
    private PatientEntry patientEntry;
    private JLabel qrCodeImageLabel;
   private int labNo;
   private PatientEntryManager patientEntryManager;
    private PrintOptionsModel printOptionsModel;

    public PrintOptionsDialog(Frame owner,int labNo) throws BLException{
        super(owner, "Print Options", true);
        this.labNo=labNo;
        patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
 patientEntry=patientEntryManager.DSGetByLabNo(labNo);
        printOptionsModel = new PrintOptionsModel(this.labNo);
        initComponent();
        setAppearance();
        addListeners();
    }
    public void fetchData() throws BLException
    {
        printOptionsModel.fetchData();
    }

    
public void printPatientReceipt()
{
    System.out.println("print patient Receipt got called");
    try
    {
        ReceiptPrinterUtility.generateAndPrintReceipt(patientEntry,printOptionsModel.getPatientTestDetailsList());
    }catch(BLException blException)
    {       
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PrintOptionsDialog.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PrintOptionsDialog.this,blException.getGenericException());
    blException.printStackTrace();
    }
    }
}
    private void initComponent() {
        mainPanel = new JPanel(new BorderLayout());
        
        
        // Header
        headerPanel = new JPanel(new BorderLayout());
        titleLabel = new JLabel("  PRINT OPTIONS", SwingConstants.CENTER);
        closeButton = new JButton("X");

        // Center Content (Holds Left and Right)
        centerContentPanel = new JPanel(new BorderLayout(15, 0)); 

        // Left Panel Setup
        leftPanel = new JPanel(new BorderLayout(0, 10)); 

        testGroupTable = new JTable(printOptionsModel);
        testGroupTable.getTableHeader().setResizingAllowed(false);
        testGroupTable.getTableHeader().setReorderingAllowed(false);

        tableScrollPane = new JScrollPane(testGroupTable);

        formatPanel = new JPanel();
        formatLabel = new JLabel("Formats RPT File: Default");
        headerComboBox = new JComboBox<>(new String[]{"HEADER TEST REPORT", "WITHOUT HEADER"});
        
        // Aapke icons set kiye gaye hain
        addHeaderButton = new JButton(new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/PLUS.png")).getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH)));
        editHeaderButton = new JButton(new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/edit.png")).getImage().getScaledInstance(18, 18, Image.SCALE_SMOOTH)));

        // Right Panel Setup (QR Code)
        rightPanel = new JPanel(new BorderLayout(0, 10));
        qrPlaceholderPanel = new JPanel();
        qrPlaceholderPanel.setLayout(new BorderLayout());
        ImageIcon qrCodeImage =new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/emptyBarCode.png")).getImage().getScaledInstance(120,120,Image.SCALE_SMOOTH));
        
        qrCodeImageLabel=new JLabel(qrCodeImage);
        qrPlaceholderPanel.add(qrCodeImageLabel,BorderLayout.CENTER);
        qrCodeLabel = new JLabel("<html><u>Generate QR Code</u></html>", SwingConstants.CENTER); 

        // Bottom Section Setup
        bottomPanel = new JPanel(new BorderLayout());
        
        checkPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        printDirectlyCheckBox = new JCheckBox("Print Directly");
        
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        printReportButton = new JButton("Print Report");
        printReceiptButton = new JButton("Print Receipt");
        emailButton = new JButton("Email");
        waPatientButton = new JButton("Whatsapp to Patient");
        waDoctorButton = new JButton("Whatsapp to Doctor");
    }

public void setQrCode(java.awt.Image qrCodeImage)
{
 SwingUtilities.invokeLater(()->{this.qrCodeImageLabel.setIcon(new ImageIcon(qrCodeImage));});
}
    private void setAppearance() {
        setUndecorated(true);
        getRootPane().setBorder(new LineBorder(darkBlue, 3));
        
        mainPanel.setBackground(skyBlue);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // --- Header ---
        headerPanel.setBackground(darkBlue);
        headerPanel.setPreferredSize(new Dimension(800, 35));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Verdana", Font.BOLD, 14));
        
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(closeButton, BorderLayout.EAST);

        // --- Center Content Setup ---
        centerContentPanel.setBackground(skyBlue); 
        centerContentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); 

        // 1. LEFT PANEL (Table + Formats)
        leftPanel.setBackground(skyBlue); 
        leftPanel.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.GRAY), "Select Tests", TitledBorder.LEFT, TitledBorder.TOP, new Font("Verdana", Font.BOLD, 12), darkBlue));
        
        testGroupTable.setRowHeight(25);
        testGroupTable.getColumnModel().getColumn(0).setMaxWidth(50);
        testGroupTable.getTableHeader().setFont(new Font("Sans-serif", Font.BOLD, 12));
        testGroupTable.getTableHeader().setBackground(darkBlue);
        testGroupTable.getTableHeader().setForeground(Color.WHITE);
        
        // --- 🚀 YAHAN MAIN CHANGES HAIN (FORMAT PANEL AUTO-STRETCH) ---
        formatPanel.setLayout(new BorderLayout()); // Pehle BoxLayout tha, ab stretch ke liye BorderLayout kiya
        formatPanel.setBackground(skyBlue); 
        formatPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        
        // Label Top Par
        JPanel fTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 5));
        fTop.setBackground(skyBlue); 
        formatLabel.setFont(new Font("Verdana", Font.BOLD, 11));
        fTop.add(formatLabel);
        
        // ComboBox + Buttons Bottom Par
        JPanel fBot = new JPanel(new BorderLayout(5, 0)); // 5px gap between combo and buttons
        fBot.setBackground(skyBlue); 

        // Combo Box Height and Font
        headerComboBox.setFont(new Font("Verdana", Font.PLAIN, 14)); 
        headerComboBox.setPreferredSize(new Dimension(0, 30)); // Stretch width, fixed height
        headerComboBox.setBackground(Color.WHITE);

        // Buttons Group
        JPanel buttonGroup = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        buttonGroup.setBackground(skyBlue);
        
        addHeaderButton.setPreferredSize(new Dimension(30, 30)); 
        addHeaderButton.setBackground(Color.WHITE);
        addHeaderButton.setFocusPainted(false);
        
        editHeaderButton.setPreferredSize(new Dimension(30, 30)); 
        editHeaderButton.setBackground(Color.WHITE);
        editHeaderButton.setFocusPainted(false);

        buttonGroup.add(addHeaderButton);
        buttonGroup.add(editHeaderButton);

        // Add to fBot
        fBot.add(headerComboBox, BorderLayout.CENTER); // Combo box stretches
        fBot.add(buttonGroup, BorderLayout.EAST);      // Buttons stick to right

        formatPanel.add(fTop, BorderLayout.NORTH);
        formatPanel.add(fBot, BorderLayout.CENTER);

        // Left panel main components
        leftPanel.add(tableScrollPane, BorderLayout.CENTER);
        leftPanel.add(formatPanel, BorderLayout.SOUTH);

        // 2. RIGHT PANEL (QR Box)
        rightPanel.setBackground(skyBlue); 
        rightPanel.setPreferredSize(new Dimension(250, 0)); 
        
        qrPlaceholderPanel.setBackground(Color.WHITE); 
        
        qrPlaceholderPanel.setBorder(new LineBorder(Color.LIGHT_GRAY, 2));
        
        qrCodeLabel.setForeground(darkBlue);
        qrCodeLabel.setFont(new Font("Verdana", Font.BOLD, 14));
        qrCodeLabel.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        
        rightPanel.add(qrPlaceholderPanel, BorderLayout.CENTER);
        rightPanel.add(qrCodeLabel, BorderLayout.SOUTH);

        centerContentPanel.add(leftPanel, BorderLayout.CENTER);
        centerContentPanel.add(rightPanel, BorderLayout.EAST);

        // --- Bottom Appearance ---
        bottomPanel.setBackground(skyBlue); 
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15)); 
        
        checkPanel.setBackground(skyBlue); 
        printDirectlyCheckBox.setBackground(skyBlue); 
        printDirectlyCheckBox.setFont(new Font("Verdana", Font.BOLD, 12));
        printDirectlyCheckBox.setForeground(darkBlue);
        checkPanel.add(printDirectlyCheckBox);

        buttonPanel.setBackground(skyBlue); 
        JButton[] buttons = {printReportButton, printReceiptButton, emailButton, waPatientButton, waDoctorButton};
        for (JButton btn : buttons) {
            btn.setBackground(Color.WHITE);
        
            btn.setForeground(darkBlue);
            btn.setFont(new Font("Verdana", Font.BOLD, 12));
            btn.setBorder(new LineBorder(darkBlue, 1)); 
            btn.setPreferredSize(new Dimension(150, 30));
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }

        bottomPanel.add(checkPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        // --- Assembly ---
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerContentPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setSize(850, 480);
        setLocationRelativeTo(getOwner()); 
    }

    private void addListeners() {
        closeButton.addActionListener(e -> dispose());
        printReportButton.addActionListener(e -> {
    // 1. UI updates EDT par turant apply honge
    defaultBtnBg= printReportButton.getBackground();
    printReportButton.setText("Processing...");
    printReportButton.setEnabled(false);
    printReportButton.setBackground(Color.BLACK);
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    

    if (printDirectlyCheckBox.isSelected()) {
        System.out.println("Printing Directly without Preview...");
        // Fast operation: UI reset karein
        printReportButton.setEnabled(true);
        printReportButton.setText("Print Report");
        printReportButton.setBackground(defaultBtnBg);
        setCursor(Cursor.getDefaultCursor());
        return;
    }

    // ComboBox selection values UI thread par pehle hi read kar lein
    boolean isWithoutHeader = headerComboBox.getSelectedItem().toString().equalsIgnoreCase("WITHOUT HEADER");

    // 2. Heavy Processing Background Thread (SwingWorker) me shift karein
    SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
        @Override
        protected Void doInBackground() throws Exception {
            // Ye code Background Thread me chalega (EDT block nahi hoga)
            if (isWithoutHeader) {
                ReportPrinterUtility.generateAndPrintReport(
                    PrintOptionsDialog.this.labNo,
                    PrintOptionsDialog.this.printOptionsModel.getTestNameList(),
                    false, false, false, null
                );
            } else {
                ReportPrinterUtility.generateAndPrintReport(
                    PrintOptionsDialog.this.labNo,
                    PrintOptionsDialog.this.printOptionsModel.getTestNameList(),
                    false, true, false, null
                );
            }
            return null;
        }

        @Override
        protected void done() {
            // Ye method task khatam hone ke baad EDT par chalega
            try {
                get(); // Background exceptions handle karne ke liye
            } catch (Exception ex) {
                ex.printStackTrace();
                Throwable cause = ex.getCause();
                if (cause instanceof BLException) {
                    JOptionPane.showMessageDialog(PrintOptionsDialog.this, ((BLException) cause).getGenericException());
                } else {
                    JOptionPane.showMessageDialog(PrintOptionsDialog.this, "Error generating report: " + ex.getMessage());
                }
            } finally {
                // UI ko safe mode me reset karein
                printReportButton.setEnabled(true);
                printReportButton.setText("Print Report");
                printReportButton.setBackground(defaultBtnBg);
                setCursor(Cursor.getDefaultCursor());
            }
        }
    };

    // Worker execute karein
    worker.execute();
});
        waPatientButton.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent ev)
           {
            try
            {
                // System.out.println("yes action perform hua alhamdulillah");
            ReportPrinterUtility.sendReportViaWhatsapp(labNo,patientEntry.getPatientName(),patientEntry.getMobile());
            }catch(BLException blException)
            {
                    JOptionPane.showMessageDialog(PrintOptionsDialog.this,blException.getGenericException());    
            }
           }
        });

        qrCodeLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
        //    qrPlaceholderPanel; 
        new Thread(()->{
            try
            {
                           ReportPrinterUtility.generateAndPrintReport(PrintOptionsDialog.this.labNo,PrintOptionsDialog.this.printOptionsModel.getTestNameList(),false,true,true,PrintOptionsDialog.this);
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(PrintOptionsDialog.this,blException.getMessage());
            }
        }).start();

            }
        });

        printReceiptButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        printPatientReceipt();
    }
});



    }
}
