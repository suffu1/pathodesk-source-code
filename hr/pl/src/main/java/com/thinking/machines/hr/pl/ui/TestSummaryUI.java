package com.thinking.machines.hr.pl.ui;

import com.toedter.calendar.*;
import java.awt.*;
import java.util.Date;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class TestSummaryUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;

    public TestSummaryUI(JPanel mainPanel) {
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
            titleLabel = new JLabel("  TEST SUMMARY REPORT");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
            closeButton.setBounds(10+40-5-3, 15, 80, 20); // Consistent positioning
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
                    cardLayout.show(TestSummaryUI.this.mainPanel, "dashboardUI");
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
        private BottomTotalPanel bottomTotalPanel;

        CenterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            topFilterPanel = new TopFilterPanel();
            tablePanel = new TablePanel();
            bottomTotalPanel = new BottomTotalPanel();
        }

        public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // PathoSync bg
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            add(topFilterPanel, BorderLayout.NORTH);
            add(tablePanel, BorderLayout.CENTER);
            add(bottomTotalPanel, BorderLayout.SOUTH);
        }

        public void addListeners() {}
    }

    // ==========================================
    // TOP FILTER PANEL (Dates, Category & Buttons)
    // ==========================================
    class TopFilterPanel extends JPanel {
        private JLabel fromLabel, toLabel, categoryLabel;
        private JDateChooser fromDate, toDate;
        private JComboBox<String> categoryCombo;
        private JButton okBtn, printBtn, excelBtn;

        TopFilterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            fromLabel = new JLabel("From");
            toLabel = new JLabel("To");
            categoryLabel = new JLabel("Test Group / Category");
            
            fromDate = new JDateChooser(); fromDate.setDateFormatString("dd-MM-yyyy"); fromDate.setDate(new Date());
            toDate = new JDateChooser(); toDate.setDateFormatString("dd-MM-yyyy"); toDate.setDate(new Date());

            categoryCombo = new JComboBox<>(new String[]{"All Tests", "Hematology (Blood)", "Biochemistry", "Serology", "Urine/Stool"});

            okBtn = new JButton("OK"); okBtn.setBackground(new Color(30, 80, 150)); okBtn.setForeground(Color.WHITE);
            printBtn = new JButton("Print"); printBtn.setBackground(new Color(80, 80, 80)); printBtn.setForeground(Color.WHITE);
            excelBtn = new JButton("Excel"); excelBtn.setBackground(new Color(60, 179, 113)); excelBtn.setForeground(Color.WHITE);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 60)); // Single row height

            int yLbl = 15;
            int height = 25;

            fromLabel.setBounds(20, yLbl, 40, height);
            fromDate.setBounds(60, yLbl, 130, height);

            toLabel.setBounds(210, yLbl, 30, height);
            toDate.setBounds(240, yLbl, 130, height);

            categoryLabel.setBounds(390, yLbl, 140, height);
            categoryCombo.setBounds(530, yLbl, 180, height);

            okBtn.setBounds(730, yLbl, 60, height);
            printBtn.setBounds(800, yLbl, 80, height);
            excelBtn.setBounds(890, yLbl, 80, height);

            add(fromLabel); add(fromDate);
            add(toLabel); add(toDate);
            add(categoryLabel); add(categoryCombo);
            add(okBtn); add(printBtn); add(excelBtn);
        }

        public void addListeners() {
            // Block Alphabets in JDateChooser
            Component fField = fromDate.getDateEditor().getUiComponent();
            fField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '-') ev.consume();
                }
            });

            Component tField = toDate.getDateEditor().getUiComponent();
            tField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '-') ev.consume();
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
            String[] cols = {"S.No", "Test Name", "Category", "Count (Times Performed)", "Total Revenue Generated"};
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

    // ==========================================
    // BOTTOM TOTALS PANEL
    // ==========================================
    class BottomTotalPanel extends JPanel {
        private JLabel totalCountLbl, grandTotalLbl;
        private JTextField totalCountField, grandTotalField;

        BottomTotalPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            totalCountLbl = new JLabel("Total Tests Performed", SwingConstants.RIGHT);
            grandTotalLbl = new JLabel("Grand Total Revenue", SwingConstants.RIGHT);

            totalCountField = new JTextField("0"); 
            totalCountField.setHorizontalAlignment(SwingConstants.CENTER); 
            totalCountField.setEditable(false);
            totalCountField.setBackground(new Color(220, 220, 220));

            grandTotalField = new JTextField("0.00"); 
            grandTotalField.setHorizontalAlignment(SwingConstants.RIGHT); 
            grandTotalField.setEditable(false);
            grandTotalField.setBackground(new Color(220, 220, 220));
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 50)); 

            Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
            int startX = d.width - 200 - 15 - 500; // Right side alignment
            
            totalCountLbl.setBounds(startX, 10, 150, 25);
            totalCountField.setBounds(startX + 160, 10, 80, 25);

            grandTotalLbl.setBounds(startX + 260, 10, 130, 25);
            grandTotalField.setBounds(startX + 400, 10, 100, 25);

            add(totalCountLbl); add(totalCountField);
            add(grandTotalLbl); add(grandTotalField);
        }

        public void addListeners() {}
    }
}