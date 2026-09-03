package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.notifications.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;
import javax.swing.border.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.math.*;
public class TestPackageUI extends JPanel {
    private JPanel mainPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;
   private TestPackageDetailsModel testPackageDetailsModel;
   private TestPackageListModel testPackageListModel;
   private TestPackage testPackage;
   private LeftPanel leftPanel;
   private RightPanel rightPanel;
private TestMasterListModel testMasterListModel;
    public TestPackageUI(JPanel mainPanel) throws BLException{
        this.mainPanel = mainPanel;
            initComponent();
        setAppearence();
        addListeners();
    }

    public void initComponent()throws BLException {
        testPackageListModel=new TestPackageListModel();
        testPackageDetailsModel=new TestPackageDetailsModel();
                leftPanel=new LeftPanel();
                rightPanel=new RightPanel();
    
        headerPanel = new HeaderPanel();
        centerPanel = new CenterPanel();
        testMasterListModel=new TestMasterListModel();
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
    // HEADER PANEL (Green Header)
    // ==========================================
    class HeaderPanel extends JPanel {
        private JPanel rightPanel;
        private JButton closeButton;
        private JLabel packageMasterLabel;

        HeaderPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            closeButton = new JButton("Close");
            rightPanel = new JPanel();
            packageMasterLabel = new JLabel("  PACKAGE MASTER");
        }

        public void setAppearence() {
            // Image ke hisaab se Green background
            setBackground(new Color(30, 30, 70)); 
            setLayout(new BorderLayout());
            
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30,30,70));
            closeButton.setPreferredSize(new Dimension(80, 25));
            closeButton.setBounds(10+10+10+5+5+3,15,80,20);
            rightPanel.add(closeButton);

