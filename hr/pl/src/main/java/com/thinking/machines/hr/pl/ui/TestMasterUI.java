package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.pl.notifications.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.math.*;
import java.util.*;
public class TestMasterUI extends JPanel  {
    private TablePanel tablePanel;
    private JPanel mainPanel;
    private  TopActionPanel topActionPanel;
    private HeaderPanel headerPanel;
    private CenterPanel centerPanel;
    private BottomNotesPanel bottomNotesPanel;
    private MainTestInfoPanel mainTestInfoPanel;
    private ParameterInfoPanel parameterInfoPanel;
    private java.util.List<TestGroup> testGroupList;
    private TestMasterModel testMasterModel;
    private TestMasterListDialog testMasterListDialog;
    private TestParameterRangesModel testParameterRangesModel=TestParameterRangesModel.getTestParameterRangesModel();
  private boolean updateMode=false;                                                    
    public TestMasterUI(JPanel mainPanel) throws BLException {
        this.mainPanel = mainPanel;
        
        // 1. SABSE PEHLE MODEL BANAYEIN
        this.testMasterModel = new TestMasterModel();
        
        // 2. PHIR INDEPENDENT PANELS
        this.mainTestInfoPanel = new MainTestInfoPanel();
        this.parameterInfoPanel = new ParameterInfoPanel();
        this.bottomNotesPanel = new BottomNotesPanel();
        
        // 3. AB TABLE BANAYEIN
        this.tablePanel = new TablePanel();
        
        // 4. BAAKI CHEEZEIN
        initComponent(); 
        setAppearence();
        addListeners();
    }
    public void initComponent()throws BLException {
        centerPanel = new CenterPanel();
        headerPanel = new HeaderPanel();
        
    }

