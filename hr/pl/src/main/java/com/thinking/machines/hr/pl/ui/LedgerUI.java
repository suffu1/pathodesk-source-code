package com.thinking.machines.hr.pl.ui;

import com.toedter.calendar.*;
import java.awt.*;
import java.util.Date;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class LedgerUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;

    public LedgerUI(JPanel mainPanel) {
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
        private JLabel ledgerTitleLabel;

        HeaderPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            closeButton = new JButton("Close");
            rightPanel = new JPanel();
            ledgerTitleLabel = new JLabel("  LEDGER REPORT");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
            // Close button in Header, exact match with your TestReportUI
            closeButton.setBounds(10+40-5-3, 15, 80, 20);
            rightPanel.add(closeButton);
            rightPanel.setPreferredSize(new Dimension(500, 50)); 

            ledgerTitleLabel.setForeground(Color.WHITE);
            ledgerTitleLabel.setFont(new Font("Verdana", Font.BOLD, 18));

            add(ledgerTitleLabel, BorderLayout.WEST);
            add(rightPanel, BorderLayout.EAST);
        }

        public void addListeners() {
            closeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    CardLayout cardLayout = (CardLayout) mainPanel.getLayout();
                    cardLayout.show(LedgerUI.this.mainPanel, "dashboardUI");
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
    // TOP FILTER PANEL (Accounts, Dates & Buttons)
    // ==========================================
    class TopFilterPanel extends JPanel {
        private JLabel accountLabel, fromLabel, toLabel, openingBalLabel;
        private JComboBox<String> accountCombo;
        private JDateChooser fromDate, toDate;
        private JTextField openingBalField;
        private JButton okBtn, printBtn, excelBtn;

        TopFilterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            accountLabel = new JLabel("Select Account");
            fromLabel = new JLabel("From");
            toLabel = new JLabel("To");
            openingBalLabel = new JLabel("Opening Balance");

            accountCombo = new JComboBox<>(new String[]{"DR LUKMAN NAGORI (BUMS)", "DR D.C SAXENA", "CASH ACCOUNT"});
            accountCombo.setEditable(true); // Search karne ke liye

            fromDate = new JDateChooser(); fromDate.setDateFormatString("dd-MM-yyyy"); fromDate.setDate(new Date());
            toDate = new JDateChooser(); toDate.setDateFormatString("dd-MM-yyyy"); toDate.setDate(new Date());

            openingBalField = new JTextField("0.00");
            openingBalField.setEditable(false);
            openingBalField.setBackground(new Color(210, 210, 218));
            openingBalField.setHorizontalAlignment(SwingConstants.RIGHT);

            okBtn = new JButton("OK"); okBtn.setBackground(new Color(30, 80, 150)); okBtn.setForeground(Color.WHITE);
            printBtn = new JButton("Print"); printBtn.setBackground(new Color(80, 80, 80)); printBtn.setForeground(Color.WHITE);
            excelBtn = new JButton("Excel"); excelBtn.setBackground(new Color(60, 179, 113)); excelBtn.setForeground(Color.WHITE);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null); // Simple Absolute Positioning
            setPreferredSize(new Dimension(0, 110)); // Height fixed to 110

            // Row 1
            accountLabel.setBounds(20, 10, 200, 20);
            accountCombo.setBounds(20, 30, 350, 25);
            
            okBtn.setBounds(390+500-70-50+10, 30, 80, 25);
            printBtn.setBounds(480+500-70-50+10, 30, 80, 25);
            excelBtn.setBounds(570+500-70-50+10, 30, 80, 25);

            // Row 2
            fromLabel.setBounds(390, 30, 40, 25);
            fromDate.setBounds(390+30+5, 30, 130, 25);

            toLabel.setBounds(390+210-20, 30, 30, 25);
            toDate.setBounds(390+240-30, 30, 130, 25);

            openingBalLabel.setBounds(20, 70, 110, 25);
            openingBalField.setBounds(20+10+110, 70, 120, 25);

            add(accountLabel); add(accountCombo);
            add(okBtn); add(printBtn); add(excelBtn);
            add(fromLabel); add(fromDate);
            add(toLabel); add(toDate);
            add(openingBalLabel); add(openingBalField);
        }

        public void addListeners() {
Component fromField=fromDate.getDateEditor().getUiComponent();
fromField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c) && c!='-')
{
ev.consume();
}
}
});
Component toField=toDate.getDateEditor().getUiComponent();

toField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c) && c!='-')
{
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
        private JTable ledgerTable;
        private JScrollPane scrollPane;

        TablePanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            String[] cols = {"Date", "Type", "No", "Name", "Particulars", "Debit", "Credit", "Balance"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);
            ledgerTable = new JTable(model);
            ledgerTable.setRowHeight(25);
            ledgerTable.getTableHeader().setBackground(new Color(210, 210, 218));
            ledgerTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            
            scrollPane = new JScrollPane(ledgerTable);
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
        private JLabel totalDrLabel, totalCrLabel, balanceLabel;
        private JTextField totalDrField, totalCrField, balanceField;

        BottomTotalPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            totalDrLabel = new JLabel("Total Dr.", SwingConstants.CENTER);
            totalCrLabel = new JLabel("Total Cr.", SwingConstants.CENTER);
            balanceLabel = new JLabel("Balance", SwingConstants.CENTER);

            totalDrField = new JTextField("0.00"); totalDrField.setHorizontalAlignment(SwingConstants.RIGHT); totalDrField.setEditable(false);
            totalCrField = new JTextField("0.00"); totalCrField.setHorizontalAlignment(SwingConstants.RIGHT); totalCrField.setEditable(false);
            balanceField = new JTextField("0.00"); balanceField.setHorizontalAlignment(SwingConstants.RIGHT); balanceField.setEditable(false);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 60)); // Height fixed to 60

            // Assuming standard screen widths, positioning these to the right side
            Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
            int startX = d.width - 200 - 15 - 400 - 30; // 400 is total width of 3 boxes

            totalDrLabel.setBounds(startX, 10, 120, 20);
            totalDrField.setBounds(startX, 30, 120, 25);

            totalCrLabel.setBounds(startX + 130, 10, 120, 20);
            totalCrField.setBounds(startX + 130, 30, 120, 25);

            balanceLabel.setBounds(startX + 260, 10, 120, 20);
            balanceField.setBounds(startX + 260, 30, 120, 25);

            add(totalDrLabel); add(totalDrField);
            add(totalCrLabel); add(totalCrField);
            add(balanceLabel); add(balanceField);
        }

        public void addListeners() {}
    }
}