            packageMasterLabel.setForeground(Color.WHITE);
            packageMasterLabel.setFont(new Font("Verdana", Font.BOLD, 18));
               rightPanel.setPreferredSize(new Dimension(500,50));
            add(packageMasterLabel, BorderLayout.WEST);
            add(rightPanel, BorderLayout.EAST);
        }

        public void addListeners() {
            closeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    CardLayout cardLayout = (CardLayout) mainPanel.getLayout();
                    cardLayout.show(TestPackageUI.this.mainPanel, "dashboardUI");
                }
            });
        }
    }

    // ==========================================
    // CENTER PANEL (2 Hisson mein baanta hua)
    // ==========================================
    class CenterPanel extends JPanel {
        CenterPanel()throws BLException{
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent()throws BLException {
        
        }

        public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // PathoSync bg
            // Screen ko aade-aade (50-50) do hisson mein baant diya
            setLayout(new GridLayout(1, 2, 10, 0)); 
            setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            add(TestPackageUI.this.leftPanel);
            add(TestPackageUI.this.rightPanel);
        }

        public void addListeners() {}
    }

    // ==========================================
    // LEFT PANEL (Naya Package Banane ka Form)
    // ==========================================
    class LeftPanel extends JPanel {
        private JLabel packageNameLabel, costLabel, testNameLabel;
        private JTextField packageNameField, costField;
        private JComboBox testNameCombo;
        private JButton addBtn, saveBtn, deleteBtn,clearBtn;
        private JLabel upTestLabel, downTestLabel;
        private JTable packageDetailsTable;
        private JCheckBox isActiveCheckBox;
        private JScrollPane scrollPane;
        private boolean updateMode;

        private TestMasterManager testMasterManager;

        LeftPanel()throws BLException { 
            testMasterManager=TestMasterManagerImpl.getTestMasterManager();
            initComponent();
            setAppearence();
            addListeners();
            
        }

        public void initComponent() {
            packageNameLabel = new JLabel("Package Name");
            costLabel = new JLabel("Cost");
            testNameLabel = new JLabel("Test Name");
            updateMode=false;
            packageNameField = new JTextField();
            packageNameField.setBackground(new Color(200, 255, 200)); // Light green from image
            costField = new JTextField("0.00");

            testNameCombo = new JComboBox();
            fetchTestNameCombo();
            addBtn = new JButton("Add");
            addBtn.setBackground(new Color(30,30,70)); // Purple color from image
            addBtn.setForeground(Color.WHITE);

            isActiveCheckBox=new JCheckBox("Is Active",true);

            saveBtn = new JButton("Save");
            saveBtn.setBackground(new Color(60, 179, 113)); // Green
            saveBtn.setForeground(Color.WHITE);
 
         clearBtn=new JButton("Clear");
         clearBtn.setBackground(Color.GRAY);
         clearBtn.setForeground(Color.WHITE);

            deleteBtn = new JButton("Delete");
            deleteBtn.setBackground(Color.RED);
            deleteBtn.setForeground(Color.WHITE);
               
            upTestLabel = new JLabel("<html><u>Up Test</u></html>");
            downTestLabel = new JLabel("<html><u>Down Test</u></html>");

packageDetailsTable = new JTable(TestPackageUI.this.testPackageDetailsModel);
packageDetailsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
JTableHeader tableHeader=packageDetailsTable.getTableHeader();
tableHeader.setFont(new Font("Arial",Font.BOLD,14));
        DefaultTableCellRenderer headerRenderer=(DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.LEFT);

Border originalBorder=UIManager.getBorder("TableHeader.cellBorder");
if(originalBorder==null)
{
    originalBorder=headerRenderer.getBorder();

}
Border paddingBorder=BorderFactory.createEmptyBorder(0,10,0,0);
headerRenderer.setBorder(BorderFactory.createCompoundBorder(originalBorder,paddingBorder));
            
            
                        packageDetailsTable.getTableHeader().setResizingAllowed(false);
                    
      packageDetailsTable.getTableHeader().setReorderingAllowed(false);
 packageDetailsTable.getTableHeader().getColumnModel().getColumn(1).setHeaderRenderer(headerRenderer);
             packageDetailsTable.getColumnModel().getColumn(2).setPreferredWidth(30);
      packageDetailsTable.getColumnModel().getColumn(1).setPreferredWidth(300);
              packageDetailsTable.getColumnModel().getColumn(0).setPreferredWidth(1);
            packageDetailsTable.setRowHeight(25);
            scrollPane = new JScrollPane(packageDetailsTable);
     
     testMasterManager.setTestMasterAddListener(new TestMasterAddListener(){
    public void onTestMasterAdded()
    {
      fetchTestNameCombo();
    }
});
 }
        // public void removeTestName(int rowIndex)
        // {
        //     TestMasterDetailsModel.removeTestName(rowIndex);
        // }
public void fetchTestNameCombo()
{
    try
    {
java.util.List<TestMaster> testMasterList=testMasterManager.DSGetAll(); 
Collections.sort(testMasterList,new Comparator<TestMaster>(){
    public int compare(TestMaster left,TestMaster right)
    {
        return left.getTestName().toUpperCase().compareTo(right.getTestName().toUpperCase());
    }
});

testNameCombo.removeAllItems();
testMasterList.forEach((testMaster)->{
testNameCombo.addItem(new TestNameItem(testMaster.getTestId(),testMaster.getTestName()));
});
    }catch(BLException blException)
    {
        if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(TestPackageUI.this,blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestPackageUI.this,blException.getGenericException());
    blException.printStackTrace();
   }
}
}
public TestNameItem getTestNameItemByTestName(String testName) throws BLException
{
TestNameItem t;
for(int i=0;i<testNameCombo.getItemCount();i++)
{
t=(TestNameItem)testNameCombo.getItemAt(i);
if(t.toString().equalsIgnoreCase(testName)) return t;
}
BLException blException =new BLException();
blException.setGenericException("Invalid test Name :"+testName);
throw blException;
}
public boolean addTestNameToPackage()
{
    String testName=testNameCombo.getSelectedItem().toString().trim();
    try
    {
    TestPackageUI.this.testPackageDetailsModel.addTestName(testName);
    }catch(BLException blException)
    {
        if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestPackageUI.this,blException.getGenericException());
        if(blException.hasExceptions())
        {
            java.util.List<String> properties=blException.getExceptions();
            properties.forEach((property)->{
                JOptionPane.showMessageDialog(TestPackageUI.this,blException.getException(property));
            });
        }
        return false;
    }
    return true;
}
public void setAppearence() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createLineBorder(new Color(60, 179, 113), 2));
            
            // MAGIC FIX: Main Layout as BorderLayout
            setLayout(new BorderLayout(5, 5));

            // --- 1. TOP FORM (GridBagLayout) ---
            JPanel topFormPanel = new JPanel(new GridBagLayout());
            topFormPanel.setBackground(Color.WHITE);
            topFormPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
            
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(2, 5, 2, 5);

            // Row 0: Labels (Package Name & Cost)
            gbc.gridy = 0;
            gbc.gridx = 0; gbc.weightx = 0.8; topFormPanel.add(packageNameLabel, gbc);
            gbc.gridx = 1; gbc.weightx = 0.2; topFormPanel.add(costLabel, gbc);

            // Row 1: Fields (Package Name & Cost)
            gbc.gridy = 1;
            gbc.gridx = 0; topFormPanel.add(packageNameField, gbc);
            gbc.gridx = 1; topFormPanel.add(costField, gbc);

            // Row 2: Test Name Label
            gbc.gridy = 2;
            gbc.gridx = 0; gbc.gridwidth = 2; topFormPanel.add(testNameLabel, gbc);

            // Row 3: Test Name Combo & Add Button
            gbc.gridy = 3;
            gbc.gridwidth = 1; // Reset gridwidth
            gbc.gridx = 0; topFormPanel.add(testNameCombo, gbc);
            
            gbc.gridx = 1; 
            gbc.fill = GridBagConstraints.NONE; 
            gbc.anchor = GridBagConstraints.WEST;
            topFormPanel.add(addBtn, gbc);

            // Row 4: Is Active Checkbox
            gbc.gridy = 4;
            gbc.gridx = 0; gbc.gridwidth = 2;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            isActiveCheckBox.setOpaque(false);
            isActiveCheckBox.setBorderPainted(false);
            topFormPanel.add(isActiveCheckBox, gbc);

            add(topFormPanel, BorderLayout.NORTH);

            // --- 2. CENTER: TABLE ---
            JPanel tablePanel = new JPanel(new BorderLayout());
            tablePanel.setBackground(Color.WHITE);
            tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
            tablePanel.add(scrollPane, BorderLayout.CENTER);
            add(tablePanel, BorderLayout.CENTER);

            // --- 3. BOTTOM: BUTTONS ---
            JPanel bottomPanel = new JPanel(new BorderLayout());
            bottomPanel.setBackground(Color.WHITE);
            bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            leftActions.setBackground(Color.WHITE);
            leftActions.add(upTestLabel);
            leftActions.add(downTestLabel);

            JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            rightActions.setBackground(Color.WHITE);
            rightActions.add(saveBtn);
            rightActions.add(clearBtn);
            rightActions.add(deleteBtn);

            bottomPanel.add(leftActions, BorderLayout.WEST);
            bottomPanel.add(rightActions, BorderLayout.EAST);

            add(bottomPanel, BorderLayout.SOUTH);
        }
        public boolean deleteTestPackage()
        {
            try
            {
          String packageName=packageNameField.getText().trim();
          TestPackageUI.this.testPackageListModel.deleteTestPackage(packageName);
            }catch(BLException blException)
            {

        if(blException.hasGenericException())JOptionPane.showMessageDialog(TestPackageUI.this,blException.getGenericException());
        if(blException.hasExceptions())
        {
            java.util.List<String> properties=blException.getExceptions();
            properties.forEach((property)->{JOptionPane.showMessageDialog(TestPackageUI.this,blException.getException(property));});
        }
        blException.printStackTrace();
        return false;
            } 
            return true;
        }
