package com.thinking.machines.hr.pl.ui;

import com.toedter.calendar.*;
import java.awt.*;
import java.util.Date;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class QuickPaymentUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;
    private TopEntryPanel topEntryPanel;

    public QuickPaymentUI(JPanel mainPanel) {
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
            titleLabel = new JLabel("  QUICK PAYMENT");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
            // Close button exact wahi purani position par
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
                    cardLayout.show(QuickPaymentUI.this.mainPanel, "dashboardUI");
                }
            });
        }
    }

    // ==========================================
    // CENTER PANEL (Main Container)
    // ==========================================
    class CenterPanel extends JPanel {
        private TablePanel tablePanel;
        private BottomControlPanel bottomControlPanel;

        CenterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            topEntryPanel = new TopEntryPanel();
            tablePanel = new TablePanel();
            bottomControlPanel = new BottomControlPanel();
        }

        public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // PathoSync bg
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            add(topEntryPanel, BorderLayout.NORTH);
            add(tablePanel, BorderLayout.CENTER);
            add(bottomControlPanel, BorderLayout.SOUTH);
        }

        public void addListeners() {}
    }

    // ==========================================
    // TOP ENTRY PANEL (Date, Account & Amount Entry)
    // ==========================================
    class TopEntryPanel extends JPanel {
        private JLabel dateLabel, payModeLabel;
        private JDateChooser paymentDate;
        private JComboBox<String> payModeCombo;
        
        private JLabel recNoLbl, accountLbl, amountLbl, discountLbl, totalAmtLbl, remarksLbl;
        private JTextField recNoField, amountField, discountField, totalAmtField, remarksField;
        private JComboBox<String> accountCombo;
        private JButton addAccountBtn, saveBtn;

        TopEntryPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            dateLabel = new JLabel("Date");
            paymentDate = new JDateChooser(); paymentDate.setDateFormatString("dd-MM-yyyy"); paymentDate.setDate(new Date());
            
            payModeLabel = new JLabel("Payment Mode");
            payModeCombo = new JComboBox<>(new String[]{"Cash", "PhonePe", "Google Pay", "Bank Transfer"});

            recNoLbl = new JLabel("Receipt No.", SwingConstants.CENTER);
            accountLbl = new JLabel("Account Name");
            amountLbl = new JLabel("Amount", SwingConstants.CENTER);
            discountLbl = new JLabel("Discount", SwingConstants.CENTER);
            totalAmtLbl = new JLabel("Total Amount", SwingConstants.CENTER);
            remarksLbl = new JLabel("Remarks");

            recNoField = new JTextField("1"); recNoField.setHorizontalAlignment(SwingConstants.CENTER); recNoField.setEditable(false);
            
            accountCombo = new JComboBox<>(new String[]{"DR LUKMAN NAGORI (BUMS)", "STATIONERY EXPENSE", "TEA/COFFEE EXPENSE"});
            accountCombo.setEditable(true);
            
            addAccountBtn = new JButton("+");
            addAccountBtn.setMargin(new Insets(0,0,0,0));

            amountField = new JTextField(); amountField.setHorizontalAlignment(SwingConstants.RIGHT);
            discountField = new JTextField(); discountField.setHorizontalAlignment(SwingConstants.RIGHT);
            totalAmtField = new JTextField(); totalAmtField.setHorizontalAlignment(SwingConstants.RIGHT);
            remarksField = new JTextField();

            saveBtn = new JButton("Save"); 
            saveBtn.setBackground(new Color(60, 179, 113)); // Green
            saveBtn.setForeground(Color.WHITE);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 110)); // Fixed height

            // Row 1: Date & Payment Mode
            dateLabel.setBounds(20, 10, 40, 25);
            paymentDate.setBounds(60, 10, 130, 25);

            payModeLabel.setBounds(220, 10, 100, 25);
            payModeCombo.setBounds(320, 10, 150, 25);

            // Row 2: Labels
            int yLbl = 50;
            recNoLbl.setBounds(10, yLbl, 80, 20);
            accountLbl.setBounds(100, yLbl, 250, 20);
            amountLbl.setBounds(390, yLbl, 100, 20);
            discountLbl.setBounds(500, yLbl, 100, 20);
            totalAmtLbl.setBounds(610, yLbl, 100, 20);
            remarksLbl.setBounds(720, yLbl, 180, 20);

            // Row 3: Fields
            int yFld = 70;
            int height = 25;
            recNoField.setBounds(10, yFld, 80, height);
            accountCombo.setBounds(100, yFld, 250, height);
            addAccountBtn.setBounds(355, yFld, 25, height); // Plus button to add new account
            amountField.setBounds(390, yFld, 100, height);
            discountField.setBounds(500, yFld, 100, height);
            totalAmtField.setBounds(610, yFld, 100, height);
            remarksField.setBounds(720, yFld, 180, height);
            saveBtn.setBounds(910, yFld, 80, height);

            add(dateLabel); add(paymentDate);
            add(payModeLabel); add(payModeCombo);

            add(recNoLbl); add(accountLbl); add(amountLbl); add(discountLbl); add(totalAmtLbl); add(remarksLbl);
            add(recNoField); add(accountCombo); add(addAccountBtn); add(amountField); add(discountField); add(totalAmtField); add(remarksField); add(saveBtn);
        }

        public void addListeners() {
            // Block Alphabets in Date
            Component dateField = paymentDate.getDateEditor().getUiComponent();
            dateField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '-') ev.consume();
                }
            });
            
            // Amount aur Discount mein sirf numbers
            KeyAdapter numberAdapter = new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '.') ev.consume();
                }
            };
            amountField.addKeyListener(numberAdapter);
            discountField.addKeyListener(numberAdapter);
