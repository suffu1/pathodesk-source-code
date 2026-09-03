package com.thinking.machines.hr.pl.ui;

import com.toedter.calendar.*;
import java.awt.*;
import java.util.Date;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class OutstandingUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;

    public OutstandingUI(JPanel mainPanel) {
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
            titleLabel = new JLabel("  OUTSTANDING RECEIVABLE");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            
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
                    cardLayout.show(OutstandingUI.this.mainPanel, "dashboardUI");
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
        private BottomFilterPanel bottomFilterPanel;

        CenterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            topFilterPanel = new TopFilterPanel();
            tablePanel = new TablePanel();
            bottomFilterPanel = new BottomFilterPanel();
        }

        public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // PathoSync bg
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            add(topFilterPanel, BorderLayout.NORTH);
            add(tablePanel, BorderLayout.CENTER);
            add(bottomFilterPanel, BorderLayout.SOUTH);
        }

        public void addListeners() {}
    }

    // ==========================================
    // TOP FILTER PANEL (Date, Buttons & Checkboxes)
    // ==========================================
    class TopFilterPanel extends JPanel {
        private JLabel  toDateLabel;
        private JDateChooser toDate;
        private JButton okBtn, printBtn, whatsappBtn;
        private JCheckBox selectAllCheck, showDebtorsCheck;

        TopFilterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            
            

            toDateLabel = new JLabel("To Date");
            toDate = new JDateChooser(); 
            toDate.setDateFormatString("dd-MM-yyyy"); 
            toDate.setDate(new Date());

            okBtn = new JButton("OK"); okBtn.setBackground(new Color(30, 80, 150)); okBtn.setForeground(Color.WHITE);
            printBtn = new JButton("Print"); printBtn.setBackground(new Color(80, 80, 80)); printBtn.setForeground(Color.WHITE);
            whatsappBtn = new JButton("Whatsapp"); whatsappBtn.setBackground(new Color(0, 102, 153)); whatsappBtn.setForeground(Color.WHITE);

            selectAllCheck = new JCheckBox("Select All"); 
            selectAllCheck.setForeground(Color.RED); 
            selectAllCheck.setFont(new Font("Arial", Font.ITALIC, 12));

            showDebtorsCheck = new JCheckBox("Show Only Debtors"); 
            showDebtorsCheck.setForeground(Color.RED);
            showDebtorsCheck.setFont(new Font("Arial", Font.ITALIC, 12));
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 80)); // Fixed height

            // Row 1
           
            
            toDateLabel.setBounds(400, 5, 80, 20);
            toDate.setBounds(380, 25, 120, 25);

            okBtn.setBounds(550, 25, 60, 25);
            printBtn.setBounds(620, 25, 80, 25);
            whatsappBtn.setBounds(710, 25, 100, 25);

            // Row 2 (Checkboxes)
            selectAllCheck.setBounds(15, 50, 100, 20); selectAllCheck.setOpaque(false);
            showDebtorsCheck.setBounds(120, 50, 150, 20); showDebtorsCheck.setOpaque(false);

           
            add(toDateLabel); add(toDate);
            add(okBtn); add(printBtn); add(whatsappBtn);
            add(selectAllCheck); add(showDebtorsCheck);
        }

        public void addListeners() {
Component toDateTextField=toDate.getDateEditor().getUiComponent();
toDateTextField.addKeyListener(new KeyAdapter(){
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
        private JTable outstandingTable;
        private JScrollPane scrollPane;

        TablePanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            // Columns fix rahenge
            String[] cols = {"", "Name", "City", "Mobile", "Balance"}; // First column blank for checkbox if needed
            DefaultTableModel model = new DefaultTableModel(cols, 0);
            outstandingTable = new JTable(model);
            outstandingTable.setRowHeight(25);
            outstandingTable.getTableHeader().setBackground(new Color(210, 210, 218));
            outstandingTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            
            scrollPane = new JScrollPane(outstandingTable);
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
    // BOTTOM FILTER PANEL (Search Boxes & Totals)
    // ==========================================
    class BottomFilterPanel extends JPanel {
        private JLabel custNameLbl, groupLbl, cityLbl, amtGreaterLbl, amtLessLbl, totalAmtLbl;
        private JTextField custNameField, groupField, cityField, amtGreaterField, amtLessField, totalAmtField;

        BottomFilterPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            custNameLbl = new JLabel("Customer Name", SwingConstants.CENTER);
            groupLbl = new JLabel("Group", SwingConstants.CENTER);
            cityLbl = new JLabel("City", SwingConstants.CENTER);
            amtGreaterLbl = new JLabel("Show Amount Greater Than", SwingConstants.CENTER);
            amtLessLbl = new JLabel("Show Amount Less Than", SwingConstants.CENTER);
            totalAmtLbl = new JLabel("Total Amount", SwingConstants.CENTER);

            custNameField = new JTextField();
            groupField = new JTextField();
            cityField = new JTextField();
            amtGreaterField = new JTextField();
            amtLessField = new JTextField();
            
            totalAmtField = new JTextField("0.00"); 
            totalAmtField.setHorizontalAlignment(SwingConstants.RIGHT); 
            totalAmtField.setEditable(false);
            totalAmtField.setBackground(new Color(220, 220, 220));
        }

        public void setAppearence() {
            setOpaque(false);
            setLayout(null);
            setPreferredSize(new Dimension(0, 70));

            int yLabel = 10;
            int yField = 30;
            int height = 25;

            // X positions calculated for a clean row
            custNameLbl.setBounds(10, yLabel, 150, 20);      custNameField.setBounds(10, yField, 150, height);
            groupLbl.setBounds(170, yLabel, 100, 20);        groupField.setBounds(170, yField, 100, height);
            cityLbl.setBounds(280, yLabel, 100, 20);         cityField.setBounds(280, yField, 100, height);
            amtGreaterLbl.setBounds(390, yLabel, 160, 20);   amtGreaterField.setBounds(390, yField, 160, height);
            amtLessLbl.setBounds(560, yLabel, 150, 20);      amtLessField.setBounds(560, yField, 150, height);

            // Total Amount thoda right side mein
            totalAmtLbl.setBounds(780, yLabel, 120, 20);     totalAmtField.setBounds(780, yField, 120, height);

            add(custNameLbl); add(custNameField);
            add(groupLbl); add(groupField);
            add(cityLbl); add(cityField);
            add(amtGreaterLbl); add(amtGreaterField);
            add(amtLessLbl); add(amtLessField);
            add(totalAmtLbl); add(totalAmtField);
        }

        public void addListeners() {}
    }
}