public boolean addTestPackage()
{
    try
    {
    TestPackage testPackage=new TestPackageImpl();
    String packageName=StringConverter.toTitleCase(packageNameField.getText().trim());
    boolean isActive = isActiveCheckBox.isSelected();
    if(packageName.length()==0) 
    {
        JOptionPane.showMessageDialog(TestPackageUI.this,"Package Name Required");
        return false;
    }
    BigDecimal cost=new BigDecimal(costField.getText());
    
    testPackage.setTitle(packageName);
    testPackage.setPackageRate(cost);
    testPackage.setIsActive(isActive);
    TestPackageUI.this.testPackageDetailsModel.addTestPackage(testPackage);
    TestPackageUI.this.testPackageListModel.setFireTableDataChanged();
    }catch(BLException blException)
    {
        if(blException.hasGenericException())JOptionPane.showMessageDialog(TestPackageUI.this,blException.getGenericException());
        if(blException.hasExceptions())
        {
            java.util.List<String> properties=blException.getExceptions();
            properties.forEach((property)->{JOptionPane.showMessageDialog(TestPackageUI.this,blException.getException(property));});
        }
        blException.printStackTrace();
        return false;
    }
return true;
}

public void setInitialMode()
{
    packageNameField.setText("");
    costField.setText("0.00");
    saveBtn.setText("Save");
    TestPackageUI.this.leftPanel.updateMode=false; 
      TestPackageUI.this.testPackageDetailsModel.clearTestPackageDetailsList();
}
    public void showTestPackageDetails() throws BLException
    {
        TestPackage testPackage=TestPackageUI.this.rightPanel.getTestPackage();
            packageNameField.setText(testPackage.getTitle());
        costField.setText(testPackage.getPackageRate().toString());
         isActiveCheckBox.setSelected(testPackage.getIsActive());
    
    updateMode=true;
    saveBtn.setText("Update");
    TestPackageUI.this.testPackageDetailsModel.fetchTestPackageDetailsListByTestPackage(testPackage.getCode());
    }
