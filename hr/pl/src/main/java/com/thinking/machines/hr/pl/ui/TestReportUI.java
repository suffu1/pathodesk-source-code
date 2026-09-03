
package com.thinking.machines.hr.pl.ui; 
import com.toedter.calendar.*;
import java.awt.*;
import java.text.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;


import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.pl.helper.*;
import com.thinking.machines.enums.*;


import com.thinking.machines.hr.pl.model.*;
public class TestReportUI  extends JPanel
{       
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;
    private String mode;
    private TopFilterPanel topFilterPanel;
    private TestReportModel testReportModel;
    private TestReportEntryUIListener listener;
    public TestReportUI(JPanel mainPanel,String mode)  throws BLException
    {
        this.mainPanel = mainPanel;
        this.mode=mode;
        topFilterPanel = new TopFilterPanel();
        testReportModel=new TestReportModel(topFilterPanel.fromDateChooser.getDate(),topFilterPanel.toDateChooser.getDate());    //fromDateChooser, toDateChooser;
        initComponent();
        setAppearence();
        addListeners();
setInitialMode();
    }
public void setInitialMode()
{
if(mode.equalsIgnoreCase("Pending"))
{
TestReportUI.this.topFilterPanel.pendingRadio.setSelected(true);
}
else if(mode.equalsIgnoreCase("Complete"))
{
TestReportUI.this.topFilterPanel.completeRadio.setSelected(true);
}else if(mode.equalsIgnoreCase("Both"))
{
TestReportUI.this.topFilterPanel.bothRadio.setSelected(true);
}
}
public void setListener(TestReportEntryUIListener listener)
{
this.listener=listener;
}
    public void initComponent()
    {
        headerPanel = new HeaderPanel();
        centerPanel = new CenterPanel();
    }

    public void setAppearence()
    {
       setBackground(new Color(230,240,250));
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        headerPanel.setPreferredSize(new Dimension(d.width - 200, 50));
        
        setLayout(new BorderLayout());
        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    public void addListeners()
    {
    }

    // --- CENTER PANEL (MAIN CONTENT) ---
    class CenterPanel extends JPanel
    {
        
        private TableDataPanel tableDataPanel;

        CenterPanel()
        {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent()
        {
            tableDataPanel = new TableDataPanel();
        }

        public void setAppearence()
        {
            setLayout(new BorderLayout());
            // Upar filter section
            add(topFilterPanel, BorderLayout.NORTH);
            // Neeche table section
            add(tableDataPanel, BorderLayout.CENTER);
            setBackground(Color.WHITE);
        }

        public void addListeners() {}
    }

    // --- TOP FILTER PANEL (Dates, Radio Buttons, Action Buttons) ---
    class TopFilterPanel extends JPanel
    {
        private JLabel fromLabel, toLabel;
        private JDateChooser fromDateChooser, toDateChooser;
        private JRadioButton pendingRadio, completeRadio, bothRadio;
        private ButtonGroup statusGroup;
        private JPanel radioPanel;
           
        private JButton okButton, printButton;

        TopFilterPanel()
        {
            initComponent();
            setAppearence();
            addListeners();
         }
public void setPendingMode()
{

}
public void setCompleteMode()
{

}
public void setBothMode()
{

}
        public void initComponent()
        {
         
            fromLabel = new JLabel("From Date :");
            toLabel = new JLabel("To Date :");
            
            fromDateChooser = new JDateChooser();
            fromDateChooser.setDateFormatString("dd-MM-yyyy");
            fromDateChooser.setDate(new Date());

            toDateChooser = new JDateChooser();
            toDateChooser.setDateFormatString("dd-MM-yyyy");
            toDateChooser.setDate(new Date());

            pendingRadio = new JRadioButton("Pending");
            pendingRadio.setForeground(Color.RED);
            completeRadio = new JRadioButton("Complete");
            completeRadio.setForeground(new Color(0, 150, 0));
            bothRadio=new JRadioButton("Both");          
            
            statusGroup = new ButtonGroup();
            statusGroup.add(pendingRadio);
            statusGroup.add(completeRadio);
            statusGroup.add(bothRadio);

            radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            radioPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            
            okButton = new JButton("OK");
            okButton.setBackground(new Color(30, 80, 150));
            okButton.setForeground(Color.WHITE);
            
            printButton = new JButton("Print");
            printButton.setBackground(new Color(30, 150, 80));
            printButton.setForeground(Color.WHITE);
            
        }

        public void setAppearence()
        {
            setPreferredSize(new Dimension(0, 60));
            setLayout(null); // Absolute positioning for exact match

setBackground(new Color(230,240,250));
          setForeground(new Color(230,240,250));

            setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

            fromLabel.setBounds(20, 20, 80, 25);
            fromDateChooser.setBounds(100, 20, 130, 25);

            toLabel.setBounds(250, 20, 60, 25);
            toDateChooser.setBounds(310, 20, 130, 25);

            radioPanel.setBounds(460, 18, 260, 30);
            radioPanel.add(pendingRadio);
            radioPanel.add(completeRadio);
            radioPanel.add(bothRadio);

            okButton.setBounds(740, 18, 80, 30);
            printButton.setBounds(830, 18, 80, 30);
           

            add(fromLabel);
            add(fromDateChooser);
            add(toLabel);
            add(toDateChooser);
            add(radioPanel);
            add(okButton);
            add(printButton);
        }

        public void addListeners() {
Component dateEditor=fromDateChooser.getDateEditor().getUiComponent();
dateEditor.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c) && c!='-' && c!='/')
{
ev.consume();
}
}
});
dateEditor=toDateChooser.getDateEditor().getUiComponent();
dateEditor.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c) && c!='-' && c!='/')
{
ev.consume();
}
}
});
okButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    try
    {
    //  topFilterPanel.fromDateChooser.getDate(),topFilterPanel.toDateChooser.getDate()
    TestReportUI.this.testReportModel.fetchDataInTable(topFilterPanel.fromDateChooser.getDate(),topFilterPanel.toDateChooser.getDate(),TestReportUI.this.mode);
    }catch(BLException blException)
    {
    
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(TestReportUI.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestReportUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
    }
    }
});

