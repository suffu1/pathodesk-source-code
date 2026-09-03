package com.thinking.machines.hr.pl.ui;
import com.toedter.calendar.*;
import java.awt.*;
import java.util.Date;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class DoctorSharingUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;

    public DoctorSharingUI(JPanel mainPanel) {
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
            // Consistent Name!
            titleLabel = new JLabel("  DOCTOR COMMISSION SHARING");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
            // Close button in Header, exact match with your UI preference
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
                    cardLayout.show(DoctorSharingUI.this.mainPanel, "dashboardUI");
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
        private JLabel selectNameLabel, pShareLabel, fromLabel, toLabel;
        private JComboBox<String> nameCombo;
        private JTextField pShareField;
        private JDateChooser fromDate, toDate;
        private JButton okBtn, printBtn, excelBtn;
        private JCheckBox selectAllCheck;

        TopFilterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            selectNameLabel = new JLabel("Select Name");
            pShareLabel = new JLabel("P.Share (%)");
            fromLabel = new JLabel("From");
            toLabel = new JLabel("To");

            nameCombo = new JComboBox<>(new String[]{"DR LUKMAN NAGORI (BUMS)", "DR D.C SAXENA"});
            nameCombo.setEditable(true);

            pShareField = new JTextField("20");
            pShareField.setHorizontalAlignment(SwingConstants.CENTER);

            fromDate = new JDateChooser(); fromDate.setDateFormatString("dd-MM-yyyy"); fromDate.setDate(new Date());
            toDate = new JDateChooser(); toDate.setDateFormatString("dd-MM-yyyy"); toDate.setDate(new Date());

            okBtn = new JButton("OK"); okBtn.setBackground(new Color(30, 80, 150)); okBtn.setForeground(Color.WHITE);
            printBtn = new JButton("Print"); printBtn.setBackground(new Color(80, 80, 80)); printBtn.setForeground(Color.WHITE);
            excelBtn = new JButton("Export To Excel"); excelBtn.setBackground(new Color(200, 30, 60)); excelBtn.setForeground(Color.WHITE);

            selectAllCheck = new JCheckBox("Select All");
            selectAllCheck.setForeground(Color.RED);
            selectAllCheck.setFont(new Font("Arial", Font.ITALIC, 12));
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null); // Simple Absolute Positioning
            setPreferredSize(new Dimension(0, 100)); // Fixed height

            // Row 1
            selectNameLabel.setBounds(20+300+80, 10, 100, 20);
            nameCombo.setBounds(20+300+80, 30, 250, 25);
            
            pShareLabel.setBounds(280+300+80, 10, 80, 20);
            pShareField.setBounds(280+300+80, 30, 60, 25);

            okBtn.setBounds(360+600-200, 30, 60, 25);
            printBtn.setBounds(430+600-200, 30, 80, 25);
            excelBtn.setBounds(520+600-200, 30, 130, 25);

            // Row 2
            selectAllCheck.setBounds(15, 65, 100, 25);
            selectAllCheck.setOpaque(false);

            fromLabel.setBounds(30-10, 30, 40, 25);
            fromDate.setBounds(70-10, 30, 130, 25);

            toLabel.setBounds(310-90-10, 30, 30, 25);
            toDate.setBounds(340-90-10, 30, 130, 25);

            add(selectNameLabel); add(nameCombo);
            add(pShareLabel); add(pShareField);
            add(okBtn); add(printBtn); add(excelBtn);
            add(selectAllCheck);
            add(fromLabel); add(fromDate);
            add(toLabel); add(toDate);
        }

        public void addListeners() {
            // JDateChooser Alphabet blocker logic
            Component fromField = fromDate.getDateEditor().getUiComponent();
            fromField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c = ev.getKeyChar();
                    if(!Character.isDigit(c) && c != '-') ev.consume();
                }
            });

            Component toField = toDate.getDateEditor().getUiComponent();
            toField.addKeyListener(new KeyAdapter(){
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
        private JTable sharingTable;
        private JScrollPane scrollPane;

        TablePanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            String[] cols = {"Select", "Date", "Vch", "Patient Name", "Test", "Cost", "Dis Amt", "Dis Given", "P.Share"};
            
            // Custom TableModel taaki pehla column asli Checkbox bane!
            DefaultTableModel model = new DefaultTableModel(cols, 0) {
                @Override
                public Class<?> getColumnClass(int columnIndex) {
                    if (columnIndex == 0) return Boolean.class; // Column 0 ko Checkbox bana dega
                    return super.getColumnClass(columnIndex);
                }
            };

            sharingTable = new JTable(model);
            sharingTable.setRowHeight(25);
            sharingTable.getTableHeader().setBackground(new Color(60, 179, 113)); // Green header as per image
            sharingTable.getTableHeader().setForeground(Color.WHITE);
            sharingTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            
            // Adding a dummy row with Checkbox Ticked (true)
            model.addRow(new Object[]{true, "16-04-2026", "202", "Sufiyan Nagori", "CBC, LFT", "500.00", "0.00", "B", "100.00"});

            scrollPane = new JScrollPane(sharingTable);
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
        private JButton postLedgerBtn;
        private JLabel countLabel, totalCostLabel, totalDiscLabel, totalShareLabel;
        private JTextField countField, totalCostField, totalDiscField, totalShareField;

        BottomTotalPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            postLedgerBtn = new JButton("Post to Ledger");
            postLedgerBtn.setBackground(Color.RED);
            postLedgerBtn.setForeground(Color.WHITE);
            postLedgerBtn.setFont(new Font("Verdana", Font.BOLD, 12));

            countLabel = new JLabel("Count #", SwingConstants.CENTER);
            totalCostLabel = new JLabel("Total Cost", SwingConstants.CENTER);
            totalDiscLabel = new JLabel("Total Discount", SwingConstants.CENTER);
            totalShareLabel = new JLabel("Total Share", SwingConstants.CENTER);

            countField = new JTextField("0"); countField.setHorizontalAlignment(SwingConstants.RIGHT); countField.setEditable(false);
            totalCostField = new JTextField("0.00"); totalCostField.setHorizontalAlignment(SwingConstants.RIGHT); totalCostField.setEditable(false);
            totalDiscField = new JTextField("0.00"); totalDiscField.setHorizontalAlignment(SwingConstants.RIGHT); totalDiscField.setEditable(false);
            totalShareField = new JTextField("0.00"); totalShareField.setHorizontalAlignment(SwingConstants.RIGHT); totalShareField.setEditable(false);
            
            Color readOnlyBg = new Color(220, 220, 220);
            countField.setBackground(readOnlyBg); totalCostField.setBackground(readOnlyBg);
            totalDiscField.setBackground(readOnlyBg); totalShareField.setBackground(readOnlyBg);
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 60)); // Height fixed to 60

            // Left side Button
            postLedgerBtn.setBounds(20, 15, 150, 30);

            // Right side Totals
            Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
            int startX = d.width - 200 - 15 - 450; // Dynamic positioning from right

            countLabel.setBounds(startX, 10, 90, 20);
            countField.setBounds(startX, 30, 90, 25);

            totalCostLabel.setBounds(startX + 100, 10, 90, 20);
            totalCostField.setBounds(startX + 100, 30, 90, 25);

            totalDiscLabel.setBounds(startX + 200, 10, 100, 20);
            totalDiscField.setBounds(startX + 200, 30, 100, 25);

            totalShareLabel.setBounds(startX + 310, 10, 90, 20);
            totalShareField.setBounds(startX + 310, 30, 90, 25);

            add(postLedgerBtn);
            add(countLabel); add(countField);
            add(totalCostLabel); add(totalCostField);
            add(totalDiscLabel); add(totalDiscField);
            add(totalShareLabel); add(totalShareField);
        }

        public void addListeners() {}
    }
}