public boolean updateTestPackage()
{
    String packageName=StringConverter.toTitleCase(packageNameField.getText());
    if(packageName.length()==0) 
    {
        JOptionPane.showMessageDialog(TestPackageUI.this,"Package Name required");
        return false;
    }
BigDecimal cost;
if(costField.getText()=="")   cost =new BigDecimal("0.00");
else cost=new BigDecimal(costField.getText());
boolean isActive=isActiveCheckBox.isSelected();
TestPackage testPackage=TestPackageUI.this.rightPanel.getTestPackage();
testPackage.setTitle(packageName);
testPackage.setPackageRate(cost);
testPackage.setIsActive(isActive);
try
{
    TestPackageUI.this.testPackageDetailsModel.updateTestPackage(testPackage);
}catch(BLException blException)
{
{
        if(blException.hasGenericException())JOptionPane.showMessageDialog(TestPackageUI.this,blException.getGenericException());
        if(blException.hasExceptions())
        {
            java.util.List<String> properties=blException.getExceptions();
            properties.forEach((property)->{JOptionPane.showMessageDialog(TestPackageUI.this,blException.getException(property));});
        }
        blException.printStackTrace();
    
    }
        return false;
    }
return true;
}
        public void addListeners() {
costField.addFocusListener(new FocusAdapter(){
    public void focusGained(FocusEvent ev)
    {
        costField.selectAll();
    }
});
costField.addKeyListener(new KeyAdapter(){
    public void keyTyped(KeyEvent ev)
    {
        char c=ev.getKeyChar();
        if(!Character.isDigit(c))
        {
            ev.consume();
        }
    }
});
addBtn.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        if(addTestNameToPackage())
        {}
    }
});