    public void setAppearence() throws BLException {
        
         Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLayout(new BorderLayout());
        
        headerPanel.setPreferredSize(new Dimension(d.width - 200, 50));
        
        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
    public void addListeners() {
    }

    // ==========================================
    // HEADER PANEL
    // ==========================================
    class HeaderPanel extends JPanel {
        private JPanel rightPanel;
        private JButton closeButton;
        private JLabel testMasterLabel;

        HeaderPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            closeButton = new JButton("Close");
            rightPanel = new JPanel();
            testMasterLabel = new JLabel("  TEST MASTER");
        }

        public void setAppearence() {
            setBackground(new Color(30, 30, 70));
            setLayout(new BorderLayout());
            rightPanel.setLayout(null);
            rightPanel.setBackground(new Color(30, 30, 70));
            closeButton.setBounds(10, 15, 80, 20);
            rightPanel.add(closeButton);
            rightPanel.setPreferredSize(new Dimension(480-10-2-1, 50));
            testMasterLabel.setForeground(Color.WHITE);
            testMasterLabel.setFont(new Font("Verdana", Font.BOLD, 18));

            add(testMasterLabel, BorderLayout.WEST);
            add(rightPanel, BorderLayout.EAST);
        }

        public void addListeners() {
            closeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    CardLayout cardLayout = (CardLayout) mainPanel.getLayout();
                    cardLayout.show(TestMasterUI.this.mainPanel, "dashboardUI");
                }
            });

        }
    }

    // ==========================================
    // CENTER PANEL (Main Container)
    // ==========================================
    class CenterPanel extends JPanel {
        

        CenterPanel() throws BLException{
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() throws BLException{
                  topActionPanel = new TopActionPanel();
        }
public void setAppearence() {
            setBackground(new Color(230, 240, 250)); // Light Blue PathoSync Background
            setLayout(new BorderLayout(5, 5)); // Gap kam kiya
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Border padding kam ki

            JPanel topWrapper = new JPanel();
            topWrapper.setLayout(new BoxLayout(topWrapper, BoxLayout.Y_AXIS));
            topWrapper.setOpaque(false);
            
            topWrapper.add(topActionPanel);
            topWrapper.add(Box.createVerticalStrut(2)); // 10 ki jagah 2 ka spacing
            topWrapper.add(mainTestInfoPanel);
            topWrapper.add(Box.createVerticalStrut(2)); // 10 ki jagah 2 ka spacing
            topWrapper.add(TestMasterUI.this.parameterInfoPanel);

            add(topWrapper, BorderLayout.NORTH);
            add(TestMasterUI.this.tablePanel , BorderLayout.CENTER);
            add(TestMasterUI.this.bottomNotesPanel, BorderLayout.SOUTH);
        }

        public void addListeners() {}
    }

    // ==========================================`
    // TOP ACTION PANEL (Save, Delete, Clear Buttons)
    // ==========================================
    class TopActionPanel extends JPanel {
        private JButton saveBtn, clearBtn,showListBtn;
  private ImageIcon showListImage=new ImageIcon(this.getClass().getResource("/icons/list_symbol.png"));
        TopActionPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            saveBtn = new JButton("Save");
            clearBtn = new JButton("Clear");
            showListBtn=new JButton(showListImage);
        }
public void setSaveButton()
{
    saveBtn.setText("Save");
}public void setAppearence() {
            setOpaque(false);
            setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0)); // Vertical gap 0 kar diya
            
            saveBtn.setBackground(new Color(30, 80, 150)); saveBtn.setForeground(Color.WHITE);
            clearBtn.setBackground(Color.GRAY); clearBtn.setForeground(Color.WHITE);
            
            // Buttons ki height shrink kardi
            saveBtn.setPreferredSize(new Dimension(100, 25));
            clearBtn.setPreferredSize(new Dimension(100, 25));
            showListBtn.setPreferredSize(new Dimension(25,25)); 

            add(saveBtn);  add(clearBtn); add(showListBtn);
        }

        public void addListeners() {
            saveBtn.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {

        if(updateMode==false)
        {
         if(mainTestInfoPanel.addTestMaster())
         {
            JOptionPane.showMessageDialog(TestMasterUI.this,"Test Master is added");
            mainTestInfoPanel.setInitialMode();
            parameterInfoPanel.setInitialMode();
            bottomNotesPanel.setInitialMode();
            TestMasterUI.this.testMasterModel.clearParametersList();
         }
        }else
        {
            if(mainTestInfoPanel.updateTestMaster())
            {
            JOptionPane.showMessageDialog(TestMasterUI.this,"Test Master is updated");
            mainTestInfoPanel.setInitialMode();
            parameterInfoPanel.setInitialMode();
            bottomNotesPanel.setInitialMode();
            TestMasterUI.this.testMasterModel.clearParametersList();        
             setSaveButton();
             updateMode=false;
            }
        }
    }
});
clearBtn.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
{
    mainTestInfoPanel.setInitialMode();
   parameterInfoPanel.setInitialMode();
    bottomNotesPanel.setInitialMode();
TestMasterUI.this.testMasterModel.clearParametersList();
TestMasterUI.this.topActionPanel.setSaveButton();
updateMode=false;
}
});
showListBtn.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        try
        {
        JFrame parentFrame=(JFrame)SwingUtilities.getWindowAncestor(TestMasterUI.this);
        TestMasterUI.this.testMasterListDialog=new TestMasterListDialog(parentFrame);
        TestMasterUI.this.testMasterListDialog.setTestSelectionListener(new TestSelectionListener(){
            public void onTestSelected(int testId)
            {
                saveBtn.setText("Update");
                TestMasterUI.this.mainTestInfoPanel.showTestMaster(testId);
            }
        });
                      TestMasterUI.this.testMasterListDialog.setVisible(true);
        }catch(BLException blException)
        {
            
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(TestMasterUI.this,blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
        }
    }
});
}
    }


    // ==========================================
    // SECTION 1: MAIN TEST INFO
    // ==========================================
    class MainTestInfoPanel extends JPanel implements TestGroupUpdateListener {
        private JLabel testGroupNameLabel,mainTestNameLabel;
        private JLabel printHeadingNameLabel,shortNameLabel,mrpLabel,costLabel;
        private JComboBox testGroupCombo;
        private TestMaster testMasterToUpdate;
        private JTextField mainTestNameField, printHeadingField, shortNameField, mrpField, costField;
     boolean testMasterEdited=false;
        MainTestInfoPanel() throws BLException{
            TestGroupManager testGroupManager=TestGroupManagerImpl.getTestGroupManager();
            testGroupManager.addTestUpdateListeners(this);
            initComponent();                           
            setAppearence();
            addListeners();
            setInitialMode();
        }
        public void setInitialMode()
        {
        
            mainTestNameField.setText("");
            printHeadingField.setText("");
            shortNameField.setText("");
            mrpField.setText("0.00");
            costField.setText("0.00");
        }

        public void initComponent()throws BLException {

            testGroupNameLabel=new JLabel("Test Group Name");
            testGroupNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
            testGroupNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
            mainTestNameLabel=new JLabel("Main Test Name");
            mainTestNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
            mainTestNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
            printHeadingNameLabel=new JLabel("Print Heading Name");
            printHeadingNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
            printHeadingNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
            shortNameLabel=new JLabel("Short Name");
            shortNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
            shortNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
            mrpLabel=new JLabel("M.R.P");
            mrpLabel.setHorizontalAlignment(SwingConstants.CENTER);
            mrpLabel.setVerticalAlignment(SwingConstants.BOTTOM);
            costLabel=new JLabel("Cost");
            costLabel.setHorizontalAlignment(SwingConstants.CENTER);
            costLabel.setVerticalAlignment(SwingConstants.BOTTOM);           
            
            testGroupCombo = new JComboBox();
            testGroupCombo.setFont(new Font("Verdana",Font.PLAIN,14));
            testGroupCombo.setPrototypeDisplayValue("Inshallah it will fixed");
            TestMasterModel testMasterModel=new TestMasterModel();
 TestMasterUI.this.testGroupList=testMasterModel.getTestGroupList();
            TestMasterUI.this.testGroupList.forEach((testGroup)->{
                this.testGroupCombo.addItem(new TestGroupItem(testGroup.getGroupId(),testGroup.getGroupName()));
            });

            mainTestNameField = new JTextField();
            fixComponentSize(mainTestNameField,200,20);

            mainTestNameField.setFont(new Font("Verdana",Font.PLAIN,14));
            printHeadingField = new JTextField();
            fixComponentSize(printHeadingField,200,20);
            printHeadingField.setFont(new Font("Verdana",Font.PLAIN,14));
            shortNameField = new JTextField();
            fixComponentSize(shortNameField,200,20);
            shortNameField.setFont(new Font("Verdana",Font.PLAIN,14));
            mrpField = new JTextField("0.00");
            fixComponentSize(shortNameField,200,20);

            mrpField.setFont(new Font("Verdana",Font.PLAIN,14));
            fixComponentSize(mrpField,200,20);
            costField = new JTextField("0.00");
            costField.setFont(new Font("Verdana",Font.PLAIN,14));
        }
public void showTestMaster(int testId)
    {
     try
        {
        testMasterToUpdate=TestMasterUI.this.testMasterModel.getTestMasterByTestId(testId);
    int groupId=testMasterToUpdate.getGroupId();
    for(int i=0;i<testGroupCombo.getItemCount();i++)
    {
        TestGroupItem testGroupItem=(TestGroupItem) testGroupCombo.getItemAt(i);
            if(testGroupItem.getGroupId()==groupId)
            {
                testGroupCombo.setSelectedIndex(i);
                break;
            }
    }
      mainTestNameField.setText(testMasterToUpdate.getTestName());
       printHeadingField.setText(testMasterToUpdate.getPrintHeadingName());
       shortNameField.setText(testMasterToUpdate.getShortName());
        mrpField.setText(testMasterToUpdate.getMRP().toString());
        costField.setText(testMasterToUpdate.getCost().toString());
        TestMasterUI.this.bottomNotesPanel.setMethodArea(testMasterToUpdate.getMethod());
        TestMasterUI.this.bottomNotesPanel.setInterpretationArea(testMasterToUpdate.getComments());
     updateMode=true;                         
TestMasterUI.this.testMasterModel.showParametersByTestId(testId);
        }catch(Exception exception)
        {
            JOptionPane.showMessageDialog(TestMasterUI.this,exception.getMessage());
        }
    }
private boolean updateTestMaster()
        {    
            try
            {
        int  testGroupId=0;
        if(testGroupCombo.getSelectedIndex()!=-1)
        {
          TestGroupItem testGroupItem=  (TestGroupItem)testGroupCombo.getSelectedItem();
          testGroupId=testGroupItem.getGroupId();
          }
          String mainTestName="";
            if(mainTestNameField.getText().trim().length()!=0)  mainTestName=StringConverter.toTitleCase(mainTestNameField.getText().trim());
              String printHeading=StringConverter.toTitleCase(printHeadingField.getText());
              String shortName=StringConverter.toTitleCase(shortNameField.getText());
               BigDecimal mrp=new BigDecimal(mrpField.getText());
               BigDecimal cost;
               if(costField.getText().length()==0) cost=new BigDecimal("0");
               else cost=new BigDecimal(costField.getText());
             
             
               String method=TestMasterUI.this.bottomNotesPanel.getMethodArea();
               String comments=TestMasterUI.this.bottomNotesPanel.getInterpretationArea();


               
               testMasterToUpdate.setGroupId(testGroupId);
               testMasterToUpdate.setTestName(mainTestName);
               testMasterToUpdate.setPrintHeadingName(printHeading);
               testMasterToUpdate.setShortName(shortName);
               testMasterToUpdate.setMRP(mrp);
               testMasterToUpdate.setCost(cost);
               testMasterToUpdate.setMethod(method);
               testMasterToUpdate.setComments(comments);
               TestMasterUI.this.testMasterModel.update(testMasterToUpdate);               
            }catch(BLException blException)
            {
                if(blException.hasGenericException())JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
             if(blException.hasExceptions())
            {
                java.util.List<String> properties=blException.getExceptions();
                properties.forEach((property)->{JOptionPane.showMessageDialog(TestMasterUI.this,blException.getException(property));});
            }
            blException.printStackTrace();
            return false;
            }
            return true;
        }
        




    public void onGroupUpdated() 
    {
        try
        {
        this.testGroupCombo.removeAllItems();
       TestMasterModel testMasterModel=new TestMasterModel();
 TestMasterUI.this.testGroupList=testMasterModel.getTestGroupList();
            TestMasterUI.this.testGroupList.forEach((testGroup)->{
                this.testGroupCombo.addItem(new TestGroupItem(testGroup.getGroupId(),testGroup.getGroupName()));
            });
        }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(this,blException.getMessage());
    }
    }
        private boolean addTestMaster()
        {    
            try
            {
        int  testGroupId=0;
        if(testGroupCombo.getSelectedIndex()!=-1)
        {
          TestGroupItem testGroupItem=  (TestGroupItem)testGroupCombo.getSelectedItem();
          testGroupId=testGroupItem.getGroupId();
          }
            String mainTestName=mainTestNameField.getText();
            mainTestName=StringConverter.toTitleCase(mainTestName);
              String printHeading=StringConverter.toTitleCase(printHeadingField.getText());

              String shortName=StringConverter.toTitleCase(shortNameField.getText());
               BigDecimal mrp=new BigDecimal(mrpField.getText());
               BigDecimal cost=new BigDecimal(costField.getText());
             
             
               String method=TestMasterUI.this.bottomNotesPanel.getMethodArea();
               String comments=TestMasterUI.this.bottomNotesPanel.getInterpretationArea();


               TestMaster testMaster=new TestMasterImpl();
               
               testMaster.setGroupId(testGroupId);
               testMaster.setTestName(mainTestName);
               testMaster.setPrintHeadingName(printHeading);
               testMaster.setShortName(shortName);
               testMaster.setMRP(mrp);
               testMaster.setCost(cost);
               testMaster.setMethod(method);
               testMaster.setComments(comments);
         TestMasterUI.this.testMasterModel.add(testMaster);               

            }catch(BLException blException)
            {
                blException.printStackTrace();
                if(blException.hasGenericException())JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
             if(blException.hasExceptions())
            {
                java.util.List<String> properties=blException.getExceptions();
                properties.forEach((property)->{JOptionPane.showMessageDialog(TestMasterUI.this,blException.getException(property));});
             
            }
            return false;
            }
            return true;
        }

        





