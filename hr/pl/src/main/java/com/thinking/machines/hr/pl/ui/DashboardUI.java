package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.pl.util.*;
import java.awt.*;
import java.text.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;
import javax.swing.border.*;
public class DashboardUI extends JPanel
{
private HeaderPanel headerPanel;
private ReportDetailsPanel reportDetailsPanel;
private TestReportModel pendingTestReportModel;
private TestReportModel completeTestReportModel;
private TestReportEntryUIListener listener;
public DashboardUI() throws BLException
{
initComponent();
setAppearence();
addListener();
}
public void initComponent() throws BLException
{
    headerPanel=new HeaderPanel();
    pendingTestReportModel=new TestReportModel(headerPanel.dateChooser.getDate(),headerPanel.dateChooser.getDate());
    pendingTestReportModel.fetchDataInTable(headerPanel.dateChooser.getDate(),headerPanel.dateChooser.getDate(),"pending");
completeTestReportModel=new TestReportModel(headerPanel.dateChooser.getDate(),headerPanel.dateChooser.getDate());
completeTestReportModel.fetchDataInTable(headerPanel.dateChooser.getDate(),headerPanel.dateChooser.getDate(),"complete");
reportDetailsPanel=new ReportDetailsPanel();
reportDetailsPanel.updateStatus();

//centerPanel=new CenterPanel();

}
public void setAppearence()
{
setBackground(new Color(230,240,250));
setForeground(new Color(230,240,250));
Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
setLayout(new BorderLayout());
headerPanel.setPreferredSize(new Dimension(d.width-200,50));
reportDetailsPanel.setPreferredSize(new Dimension(d.width-200,d.height-50));
add(headerPanel,BorderLayout.NORTH);
add(reportDetailsPanel,BorderLayout.CENTER);
setSize(d.width-200,d.height-27);
setLocation(0,0);
}

public void setListener(TestReportEntryUIListener listener)
{
    this.listener=listener;
}
public void addListener()
{}
class HeaderPanel extends JPanel
{
private JDateChooser dateChooser;
private JLabel dashboardLabel;
//yaha date ke liye koi veriable aayega
private JPanel rightPanel;
private JPanel datePanel;
private JButton okButton;
JLabel dateLabel;
HeaderPanel()
{
initComponent();
setAppearence();
addListener();
}
public void initComponent()
{
okButton=new JButton("OK");
dateLabel=new JLabel("Date");
datePanel=new JPanel();
dateChooser=new JDateChooser();

rightPanel=new JPanel();
dashboardLabel=new JLabel("  DASHBOARD");
//yaha date veriable ka object banega
}
public void setAppearence()
{
dateLabel.setForeground(Color.WHITE);
dateChooser.setDateFormatString("dd-MM-yyyy");//date formating
dateChooser.setDate(new Date());
datePanel.setLayout(null);
dateLabel.setBounds(10,15,50,20);
dateChooser.setBounds(70-20,15,150,20);
okButton.setBounds(180+50-20,15,60,20);
datePanel.setBackground(new Color(30,30,70));
datePanel.add(dateLabel);
datePanel.add(dateChooser);
datePanel.add(okButton);
setBackground(new Color(30, 30, 70));
setLayout(new GridLayout(1,3));
rightPanel.setLayout(null);
rightPanel.setBackground(new Color(30, 30, 70));

dashboardLabel.setForeground(Color.WHITE);
dashboardLabel.setFont(new Font("Verdana",Font.BOLD,18));

add(dashboardLabel);
add(datePanel);
add(rightPanel);
setLocation(0,0);
}
public void addListener()
{
    okButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            try
            {
                 DashboardUI.this.pendingTestReportModel.fetchDataInTable(headerPanel.dateChooser.getDate(),headerPanel.dateChooser.getDate(),"pending"); 
                 DashboardUI.this.completeTestReportModel.fetchDataInTable(headerPanel.dateChooser.getDate(),headerPanel.dateChooser.getDate(),"complete");
                 DashboardUI.this.reportDetailsPanel.updateStatus();
            }catch(BLException blException)
            {
                blException.printStackTrace();
                JOptionPane.showMessageDialog(DashboardUI.this,blException.getMessage());
            }
        }
    });