// pendingRadio, completeRadio, bothRadio;
 pendingRadio.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
TestReportUI.this.mode="pending";
    }
 });

 completeRadio.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
TestReportUI.this.mode="complete";
    }
 });
 bothRadio.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
TestReportUI.this.mode="both";
    }
 });
}
    }

    // --- TABLE AND SEARCH PANEL ---
    class TableDataPanel extends JPanel 
    {
        private JPanel searchHeaderPanel;
        private JTable reportTable;
        private JScrollPane scrollPane;
        
        // Search Fields
        private JTextField searchLabNo, searchPatient, searchDoctor, searchMobile, searchTestName;

        TableDataPanel()
        {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent()
        {
            searchHeaderPanel = new JPanel();
            
            searchLabNo = new JTextField();
            searchPatient = new JTextField();
            searchDoctor = new JTextField();
            searchMobile = new JTextField();
            searchTestName = new JTextField();

            
           reportTable = new JTable(TestReportUI.this.testReportModel);
            reportTable.setRowHeight(25);
            reportTable.getTableHeader().setBackground(new Color(210, 210, 218));
            reportTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            
            scrollPane = new JScrollPane(reportTable);
            scrollPane.getViewport().setBackground(Color.WHITE);
        }

        public void setAppearence()
        {
            JTableHeader tableHeader=reportTable.getTableHeader();
            tableHeader.setFont(new Font("sans-serif",Font.BOLD,15));
            reportTable.getTableHeader().setResizingAllowed(false);
            reportTable.getTableHeader().setReorderingAllowed(false);

            DefaultTableCellRenderer headerRenderer=(DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(JLabel.LEFT);
            Border originalBorder=UIManager.getBorder("TableHeader.cellBorder");
            // if(originalBorder==null)
            // {
            //     originalBorder=BorderFactory.createLineBorder(Color.GRAY);
            // }
             Border paddingBorder=BorderFactory.createEmptyBorder(0,20,0,0);
            headerRenderer.setBorder(paddingBorder);
            reportTable.setFont(new Font("sans-serif",Font.PLAIN,14));
            reportTable.setRowHeight(25);
            reportTable.getColumnModel().getColumn(0).setPreferredWidth(80);
            reportTable.getColumnModel().getColumn(1).setPreferredWidth(80);
            reportTable.getColumnModel().getColumn(2).setPreferredWidth(380);
            reportTable.getColumnModel().getColumn(3).setPreferredWidth(200);
            reportTable.getColumnModel().getColumn(4).setPreferredWidth(80);
            reportTable.getColumnModel().getColumn(5).setPreferredWidth(30);
            reportTable.getColumnModel().getColumn(6).setPreferredWidth(37);
            reportTable.getColumnModel().getColumn(7).setPreferredWidth(37);
            reportTable.getColumnModel().getColumn(8).setPreferredWidth(1);
            reportTable.getColumnModel().getColumn(9).setPreferredWidth(1);
            reportTable.getColumnModel().getColumn(10).setPreferredWidth(1);

            setLayout(new BorderLayout(0, 5));
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Building the custom search header row (like Digit24)
            searchHeaderPanel.setLayout(new GridLayout(2, 5, 10, 2));
            
            // Labels
            searchHeaderPanel.add(new JLabel("Search Lab No.", SwingConstants.CENTER));
            searchHeaderPanel.add(new JLabel("Patient Name", SwingConstants.CENTER));
            searchHeaderPanel.add(new JLabel("Doctor Name", SwingConstants.CENTER));
            searchHeaderPanel.add(new JLabel("Mobile No.", SwingConstants.CENTER));
            searchHeaderPanel.add(new JLabel("Test Name", SwingConstants.CENTER));
            
            // TextFields
            searchHeaderPanel.add(searchLabNo);
            searchHeaderPanel.add(searchPatient);
            searchHeaderPanel.add(searchDoctor);
            searchHeaderPanel.add(searchMobile);
            searchHeaderPanel.add(searchTestName);

            add(searchHeaderPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }

        public void addListeners() {
            reportTable.addMouseListener(new MouseAdapter(){
                public void mouseClicked(MouseEvent ev)
                {
                    try
                {
                     int row=reportTable.rowAtPoint(ev.getPoint());
                     int column=reportTable.columnAtPoint(ev.getPoint());
                     if(column==8)
                     {
                        PatientEntry p=TestReportUI.this.testReportModel.getPatientAt(row);
                    TestReportUI.this.listener.onTestReportTableClicked(p.getLabNo());
                     }
                }catch(BLException blException)
                {
                    JOptionPane.showMessageDialog(TestReportUI.this,blException.getMessage());
                }

                }
            });
        }
    }

    // --- HEADER PANEL (Keep as it is, fixed close button) ---
    class HeaderPanel extends JPanel
    {
        private JPanel datePanel;
        private JButton closeButton;
        private JLabel testReportLabel;
        private JPanel rightPanel;

        HeaderPanel()
        {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent()
        {
            datePanel = new JPanel();
            closeButton = new JButton("Close");
            rightPanel = new JPanel();
            testReportLabel = new JLabel("  TEST REPORTS");
        }

        public void setAppearence()
        {
   datePanel.setLayout(null);
            datePanel.setBackground(new Color(30, 30, 70));
            setBackground(new Color(30, 30, 70));
            setLayout(new GridLayout(1, 3));
            rightPanel.setLayout(null);
            closeButton.setBounds(10, 15, 80, 20);
            rightPanel.add(closeButton);
            rightPanel.setBackground(new Color(30, 30, 70));

            testReportLabel.setForeground(Color.WHITE);
            testReportLabel.setFont(new Font("Verdana", Font.BOLD, 18));

            add(testReportLabel);
            add(datePanel);
            add(rightPanel);
            setLocation(0, 0);
        }

        public void addListeners()
        {
            closeButton.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    // BUG FIX: Isko 'dashboardUI' par bhejna hai, na ki wapas 'testReportUI' par
                    CardLayout cardLayout = (CardLayout) mainPanel.getLayout();
                    cardLayout.show(TestReportUI.this.mainPanel, "dashboardUI"); 
                }
            });
        }
    }
}