package com.thinking.machines.hr.pl.ui;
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

public class TestMasterListDialog extends JDialog {

    private JTable table;
    private JButton clearButton;
    private JLabel testNameLabel;
    private JTextField testNameField;
    private DefaultTableModel tableModel;
    private TestMasterManager testMasterManager;
    private TestMasterListModel testMasterListModel;
    private JScrollPane scrollPane;
    private TestSelectionListener testSelectionListener;
    private ImageIcon clearImage=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/clear.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));
    private JLabel searchNotFoundLabel;
    public TestMasterListDialog(Frame parent)throws BLException {
        super(parent, "Test Master LIST", true);

Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
        setSize(d.width-200, d.height-200);
        setResizable(false);

        setLocation(190,30+10+10-5);
        setLayout(new BorderLayout());
        initComponents();
        addListeners();
    }
public void setTestSelectionListener(TestSelectionListener listener)
{
this.testSelectionListener=listener;
}
    private void initComponents()throws BLException {
 clearButton=new JButton(clearImage);
 clearButton.setBorderPainted(false);
JPanel centerPanel=new JPanel();
searchNotFoundLabel=new JLabel();
searchNotFoundLabel.setForeground(Color.RED);
searchNotFoundLabel.setBackground(Color.white);
centerPanel.setLayout(new BorderLayout());

JPanel headerPanel=new JPanel();
headerPanel.setPreferredSize(new Dimension(400,50));
headerPanel.setBackground(new Color(30,30,70));
headerPanel.setOpaque(true);
JLabel headingLabel=new JLabel("TEST MASTER LIST");
headingLabel.setForeground(Color.WHITE);
headingLabel.setFont(new Font("Verdana",Font.BOLD,18));
headerPanel.setLayout(null);
headingLabel.setBounds(20,10,500,25);
headerPanel.add(headingLabel);

JPanel searchPanel=new JPanel();
searchPanel.setLayout(null);
testNameLabel=new JLabel("Search Test Name");
testNameLabel.setForeground(Color.BLACK);
testNameLabel.setBounds(10,5,120,22);

testNameField=new JTextField();
testNameField.setFont(new Font("Verdana",Font.PLAIN,14));
testNameField.setBounds(130-5,5,300,22);
clearButton.setBounds(140+300-10,5,22,22);
searchNotFoundLabel.setBounds(140+300+10+5+10,5,70,22);
searchPanel.add(testNameLabel);
searchPanel.add(testNameField);
searchPanel.add(clearButton);
searchPanel.add(searchNotFoundLabel);


centerPanel.setPreferredSize(new Dimension(400,80));
centerPanel.add(headerPanel,BorderLayout.NORTH);
centerPanel.add(searchPanel,BorderLayout.CENTER);
        // --- 2. Table and Data Model ---
        testMasterListModel=new TestMasterListModel();
        table = new JTable(testMasterListModel);
        table.setRowHeight(40);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        scrollPane = new JScrollPane(table);
        
        // Pehli baar table banne par design set kiya
        applyTableFormatting();

        add(centerPanel, BorderLayout.NORTH);
        add(scrollPane,BorderLayout.CENTER);
        // --- 3. Click Listener ---
        
    } // initComponents YAHAN KHATAM HUA
    public void searchTestName()
    {
        searchNotFoundLabel.setText("");
        String testName=testNameField.getText().trim();
        if(testName.length()==0) return;
        int rowIndex=0;
        try
    {
        rowIndex=testMasterListModel.getIndexOfTestName(testName);
    }catch(BLException blException)
    {
        searchNotFoundLabel.setText("Not Found");
    }
    table.setRowSelectionInterval(rowIndex,rowIndex);
    Rectangle rectangle=table.getCellRect(rowIndex,0,true);
    table.scrollRectToVisible(rectangle);
    }
public void addListeners()
{
    table.getSelectionModel().addListSelectionListener(new ListSelectionListener(){
        public void valueChanged(ListSelectionEvent ev)
        {

        }
    });
clearButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    searchNotFoundLabel.setText("");
    testNameField.setText("");
    testNameField.requestFocus();
}
});
    table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                
                if (row >= 0) {
                    String testMasterName = testMasterListModel.getValueAt(row, 2).toString();

                    // Agar Show (index 6) par click hua
                    if (col == 6) {
                        int testId=0;
            try
            {
            testId=TestMasterListDialog.this.testMasterListModel.getTestIdOf(row);
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(TestMasterListDialog.this,blException.getMessage());
            }
            if(TestMasterListDialog.this.testSelectionListener!=null)
            {
                TestMasterListDialog.this.testSelectionListener.onTestSelected(testId);
            }
            dispose();
                    } 
                    // Agar Delete (index 7) par click hua
                    else if (col == 7) {
                        int result = JOptionPane.showConfirmDialog(TestMasterListDialog.this,
                                "Are you sure you, want to delete : "+ testMasterName, "Confirm", JOptionPane.YES_NO_OPTION);
                        if (result == JOptionPane.YES_OPTION) {
                            try {
                                // Row delete ki
                                testMasterListModel.delete(row);
                                
                                // Yahan shayad aapke model mein ye custom method hoga
                                // testMasterListModel.setFireTableRowsDeleted(row,row);
                                
                                // MAGIC: Delete hone ke baad table ka design wapas lock kar diya
                                applyTableFormatting();
                                
                            } catch(BLException blException) {
                                if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestMasterListDialog.this, blException.getGenericException());
                                if(blException.hasExceptions()) {
                                    java.util.List<String> properties = blException.getExceptions();
                                    properties.forEach((property) -> {
                                        JOptionPane.showMessageDialog(TestMasterListDialog.this, blException.getException(property));
                                    });
                                }
                                blException.printStackTrace();
                            }
                        }
                    }
                }
            }
        });

        testNameField.getDocument().addDocumentListener(new DocumentListener(){
public void changedUpdate(DocumentEvent ev)
{
searchTestName();
}
public void removeUpdate(DocumentEvent ev)
{
    searchTestName();
}
public void insertUpdate(DocumentEvent ev)
{
    searchTestName();
}

        });
}
    // Ye method initComponents ke BAHAR hona chahiye
    public void applyTableFormatting()
     {
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        
        // Agar table mein columns hain tabhi apply kare (Safe check)
        if(table.getColumnCount() > 7) {
            table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
            table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
            table.setFont(new Font("Verdana",Font.PLAIN,16));
            table.getColumnModel().getColumn(0).setPreferredWidth(50); // S.No
            table.getColumnModel().getColumn(6).setPreferredWidth(60); // Show Icon column
            table.getColumnModel().getColumn(7).setPreferredWidth(60); //  Icon column
            table.getColumnModel().getColumn(1).setPreferredWidth(180);
            table.getColumnModel().getColumn(2).setPreferredWidth(220);
            table.getColumnModel().getColumn(3).setPreferredWidth(180);
        }
    }
}