Component dateEditor=dateChooser.getDateEditor().getUiComponent();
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
}
}

/*class CenterPanel extends JPanel
{
private ReportDetailsPanel reportDetailsPanel;
CenterPanel()
{
initComponent();
setAppearence();
addListener();
}
public void initComponent()
{
reportDetailsPanel=new ReportDetailsPanel();
}
public void setAppearence()
{
//done done
setLayout(null);
reportDetailsPanel.setBounds(
add(reportDetailsPanel);
}
public void addListener()
{}
}*/
class ReportDetailsPanel extends JPanel
{
private JTable pendingReportsTable;
private JTable completeReportsTable;
private JScrollPane pendingScrollPane;
private JScrollPane completeScrollPane;
private JLabel pendingReportsLabel;
private JLabel completeReportsLabel;

private JPanel topCardsPanel;
private JLabel topCardPendingReportsLabel;
private JLabel topCardCompleteReportsLabel;
private JLabel topCardTotalReportsLabel;
private JLabel topCardTotalCollectionLabel;
ReportDetailsPanel()
{
initComponent();
setAppearence();
addListener();
}
//helper class
public void updateStatus()
{
    int pendingReportCount=DashboardUI.this.pendingTestReportModel.getRowCount();
    int completeReportCount=DashboardUI.this.completeTestReportModel.getRowCount();
    int totalReportCount=pendingReportCount+completeReportCount;

     topCardPendingReportsLabel.setText(String.valueOf(pendingReportCount));
      topCardTotalReportsLabel.setText(String.valueOf(totalReportCount));
 topCardCompleteReportsLabel.setText(String.valueOf(completeReportCount));

// topCardTotalCollectionLabel.setText(String.valueOf(totalReportCount));

}
public JPanel getTopCardPanel(JLabel mainDetailLabel,String title)
{
JLabel label=new JLabel(title);
label.setForeground(new Color(30,30,70));
JPanel topCardPanel=new JPanel();
topCardPanel.setLayout(new BorderLayout());
mainDetailLabel.setForeground(new Color(30,30,70));
mainDetailLabel.setHorizontalAlignment(SwingConstants.CENTER);
label.setHorizontalAlignment(SwingConstants.CENTER);
mainDetailLabel.setFont(new Font("Verdana",Font.BOLD,34));
label.setFont(new Font("Verdana",Font.PLAIN,14));

topCardPanel.setBackground(new Color(210, 210, 218));
topCardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
topCardPanel.add(mainDetailLabel,BorderLayout.CENTER);
topCardPanel.add(label,BorderLayout.SOUTH);
return topCardPanel;
}
public void initComponent()
{

setBackground(new Color(230,240,250));
setForeground(new Color(230,240,250));


topCardPendingReportsLabel=new JLabel("0");
topCardCompleteReportsLabel=new JLabel("0");
topCardTotalReportsLabel=new JLabel("0");;
topCardTotalCollectionLabel=new JLabel("0");
topCardsPanel=new JPanel();

pendingReportsLabel=new JLabel("Pending Reports");
completeReportsLabel=new JLabel("Complete Reports");
pendingReportsTable=new JTable(DashboardUI.this.pendingTestReportModel);// yaha pending reports ka data fetch krke rakha jayega backnd se
completeReportsTable=new JTable(DashboardUI.this.completeTestReportModel);// yaha complere reports ka data fetch krke rakhan jayga backend se
pendingScrollPane=new JScrollPane(pendingReportsTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
completeScrollPane=new JScrollPane(completeReportsTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);




    




            JTableHeader tableHeader=pendingReportsTable.getTableHeader();
            tableHeader.setFont(new Font("sans-serif",Font.BOLD,15));
            pendingReportsTable.getTableHeader().setResizingAllowed(false);
            pendingReportsTable.getTableHeader().setReorderingAllowed(false);

            DefaultTableCellRenderer headerRenderer=(DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(JLabel.LEFT);
            Border originalBorder=UIManager.getBorder("TableHeader.cellBorder");
            // if(originalBorder==null)
            // {
            //     originalBorder=BorderFactory.createLineBorder(Color.GRAY);
            // }
             Border paddingBorder=BorderFactory.createEmptyBorder(0,20,0,0);
            headerRenderer.setBorder(paddingBorder);
            pendingReportsTable.setFont(new Font("sans-serif",Font.PLAIN,14));
            pendingReportsTable.setRowHeight(25);
            pendingReportsTable.getColumnModel().getColumn(0).setPreferredWidth(70);
            pendingReportsTable.getColumnModel().getColumn(1).setPreferredWidth(70);
            pendingReportsTable.getColumnModel().getColumn(2).setPreferredWidth(350);
            pendingReportsTable.getColumnModel().getColumn(3).setPreferredWidth(180);
            pendingReportsTable.getColumnModel().getColumn(4).setPreferredWidth(80);
            pendingReportsTable.getColumnModel().getColumn(5).setPreferredWidth(30);
            pendingReportsTable.getColumnModel().getColumn(6).setPreferredWidth(37);
            pendingReportsTable.getColumnModel().getColumn(7).setPreferredWidth(37);
            pendingReportsTable.getColumnModel().getColumn(8).setPreferredWidth(1);
            pendingReportsTable.getColumnModel().getColumn(9).setPreferredWidth(1);
            pendingReportsTable.getColumnModel().getColumn(10).setPreferredWidth(1);








            tableHeader=completeReportsTable.getTableHeader();
            tableHeader.setFont(new Font("sans-serif",Font.BOLD,15));
            completeReportsTable.getTableHeader().setResizingAllowed(false);
            completeReportsTable.getTableHeader().setReorderingAllowed(false);

             headerRenderer=(DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(JLabel.LEFT);
             originalBorder=UIManager.getBorder("TableHeader.cellBorder");
            // if(originalBorder==null)
            // {
            //     originalBorder=BorderFactory.createLineBorder(Color.GRAY);
            // }
              paddingBorder=BorderFactory.createEmptyBorder(0,20,0,0);
            headerRenderer.setBorder(paddingBorder);
            completeReportsTable.setFont(new Font("sans-serif",Font.PLAIN,14));
            completeReportsTable.setRowHeight(25);
            completeReportsTable.getColumnModel().getColumn(0).setPreferredWidth(70);
            completeReportsTable.getColumnModel().getColumn(1).setPreferredWidth(70);
            completeReportsTable.getColumnModel().getColumn(2).setPreferredWidth(350);
            completeReportsTable.getColumnModel().getColumn(3).setPreferredWidth(180);
            completeReportsTable.getColumnModel().getColumn(4).setPreferredWidth(80);
            completeReportsTable.getColumnModel().getColumn(5).setPreferredWidth(30);
            completeReportsTable.getColumnModel().getColumn(6).setPreferredWidth(37);
            completeReportsTable.getColumnModel().getColumn(7).setPreferredWidth(37);
            completeReportsTable.getColumnModel().getColumn(8).setPreferredWidth(1);
            completeReportsTable.getColumnModel().getColumn(9).setPreferredWidth(1);
            completeReportsTable.getColumnModel().getColumn(10).setPreferredWidth(1);




//details label
//totalReportsLabel=new JLabel("0");
//pendingReportsLabel=new JLabel("0");
//completeReportsLabel=new JLabel("0");
//sampleCollectLabel=new JLabel("0");
}
public void setAppearence()
{
topCardsPanel.setLayout(new GridLayout(1,4,15,0));
topCardsPanel.add(getTopCardPanel(topCardTotalReportsLabel,"Total Reports"));
topCardsPanel.add(getTopCardPanel(topCardPendingReportsLabel,"Pending Reports"));
topCardsPanel.add(getTopCardPanel(topCardCompleteReportsLabel,"Complete Reports"));
topCardsPanel.add(getTopCardPanel(topCardTotalCollectionLabel,"Collected Reports"));

//totalReportsPanel.setLayout(new GridLayout(3,1))
//totalReportsPanel.add(new JLabel(" "));
//totalReportsPanel.add(totalReportsLabel);
//totalReportsPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
//totalReportsPanel.setSize(
//totalReportsPanel.add(new JLabel("Total Reports"));
//done done



completeScrollPane.getViewport().setBackground(new Color(250, 248, 230));
pendingScrollPane.getViewport().setBackground(new Color(250,248,230));
Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
setLayout(null);


completeReportsLabel.setOpaque(true);
completeReportsLabel.setForeground(Color.WHITE);
completeReportsLabel.setBackground(new Color(30, 30, 70));
completeReportsLabel.setFont(new Font("Verdana",Font.PLAIN,14));
completeReportsLabel.setHorizontalAlignment(SwingConstants.CENTER);

pendingReportsLabel.setOpaque(true);
pendingReportsLabel.setForeground(Color.WHITE);
pendingReportsLabel.setBackground(new Color(30,30,70));
pendingReportsLabel.setHorizontalAlignment(SwingConstants.CENTER);

pendingReportsLabel.setFont(new Font("Verdana",Font.PLAIN,14));


topCardsPanel.setBackground(new Color(230,240,250));
//setForeground(new Color(230,240,250));

UIResolutionFixer.setResponsiveBounds(topCardsPanel,20,7,d.width,160+20);

UIResolutionFixer.setResponsiveBounds(completeReportsLabel,20,215-27-4-10-2+20,d.width,22+5);
UIResolutionFixer.setResponsiveBounds(pendingScrollPane,20,215-3-9-2-2+23+2,d.width,182+9+20+20);
UIResolutionFixer.setResponsiveBounds(pendingReportsLabel,20,390+5-2-2+1+43+17+5,d.width,22+5);
UIResolutionFixer.setResponsiveBounds(completeScrollPane,20,430-15+3+46+19+5,d.width,182+9+20+15+5);
// pendingReportsLabel.setBounds(20,215-27-4-10-2,d.width-300,22);
// pendingScrollPane.setBounds(20,215-3-9-2-2,d.width-300,182+9);
// completeReportsLabel.setBounds(20,390+5-2-2+1,d.width-300,22);
// completeScrollPane.setBounds(20,430-15+3,d.width-300,182+9);

add(topCardsPanel);
add(pendingScrollPane);
add(completeReportsLabel);
add(completeScrollPane);
add(pendingReportsLabel);
}
public void addListener()
{
    pendingReportsTable.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent ev)
        {
            try
            {
                int row=pendingReportsTable.rowAtPoint(ev.getPoint());
                int column=pendingReportsTable.columnAtPoint(ev.getPoint());
                if(column==8)
                {
                        PatientEntry p=DashboardUI.this.pendingTestReportModel.getPatientAt(row);
                    DashboardUI.this.listener.onTestReportTableClicked(p.getLabNo());
                }
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(DashboardUI.this,blException.getMessage());
            }
        }
    });
    completeReportsTable.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent ev)
        {
            try
            {
                int row=completeReportsTable.rowAtPoint(ev.getPoint());
                int column=completeReportsTable.columnAtPoint(ev.getPoint());
                if(column==8)
                {
                        PatientEntry p=DashboardUI.this.completeTestReportModel.getPatientAt(row);
                    DashboardUI.this.listener.onTestReportTableClicked(p.getLabNo());
                }
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(DashboardUI.this,blException.getMessage());
            }
        }
    });
    
    
}
}
}