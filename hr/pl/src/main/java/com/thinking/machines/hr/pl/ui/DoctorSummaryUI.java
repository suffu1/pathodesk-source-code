package com.thinking.machines.hr.pl.ui;

import com.toedter.calendar.*;
import java.awt.*;
import java.util.Date;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class DoctorSummaryUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;

    public DoctorSummaryUI(JPanel mainPanel) {
        this.mainPanel = mainPanel;
        initComponent();
        setAppearence();
        addListeners();
    }

    public void initComponent() {
        headerPanel = new HeaderPanel();
        centerPanel = new CenterPanel();
    }

    public void setAppearence() {
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLayout(new BorderLayout());
        
        headerPanel.setPreferredSize(new Dimension(d.width - 200, 50));
        
        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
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
            // Consistent aur clear naam
            titleLabel = new JLabel("  DOCTOR COMMISSION REPORT"); 
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
            // Close button exact wahi Ledger jaisi position par
            closeButton.setBounds(10+40-5-3, 15, 80, 20);
            rightPanel.add(closeButton);
            rightPanel.setPreferredSize(new Dimension(500, 50)); 

            titleLabel.setForeground(Color.WHITE);
            titleLabel.setFont(new Font("Verdana", Font.BOLD, 18));

            add(titleLabel, BorderLayout.WEST);
            add(rightPanel, BorderLayout.EAST);
        }

        public void addListeners() {
            closeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    CardLayout cardLayout = (CardLayout) mainPanel.getLayout();
                    cardLayout.show(DoctorSummaryUI.this.mainPanel, "dashboardUI");
                }
            });
        }
    }

    // ==========================================
    // CENTER PANEL (Main Container)
    // ==========================================
    class CenterPanel extends JPanel {
        private TopFilterPanel topFilterPanel;
        private TablePanel tablePanel;

        CenterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            topFilterPanel = new TopFilterPanel();
            tablePanel = new TablePanel();
        }

        public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // PathoSync bg
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            add(topFilterPanel, BorderLayout.NORTH);
            add(tablePanel, BorderLayout.CENTER);
            // Is form mein neeche totals ki zaroorat nahi hai, table mein hi sab aayega
        }

        public void addListeners() {}
    }

    // ==========================================
    // TOP FILTER PANEL (Dates & Buttons)
    // ==========================================
    class TopFilterPanel extends JPanel {
        private JLabel fromLabel, toLabel;
        private JDateChooser fromDate, toDate;
        private JButton okBtn, printBtn, excelBtn;

        TopFilterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            fromLabel = new JLabel("From");
            toLabel = new JLabel("To");
            
            fromDate = new JDateChooser(); fromDate.setDateFormatString("dd-MM-yyyy"); fromDate.setDate(new Date());
            toDate = new JDateChooser(); toDate.setDateFormatString("dd-MM-yyyy"); toDate.setDate(new Date());

            okBtn = new JButton("OK"); okBtn.setBackground(new Color(30, 80, 150)); okBtn.setForeground(Color.WHITE);
            printBtn = new JButton("Print"); printBtn.setBackground(new Color(80, 80, 80)); printBtn.setForeground(Color.WHITE);
            excelBtn = new JButton("Excel"); excelBtn.setBackground(new Color(60, 179, 113)); excelBtn.setForeground(Color.WHITE);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null); // Simple Absolute Positioning
            setPreferredSize(new Dimension(0, 60)); // Height fixed for single row

            // Layout inspired by your Ledger image
            fromLabel.setBounds(20, 15, 40, 25);
            fromDate.setBounds(60, 15, 130, 25);

            toLabel.setBounds(210, 15, 30, 25);
            toDate.setBounds(240, 15, 130, 25);

            okBtn.setBounds(390, 15, 80, 25);
            printBtn.setBounds(480, 15, 80, 25);
            excelBtn.setBounds(570, 15, 80, 25);

            add(fromLabel); add(fromDate);
            add(toLabel); add(toDate);
            add(okBtn); add(printBtn); add(excelBtn);
        }

        public void addListeners() {
            // Wahi trick jisse alphabet type na ho sakein
            Component fromField = fromDate.getDateEditor().getUiComponent();
            fromField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '-') {
                        ev.consume();
                    }
                }
            });

            Component toField = toDate.getDateEditor().getUiComponent();
            toField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '-') {
                        ev.consume();
                    }
                }
            });
        }
    }

    // ==========================================
    // TABLE PANEL (Data Table)
    // ==========================================
    class TablePanel extends JPanel {
        private JTable summaryTable;
        private JScrollPane scrollPane;

        TablePanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            // Columns fix rahenge UI prototype ke liye
            String[] cols = {"Doctor Name", "Count (No. of Patients)", "Amount (Total Commission)"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);
            summaryTable = new JTable(model);
            summaryTable.setRowHeight(25);
            summaryTable.getTableHeader().setBackground(new Color(210, 210, 218));
            summaryTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            
            scrollPane = new JScrollPane(summaryTable);
            scrollPane.getViewport().setBackground(Color.WHITE);
        }

        public void setAppearence() {
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createLineBorder(Color.GRAY));
            add(scrollPane, BorderLayout.CENTER);
        }

        public void addListeners() {}
    }
}