public void setAppearence() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Main Test Details", TitledBorder.LEFT, TitledBorder.TOP, new Font("Verdana", Font.BOLD, 12), new Color(30,30,70)));
            
            // GridLayout vertical gap reduced to 2
            setLayout(new GridLayout(2, 6, 10, 2)); 

            // Row 1: Labels
            add(testGroupNameLabel); add(mainTestNameLabel);
            add(printHeadingNameLabel); add(shortNameLabel);
            add(mrpLabel); add(costLabel);

            // Row 2: Fields
            add(testGroupCombo); add(mainTestNameField); add(printHeadingField);
            add(shortNameField); add(mrpField); add(costField);

            // STRICT HEIGHT: Taaki ye panel table ka space na khaye
            setPreferredSize(new Dimension(0, 70)); 
        }

        public void addListeners() {
            mrpField.addFocusListener(new FocusAdapter(){
                public void focusGained(FocusEvent ev) {
                    mrpField.selectAll();
                }
            });
            mrpField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c=ev.getKeyChar();
                    if(!Character.isDigit(c)) {
                        ev.consume();
                    }
                }
            }); 
            

//  testGroupNameLabel  
mainTestNameField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        printHeadingField.requestFocus();
    }
});
         printHeadingField.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ev)
            {
       shortNameField.requestFocus();
            }
         });

           shortNameField.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ev)
            {
                mrpField.requestFocus();
            }
           });
           mrpField.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ev)
            {
            costField.requestFocus();
        }
        });
           costField.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ev)
            {
TestMasterUI.this.parameterInfoPanel.paramNameField.requestFocus(); 
            }
           });
     
            costField.addFocusListener(new FocusAdapter(){
                public void focusGained(FocusEvent ev) {
                    costField.selectAll();
                }
            });

            costField.addKeyListener(new KeyAdapter(){
                public void keyTyped(KeyEvent ev) {
                    char c=ev.getKeyChar();
                    if(!Character.isDigit(c)) {
                        ev.consume();
                    }
                }
            });


        }
    }

    // ==========================================
    // SECTION 2: PARAMETER INFO (2 Lines Perfect Layout!)
    // ==========================================
    class ParameterInfoPanel extends JPanel {
        
        // 1. Labels
        private JLabel paramNameLabel, unitLabel, defaultLabel, methodLabel;
        private JLabel  keywordLabel, notesLabel;
        
        // 2. TextFields
        private JTextField paramNameField, unitField, defaultValueField, methodField;
        private JTextField  machineKeywordField;
        private JTextField testNotesField;
        
        // 3. Checkboxes & Button
        private JCheckBox widalCheck, boldCheck, underlineCheck, dlcCheck;
        private JButton addRangesBtn;
        private JButton addParamBtn;
        private JPanel checkPanel;
        private TestParameters testParameterToEdit;
        private TestParameters testParameterToDelete;
private boolean editDone=false;
        ParameterInfoPanel() {
            initComponent();
            setAppearence();
            addListeners();
             setInitialMode();
        }
     public  void setInitialMode()
     {
         paramNameField.setText(""); 
         unitField.setText("");
          defaultValueField.setText("");
           methodField.setText("");
          machineKeywordField.setText("");
         testNotesField.setText("");
         widalCheck.setSelected(false);
         boldCheck.setSelected(false);
          underlineCheck.setSelected(false);
           dlcCheck.setSelected(false);
        testNotesField.setText("");
        addParamBtn.setText("Add Parameter");
     }
        public void initComponent() {
            // Labels Initialize
            paramNameLabel = new JLabel("Parameter Test Name");
            unitLabel = new JLabel("Unit");
            defaultLabel = new JLabel("Default Value");
            methodLabel = new JLabel("Test Method");
            
            keywordLabel = new JLabel("Machine Keyword");
            notesLabel = new JLabel("Test Notes / Comments");

            // TextFields Initialize
            paramNameField = new JTextField(); 
            unitField = new JTextField();
            defaultValueField = new JTextField(); 
            methodField = new JTextField();
            machineKeywordField = new JTextField();
            testNotesField = new JTextField();

            // Checkboxes
            widalCheck = new JCheckBox("Widal Test"); 
            boldCheck = new JCheckBox("Title Bold");
            underlineCheck = new JCheckBox("Underline"); 
            dlcCheck = new JCheckBox("DLC Formula");
            checkPanel = new JPanel();

            // Button
            addRangesBtn=new JButton("Add Ranges");
            addParamBtn = new JButton("Add Parameter");
            addParamBtn.setBackground(new Color(80, 200, 120)); // Green Color
            addParamBtn.setForeground(Color.WHITE);
        }


private void  setEditMode(int rowIndex) throws BLException
{    
     testParameterToEdit=  TestMasterUI.this.testMasterModel.getTestParametersAt(rowIndex);
           // TextFields Initialize
            paramNameField.setText(testParameterToEdit.getParamName());
            unitField.setText(testParameterToEdit.getUnit());
            defaultValueField.setText(testParameterToEdit.getDefaultValue());
            methodField.setText(testParameterToEdit.getTestMethod());
            // normalRangeField.setText(testParameterToEdit.getNormalRange());
            // if(testParameterToEdit.getMinRange()!=null)minRangeField.setText(String.valueOf(testParameterToEdit.getMinRange()));
            // if(testParameterToEdit.getMaxRange()!=null)maxRangeField.setText(String.valueOf(testParameterToEdit.getMaxRange()));                               yaha tino jagah rangeDTO se kam lenga hoga inshallah
            machineKeywordField.setText(testParameterToEdit.getMachinesKeyword());
           testNotesField.setText(testParameterToEdit.getTestNotes());
           try
           { 
            testParameterRangesModel.populateByParamId(testParameterToEdit);


            widalCheck.setSelected(testParameterToEdit.getIsWidal());
            boldCheck.setSelected(testParameterToEdit.getIsTitleBold());
            underlineCheck.setSelected(testParameterToEdit.getIsUnderline());
            dlcCheck.setSelected(testParameterToEdit.getIsDlcFormula());
            // TestMasterUI.this.testMasterModel.setFireTableRowsDeleted(testParameterToEdit.getDisplayOrder(),testParameterToEdit.getDisplayOrder());
 editDone=true;
addParamBtn.setText("Update Parameter");
}catch(BLException blException)
{

    }
}        
public void removeParameter(int row) 
{ 
    try
    {
     testParameterToDelete=  TestMasterUI.this.testMasterModel.getTestParametersAt(row);
     if(updateMode) TestMasterUI.this.testMasterModel.testParameterToDelete(row);
     else TestMasterUI.this.testMasterModel.removeParameter(testParameterToDelete);
  TestMasterUI.this.testMasterModel.setFireTableDataChanged();
    }catch(BLException blException)
    {
        
                if(blException.hasGenericException())JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
             if(blException.hasExceptions())
            {
                java.util.List<String> properties=blException.getExceptions();
                properties.forEach((property)->{JOptionPane.showMessageDialog(TestMasterUI.this,blException.getException(property));});
             
            }
            return;
    }
}
public boolean editParameters()
{ 
  String paramName=StringConverter.toTitleCase(paramNameField.getText());
            if(paramName.length()==0)
            {
                JOptionPane.showMessageDialog(TestMasterUI.this,"Parameter Test name is required");
                return false;
            }
            String unit=unitField.getText().trim();
            String defaultValue=StringConverter.toTitleCase(defaultValueField.getText());
            String method= StringConverter.toTitleCase(methodField.getText());
            String machineKeyword=StringConverter.toTitleCase(machineKeywordField.getText());
            boolean isWidal=widalCheck.isSelected();
            boolean isTitleBold=boldCheck.isSelected();
            boolean isUnderline=underlineCheck.isSelected();
            boolean isDlcFormula=dlcCheck.isSelected();
String testNotes=testNotesField.getText().trim();

TestParameters testParameters=new TestParametersImpl();

  testParameters.setParamId(testParameterToEdit.getParamId());
                            
            
            testParameters.setParamName(paramName);
            testParameters.setUnit(unit);
            testParameters.setDefaultValue(defaultValue);
            testParameters.setTestMethod(method);
            // testParameters.setNormalRange(normalRange);
            // testParameters.setMinRange(minRange);
            // testParameters.setMaxRange(maxRange);  yaha tino me bhi range dto se kam lenga hoga inshallah
            testParameters.setMachinesKeyword(machineKeyword);           
            testParameters.setTestNotes(testNotes);
            testParameters.setIsWidal(isWidal);
            testParameters.setIsTitleBold(isTitleBold);
            testParameters.setIsUnderline(isUnderline);
            testParameters.setIsDlcFormula(isDlcFormula);
            try
            {
     TestMasterUI.this.testMasterModel.testParameterToUpdate(testParameters,testParameterToEdit);
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
                return false;
            }
            return true;
}
        private boolean addParameter()
        {
            String paramName=StringConverter.toTitleCase(paramNameField.getText());
            if(paramName.length()==0)
            {
                JOptionPane.showMessageDialog(TestMasterUI.this,"Parameter Test name is required");
                return false;
            }
            String unit=unitField.getText().trim();
            String defaultValue=StringConverter.toTitleCase(defaultValueField.getText()).trim();
            String method=  StringConverter.toTitleCase(methodField.getText()).trim();
            String machineKeyword=StringConverter.toTitleCase(machineKeywordField.getText()).trim();
            boolean isWidal=widalCheck.isSelected();
            boolean isTitleBold=boldCheck.isSelected();
            boolean isUnderline=underlineCheck.isSelected();
            boolean isDlcFormula=dlcCheck.isSelected();


            String testNotes=testNotesField.getText().trim();
            TestParameters testParameters=new TestParametersImpl();
            testParameters.setParamName(paramName);
            testParameters.setUnit(unit);
            testParameters.setDefaultValue(defaultValue);
            testParameters.setTestMethod(method);
            // testParameters.setNormalRange(normalRange);
            // testParameters.setMinRange(minRange);
            // testParameters.setMaxRange(maxRange);           YAHA TINO ME BHI INSHALLAH  RangeDTO ka se kam lena   he inshalah
            testParameters.setMachinesKeyword(machineKeyword); 
            testParameters.setTestNotes(testNotes);
            testParameters.setIsWidal(isWidal);
            testParameters.setIsTitleBold(isTitleBold);
            testParameters.setIsUnderline(isUnderline);
            testParameters.setIsDlcFormula(isDlcFormula);

            // boolean isWidal=widalCheckBox.isSelected();
            // boolean isTitleBold=boldCheck.isSelected();
            // boolean isUnderline=underlineCheck.isSelected();
try
{            // boolean isDlcFormula=dlsCheck.isSelected();
TestMasterUI.this.testMasterModel.addParameter(testParameters);
}catch(BLException blException)
{
    JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
    return false;
}
return true;
        }
    public void setAppearence() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "Parameter Details", 
                TitledBorder.LEFT, 
                TitledBorder.TOP, 
                new Font("Verdana", Font.BOLD, 12), 
                new Color(30,30,70)
            ));

            // ==========================================
            // MAGIC FIX: GridBagLayout for Responsive Form
            // ==========================================
            setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL; // Taaki TextFields poori jagah le lein
            gbc.insets = new Insets(1, 5, 1, 5); // TIGHT PADDING (taaki table ko jagah mile)

            // --- JLABELS KO VERTICAL BOTTOM KARNA ---
            JLabel[] allLabels = {paramNameLabel, unitLabel, defaultLabel, methodLabel, keywordLabel, notesLabel};
            for(JLabel lbl : allLabels) {
                lbl.setVerticalAlignment(SwingConstants.BOTTOM);
            }

            // ==========================================
            // ROW 0: Labels (Param Name, Unit, Default, Method)
            // ==========================================
            gbc.gridy = 0; // Row 0
            
            gbc.gridx = 0; gbc.weightx = 0.25; add(paramNameLabel, gbc);
            gbc.gridx = 1; gbc.weightx = 0.10; add(unitLabel, gbc);
            gbc.gridx = 2; gbc.weightx = 0.15; add(defaultLabel, gbc);
            gbc.gridx = 3; gbc.weightx = 0.40; add(methodLabel, gbc);

            // ==========================================
            // ROW 1: TextFields & Add Ranges Button
            // ==========================================
            gbc.gridy = 1; // Row 1
            
            paramNameField.setFont(new Font("Verdana", Font.PLAIN, 14));
            gbc.gridx = 0; add(paramNameField, gbc);
            
            unitField.setFont(new Font("Verdana", Font.PLAIN, 14));
            gbc.gridx = 1; add(unitField, gbc);
            
            defaultValueField.setFont(new Font("Verdana", Font.PLAIN, 14));
            gbc.gridx = 2; add(defaultValueField, gbc);
            
            methodField.setFont(new Font("Verdana", Font.PLAIN, 14));
            gbc.gridx = 3; add(methodField, gbc);
            
            // Add Ranges Button
            addRangesBtn.setBackground(new Color(71, 85, 105));
            addRangesBtn.setForeground(Color.WHITE);
            gbc.gridx = 4; gbc.weightx = 0.10; 
            gbc.fill = GridBagConstraints.NONE; // Button ko faaltu me bada nahi karna
            gbc.anchor = GridBagConstraints.WEST; // Left ki taraf chipka rahega
            add(addRangesBtn, gbc);

            // ==========================================
            // ROW 2: Labels (Notes, Keyword)
            // ==========================================
            gbc.gridy = 2; // Row 2
            gbc.fill = GridBagConstraints.HORIZONTAL; // Wapas Fields ke liye stretch ON
            
            gbc.gridx = 0; gbc.gridwidth = 2; // Notes Label do column ki jagah lega
            add(notesLabel, gbc);
            
            gbc.gridx = 2; gbc.gridwidth = 1; // Normal size
            add(keywordLabel, gbc);

            // ==========================================
            // ROW 3: Fields, Checkboxes & Add Param Button
            // ==========================================
            gbc.gridy = 3; // Row 3
            
            testNotesField.setFont(new Font("Verdana", Font.PLAIN, 16));
            gbc.gridx = 0; gbc.gridwidth = 2; // 2 column stretch
            add(testNotesField, gbc);
            
            machineKeywordField.setFont(new Font("Verdana", Font.PLAIN, 16));
            gbc.gridx = 2; gbc.gridwidth = 1; 
            add(machineKeywordField, gbc);

            // Checkboxes Panel
            checkPanel.setLayout(new GridLayout(2, 2));
            checkPanel.setOpaque(false);
            widalCheck.setOpaque(false); boldCheck.setOpaque(false);
            underlineCheck.setOpaque(false); dlcCheck.setOpaque(false);
            checkPanel.add(widalCheck); checkPanel.add(boldCheck);
            checkPanel.add(underlineCheck); checkPanel.add(dlcCheck);
            
            gbc.gridx = 3; 
            add(checkPanel, gbc);

            // Add Param Button
            gbc.gridx = 4;
            gbc.fill = GridBagConstraints.NONE; // Button fixed size ka rahega
            gbc.anchor = GridBagConstraints.WEST;
            add(addParamBtn, gbc);

            // Panel ki fixed minimum height set kardi (COMPACT kar di hai taaki Table shrink na ho)
            setPreferredSize(new Dimension(0, 125)); 
        }
        public void addListeners() {
             addParamBtn.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    if(editDone==false)
                    {
                    if(addParameter())
                    {
                     setInitialMode();
                    }
                    }else
                    {
                      if(editParameters())
                      {
                        setInitialMode();
                        JOptionPane.showMessageDialog(TestMasterUI.this,"Test Parameter is updated");
                        editDone=false;
                      }  
                    }
                }
            });

             paramNameField.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                  unitField.requestFocus();
                }
             }); 
             unitField.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    defaultValueField.requestFocus();
                }
             });
              defaultValueField.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                methodField.requestFocus();
                }
              });


          
               methodField.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    testNotesField.requestFocus();
}
});

            testNotesField.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