clearBtn.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    setInitialMode();
    TestPackageUI.this.rightPanel.listTable.clearSelection();
}
});
saveBtn.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
      if(updateMode==false)
      {
        if(addTestPackage())
        {
            JOptionPane.showMessageDialog(TestPackageUI.this,"Package is added");
            setInitialMode();
        }
    }else
    {
          if(updateTestPackage())
          { 
    JOptionPane.showMessageDialog(TestPackageUI.this,"Package is updated");
  setInitialMode(); 
  TestPackageUI.this.rightPanel.listTable.clearSelection();
          }
    }
    }
});
deleteBtn.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        if(deleteTestPackage())
        {
            JOptionPane.showMessageDialog(TestPackageUI.this,"Package is deleted");
            setInitialMode();
        }
    }
});
packageDetailsTable.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
{
int row=packageDetailsTable.rowAtPoint(ev.getPoint());
int column=packageDetailsTable.columnAtPoint(ev.getPoint());
if(column==2)
{   
    try
    {
    String testName=TestPackageUI.this.leftPanel.packageDetailsTable.getValueAt(row,1).toString();
    int testMasterId=TestPackageUI.this.leftPanel.getTestNameItemByTestName(testName).getTestMasterId();
   TestPackageUI.this.testPackageDetailsModel.removeTestName(testMasterId,row);
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(TestPackageUI.this,blException.getGenericException());
    }
}
}
});
upTestLabel.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
{
    int selectedRow=TestPackageUI.this.leftPanel.packageDetailsTable.getSelectedRow();
    if(selectedRow==-1)
    {
        JOptionPane.showMessageDialog(TestPackageUI.this,"Please Select Row Before Move Up");
        return;
    } 
    if(selectedRow>0)
    {
        TestPackageUI.this.testPackageDetailsModel.moveUp(selectedRow);
        TestPackageUI.this.leftPanel.packageDetailsTable.setRowSelectionInterval(selectedRow-1,selectedRow-1);
    }
}
});
        }
    }

    // ==========================================
    // RIGHT PANEL (Packages ki List)
    // ==========================================
    class RightPanel extends JPanel {
        private JLabel headerLabel, searchLabel;
        private JTextField searchField;
        private JTable listTable;
        private JLabel searchNotFoundLabel;
        private JScrollPane scrollPane;
        private ImageIcon clearImage=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/clear.png")).getImage().getScaledInstance(25,25,Image.SCALE_SMOOTH));
        private JButton clearButton;
        RightPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            clearButton=new JButton(clearImage);
            searchNotFoundLabel=new JLabel("");
            searchNotFoundLabel.setForeground(Color.RED);
            searchNotFoundLabel.setFont(new Font("Verdana",Font.BOLD,14));
            headerLabel = new JLabel("TEST PACKAGE LIST", SwingConstants.CENTER);
             headerLabel.setBackground(new Color(30,30,70));
             headerLabel.setOpaque(true);
            headerLabel.setForeground(Color.WHITE);
            headerLabel.setFont(new Font("Verdana", Font.BOLD, 14));

            
            listTable = new JTable(testPackageListModel);
            JTableHeader listTableHeader=listTable.getTableHeader();
            listTableHeader.setFont(new Font("Arial",Font.BOLD,15));
            DefaultTableCellRenderer headerRenderer=(DefaultTableCellRenderer)listTableHeader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(JLabel.LEFT);
            //DONE
           Border originalBorder=UIManager.getBorder("TableHeader.cellBorder");
           if(originalBorder==null)
           {
            originalBorder=headerRenderer.getBorder();
           }        

Border paddingBorder=BorderFactory.createEmptyBorder(0,10,0,0);
headerRenderer.setBorder(BorderFactory.createCompoundBorder(originalBorder,paddingBorder));

            listTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            listTable.getTableHeader().setResizingAllowed(false);
            listTable.setFont(new Font("Sans-serif",Font.PLAIN,16));
            listTable.getTableHeader().setReorderingAllowed(false); 

            listTable.setRowHeight(25);
            listTable.getTableHeader().getColumnModel().getColumn(0).setPreferredWidth(1);
            listTable.getTableHeader().getColumnModel().getColumn(1).setPreferredWidth(400);
            listTable.getTableHeader().getColumnModel().getColumn(2).setPreferredWidth(30);
            // Dummy Data
            DefaultTableCellRenderer centerRenderer=new DefaultTableCellRenderer();
            
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            listTable.getTableHeader().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            scrollPane = new JScrollPane(listTable);

            searchLabel = new JLabel("Search Package Name");
            searchLabel.setFont(new Font("Sans-serif",Font.PLAIN,14));
            searchField = new JTextField();
            searchField.setFont(new Font("Sans-serif",Font.PLAIN,14));
        }

      public void setTestPackage(TestPackage testPackage)
      {
       TestPackageUI.this.testPackage=testPackage;
      }
      public TestPackage getTestPackage()
      {
        return TestPackageUI.this.testPackage;
      }