addAccountBtn.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
JFrame parentFrame=(JFrame)SwingUtilities.getWindowAncestor(QuickPaymentUI.this);
AccountMasterUI accountMasterUI=new AccountMasterUI(parentFrame);
accountMasterUI.setVisible(true);
}
});
        }
    }

    // ==========================================
    // TABLE PANEL (Data Table)
    // ==========================================
    class TablePanel extends JPanel {
        private JTable paymentTable;
        private JScrollPane scrollPane;

        TablePanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            String[] cols = {"Rec. No.", "Account", "Amount", "Dis Amt.", "Total Amt", "Remarks"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);
            paymentTable = new JTable(model);
            paymentTable.setRowHeight(25);
            paymentTable.getTableHeader().setBackground(new Color(210, 210, 218));
            paymentTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            
            scrollPane = new JScrollPane(paymentTable);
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
    // BOTTOM CONTROL PANEL (Pagination, Actions, Totals)
    // ==========================================
    class BottomControlPanel extends JPanel {
        private JCheckBox selectAllCheck;
        private JButton firstBtn, prevBtn, nextBtn, lastBtn;
        private JButton printBtn, whatsappBtn, deleteBtn;
        private JLabel amtTotalLbl, discTotalLbl, grandTotalLbl;
        private JTextField amtTotalField, discTotalField, grandTotalField;

        BottomControlPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            selectAllCheck = new JCheckBox("Select All"); 
            selectAllCheck.setFont(new Font("Arial", Font.BOLD, 12));

            // Pagination Buttons
            firstBtn = new JButton("|<<"); firstBtn.setBackground(new Color(60, 179, 113)); firstBtn.setForeground(Color.WHITE);
            prevBtn = new JButton("<<"); prevBtn.setBackground(new Color(60, 179, 113)); prevBtn.setForeground(Color.WHITE);
            nextBtn = new JButton(">>"); nextBtn.setBackground(new Color(60, 179, 113)); nextBtn.setForeground(Color.WHITE);
            lastBtn = new JButton(">>|"); lastBtn.setBackground(new Color(60, 179, 113)); lastBtn.setForeground(Color.WHITE);

            // Action Buttons
            printBtn = new JButton("Print"); printBtn.setBackground(new Color(128, 0, 128)); printBtn.setForeground(Color.WHITE); // Purple
            whatsappBtn = new JButton("Whatsapp"); whatsappBtn.setBackground(new Color(34, 139, 34)); whatsappBtn.setForeground(Color.WHITE); // Green
            deleteBtn = new JButton("Delete"); deleteBtn.setBackground(new Color(178, 34, 34)); deleteBtn.setForeground(Color.WHITE); // Red

            // Totals
            amtTotalLbl = new JLabel("Amount", SwingConstants.CENTER);
            discTotalLbl = new JLabel("Discount", SwingConstants.CENTER);
            grandTotalLbl = new JLabel("Total Amt", SwingConstants.CENTER);

            Color readOnlyBg = new Color(220, 220, 220);
            amtTotalField = new JTextField("0.00"); amtTotalField.setHorizontalAlignment(SwingConstants.RIGHT); amtTotalField.setEditable(false); amtTotalField.setBackground(readOnlyBg);
            discTotalField = new JTextField("0.00"); discTotalField.setHorizontalAlignment(SwingConstants.RIGHT); discTotalField.setEditable(false); discTotalField.setBackground(readOnlyBg);
            grandTotalField = new JTextField("0.00"); grandTotalField.setHorizontalAlignment(SwingConstants.RIGHT); grandTotalField.setEditable(false); grandTotalField.setBackground(readOnlyBg);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 80)); // Fixed height

            // Left: Checkbox & Pagination
            selectAllCheck.setBounds(10, 5, 100, 20); selectAllCheck.setOpaque(false);
            int yBtn = 30;
            firstBtn.setBounds(10, yBtn, 50, 25);
            prevBtn.setBounds(65, yBtn, 50, 25);
            nextBtn.setBounds(120, yBtn, 50, 25);
            lastBtn.setBounds(175, yBtn, 50, 25);

            // Center: Action Buttons
            Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
            int centerX = (d.width - 200) / 2 - 150; // Center approximation
            printBtn.setBounds(centerX, yBtn, 80, 25);
            whatsappBtn.setBounds(centerX + 90, yBtn, 100, 25);
            deleteBtn.setBounds(centerX + 200, yBtn, 80, 25);

            // Right: Totals
            int rightX = d.width - 200 - 15 - 340; 
            amtTotalLbl.setBounds(rightX, 10, 100, 20);      amtTotalField.setBounds(rightX, yBtn, 100, 25);
            discTotalLbl.setBounds(rightX + 110, 10, 100, 20); discTotalField.setBounds(rightX + 110, yBtn, 100, 25);
            grandTotalLbl.setBounds(rightX + 220, 10, 100, 20); grandTotalField.setBounds(rightX + 220, yBtn, 100, 25);

            add(selectAllCheck);
            add(firstBtn); add(prevBtn); add(nextBtn); add(lastBtn);
            add(printBtn); add(whatsappBtn); add(deleteBtn);
            add(amtTotalLbl); add(amtTotalField);
            add(discTotalLbl); add(discTotalField);
            add(grandTotalLbl); add(grandTotalField);
        }

        public void addListeners() {}
    }
}