machineKeywordField.requestFocus();
                }   
            }
            );
            addRangesBtn.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    Window parentWindow=SwingUtilities.getWindowAncestor(TestMasterUI.this);
                    JFrame parentFrame=(JFrame)parentWindow;
                        TestParameterRangesUI testParameterRangesUI=new TestParameterRangesUI(parentFrame,"new Parameter",TestMasterUI.this.testMasterModel );
                        testParameterRangesUI.setVisible(true);
                }
            });
//         testNotesField.addActionListener(new ActionListener(){
//             public void actionPerformed(ActionEvent ev)
//             {
// widalCheck.requestFocus();
//             }
//         });
           
//  widalCheck.addActionListener(new ActionListener(){
//     public void actionPerformed(ActionEvent ev)
//     {
//         boldCheck.requestFocus();
//     }
//  });
//  boldCheck.addActionListener(new ActionListener(){
//     public void actionPerformed(ActionEvent ev)
//     {
//         underlineCheck.requestFocus();
//     }
//  });

//              underlineCheck.addActionListener(new ActionListener(){
//                 public void actionPerformed(ActionEvent ev)
//                 {
// dlcCheck.requestFocus();                    
//                 }
//              });

        }
    }   

    // ==========================================
    // SECTION 3: TABLE PANEL
    // ==========================================
    class TablePanel extends JPanel {
        private JTable paramTable;
        private JScrollPane scrollPane;
        private JLabel upTestLabel,downTestLabel;
        private int selectedRow;
        TablePanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            selectedRow=-1;
            paramTable = new JTable(TestMasterUI.this.testMasterModel);
            paramTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            paramTable.setRowHeight(25);
            paramTable.getTableHeader().setBackground(new Color(210, 210, 218));
            paramTable.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 12));
            scrollPane = new JScrollPane(paramTable);
            scrollPane.getViewport().setBackground(new Color(250,248,230)); // PathoSync Table bg
            upTestLabel=new JLabel("<html><u>Up Test</u></html>");
            upTestLabel.setOpaque(false);
            
            downTestLabel=new JLabel("<html><u>Down Test</u></html>");
            downTestLabel.setOpaque(false);
         }

        public void setAppearence() {
            
            paramTable.getTableHeader().setResizingAllowed(false);
            paramTable.getTableHeader().setReorderingAllowed(false);

applyTableFormatting();
JPanel upDownLabelPanel=new JPanel();
upDownLabelPanel.setLayout(new FlowLayout());
upDownLabelPanel.add(upTestLabel);
upDownLabelPanel.add(new JLabel("  "));
upDownLabelPanel.add(downTestLabel);
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            add(upDownLabelPanel,BorderLayout.SOUTH);
            add(scrollPane, BorderLayout.CENTER);

            
        }