public void setAppearence() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createLineBorder(new Color(60, 179, 113), 2));
            
            // MAGIC FIX: Main Layout as BorderLayout
            setLayout(new BorderLayout(5, 5));

            // --- 1. TOP HEADER ---
            headerLabel.setPreferredSize(new Dimension(0, 30));
            add(headerLabel, BorderLayout.NORTH);

            // --- 2. CENTER TABLE ---
            JPanel tableContainer = new JPanel(new BorderLayout());
            tableContainer.setBackground(Color.WHITE);
            tableContainer.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            tableContainer.add(scrollPane, BorderLayout.CENTER);
            add(tableContainer, BorderLayout.CENTER);

            // --- 3. BOTTOM SEARCH AREA ---
            JPanel searchContainer = new JPanel(new BorderLayout(5, 5));
            searchContainer.setBackground(Color.WHITE);
            searchContainer.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

            JPanel searchLabelsPanel = new JPanel(new BorderLayout());
            searchLabelsPanel.setBackground(Color.WHITE);
            searchLabelsPanel.add(searchLabel, BorderLayout.WEST);
            searchLabelsPanel.add(searchNotFoundLabel, BorderLayout.EAST);

            searchContainer.add(searchLabelsPanel, BorderLayout.NORTH);
            searchContainer.add(searchField, BorderLayout.CENTER);
            
            // Clear Button size fix
            clearButton.setPreferredSize(new Dimension(30, 30));
            searchContainer.add(clearButton, BorderLayout.EAST);

            add(searchContainer, BorderLayout.SOUTH);
        }
    public void searchPackageName()
    {
     searchNotFoundLabel.setText("");
     String packageName=searchField.getText().trim();
     if(packageName.length()==0) return;
     int rowIndex;
      try
      {
       rowIndex = TestPackageUI.this.testPackageListModel.indexOfPackageName(packageName);
      }catch(BLException blException)
    {
        searchNotFoundLabel.setText("Not Found");
         return;
      } 
      listTable.setRowSelectionInterval(rowIndex,rowIndex);
      Rectangle rectangle=listTable.getCellRect(rowIndex,0,true);
      listTable.scrollRectToVisible(rectangle);
    }
        public void addListeners() {
            listTable.addMouseListener(new MouseAdapter(){
                public void mouseClicked(MouseEvent ev)
                {
                    int row=listTable.rowAtPoint(ev.getPoint());
                }
            });
            listTable.getSelectionModel().addListSelectionListener(new ListSelectionListener(){
                public void valueChanged(ListSelectionEvent ev)
                {
                    int selectedRow=listTable.getSelectedRow();
                 try
                {
                    TestPackage testPackage=TestPackageUI.this.testPackageListModel.getTestPackageAt(selectedRow);
                    RightPanel.this.setTestPackage(testPackage);
                    TestPackageUI.this.leftPanel.setInitialMode();
                    TestPackageUI.this.leftPanel.showTestPackageDetails();
                }catch(BLException blException)
                {
                    TestPackageUI.this.leftPanel.setInitialMode();
                }
                }
            });
            searchField.getDocument().addDocumentListener(new DocumentListener(){
                public void changedUpdate(DocumentEvent ev)
                {
                    searchPackageName();
                }
                public void removeUpdate(DocumentEvent ev)
                {
                    searchPackageName();
                }
                public void insertUpdate(DocumentEvent ev)
                {
                    searchPackageName();
                }
            });
            clearButton.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    searchField.setText("");
                }
            });
        }
    }
class TestNameItem
{
 private int testMasterId;
 private String testMasterName;
 TestNameItem(int testMasterId,String testMasterName)
 {
    this.testMasterId=testMasterId;
    this.testMasterName=testMasterName;
 }
 public int getTestMasterId()
 {
    return this.testMasterId;
 }
 public String toString()
 {
    return testMasterName;
 }
}
}