private void  applyTableFormatting()
{//hello applyTableFormatting
TableColumnModel tableColumnModel=paramTable.getColumnModel();
 tableColumnModel.getColumn(0).setPreferredWidth(200);
 tableColumnModel.getColumn(1).setPreferredWidth(70);
 tableColumnModel.getColumn(2).setPreferredWidth(150);
 
  tableColumnModel.getColumn(3).setPreferredWidth(180);
  tableColumnModel.getColumn(4).setPreferredWidth(180);
  tableColumnModel.getColumn(5).setPreferredWidth(180);


  tableColumnModel.getColumn(6).setPreferredWidth(1);
    tableColumnModel.getColumn(7).setPreferredWidth(1);

paramTable.setFont(new Font("Sans-serif",Font.PLAIN,15));

    DefaultTableCellRenderer  centerRenderer=new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(JLabel.CENTER);
    tableColumnModel.getColumn(4).setCellRenderer(centerRenderer);
    tableColumnModel.getColumn(3).setCellRenderer(centerRenderer);
    tableColumnModel.getColumn(5).setCellRenderer(centerRenderer);

}

        public void addListeners() {
paramTable.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
    {
        int row=paramTable.rowAtPoint(ev.getPoint());
        int column=paramTable.columnAtPoint(ev.getPoint());
try
{
        if(column==6)
        {
            
            TestMasterUI.this.parameterInfoPanel.setEditMode(row);
                    }
        if(column==7)
        {
            int confirm=JOptionPane.showConfirmDialog(TestMasterUI.this,"Are you sure you want to delete this parmeter?","Confirm",JOptionPane.YES_NO_OPTION);
            if(confirm==JOptionPane.YES_OPTION)
            {
                TestMasterUI.this.parameterInfoPanel.removeParameter(row);
            }
        }
}
        catch(BLException blException)
        {

                if(blException.hasGenericException())JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
             if(blException.hasExceptions())
            {
                java.util.List<String> properties=blException.getExceptions();
                properties.forEach((property)->{JOptionPane.showMessageDialog(TestMasterUI.this,blException.getException(property));});
             
            }
            return;
        }
    }
});
paramTable.getSelectionModel().addListSelectionListener(new ListSelectionListener(){
                public void valueChanged(ListSelectionEvent ev) {
                    if (!ev.getValueIsAdjusting()) {
                        selectedRow = paramTable.getSelectedRow();
                    }
                }
            });

upTestLabel.addMouseListener(new MouseAdapter()
{
public void mouseClicked(MouseEvent ev)
{
    try
    {
        int row=selectedRow;
 if(TestMasterUI.this.testMasterModel.moveRowUp(selectedRow))
 {
    paramTable.setRowSelectionInterval(row-1,row-1);
 }
 
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
    }
}
});
downTestLabel.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
    {   
   try
    {
        int row=selectedRow;
 if(TestMasterUI.this.testMasterModel.moveRowDown(selectedRow))
    {
        paramTable.setRowSelectionInterval(row+1,row+1);
    }
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(TestMasterUI.this,blException.getGenericException());
    }
    
    } 
});
        }
    }

    // ==========================================
    // SECTION 4: BOTTOM NOTES PANEL
    // ==========================================
    class BottomNotesPanel extends JPanel {
        private JTextArea methodArea, interpretationArea;
        
        BottomNotesPanel() {
            initComponent();
            setAppearence();
            addListeners();
            setInitialMode();
        }
public void setInitialMode()
{
    methodArea.setText("");
    interpretationArea.setText("");
}public void initComponent() {
            // Rows 3 se 2 kardi
            methodArea = new JTextArea(2, 20); 
            methodArea.setFont(new Font("Verdana",Font.PLAIN,14));
            interpretationArea = new JTextArea(2, 20); // Rows 3 se 2 kardi
            interpretationArea.setFont(new Font("Verdana",Font.PLAIN,14));
        }
        
        // ... 

        public void setAppearence() {
            setOpaque(false);
            setLayout(new GridLayout(1, 2, 10, 0));
            
            // Height 80 se 60 kardi
            setPreferredSize(new Dimension(0, 60)); 

            JPanel methodPanel = new JPanel(new BorderLayout());
            methodPanel.add(new JLabel("Method"), BorderLayout.NORTH);
            methodPanel.add(new JScrollPane(methodArea), BorderLayout.CENTER);

            JPanel interPanel = new JPanel(new BorderLayout());
            interPanel.add(new JLabel("Comments / Notes / Interpretation"), BorderLayout.NORTH);
            interPanel.add(new JScrollPane(interpretationArea), BorderLayout.CENTER);

            add(methodPanel);
            add(interPanel);
        }
       public void setMethodArea(String method)
       {
        methodArea.append(method);
       }
        public String getMethodArea()
        {
         return methodArea.getText();   
        }
        public void setInterpretationArea(String interpretation)
        {
            this.interpretationArea.append(interpretation);
        }
        public String getInterpretationArea()
        {
            return interpretationArea.getText();
        }

        public void addListeners() {}
    }
    
    class TestGroupItem
    {
        private int groupId;
        private String groupName;
        TestGroupItem(int groupId,String groupName)
    {
        this.groupId=groupId;
        this.groupName=groupName;
    }
    public int  getGroupId()
    {
        return this.groupId;
    }
    public String toString()
    {
        return this.groupName;
    }

    }

private void fixComponentSize(JComponent comp,int width, int height)
{
    Dimension d=new Dimension(width,height);
    comp.setPreferredSize(d);
    comp.setMaximumSize(d);
    comp.setMinimumSize(d);
}

}