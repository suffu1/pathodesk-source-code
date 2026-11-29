package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.pl.helper.*;
import com.thinking.machines.enums.*;

import com.thinking.machines.hr.pl.util.*;
import java.math.*;

import java.awt.image.*;
import com.toedter.calendar.*;
import java.awt.*;
import java.text.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import javax.swing.event.*;


public class TestReportEntryUI extends JPanel
{
private PatientDetailsPanel patientDetailsPanel;
private AddMoreTestListener addMoreTestListener;

private String sampleType;    
private TestReportEntryModel testReportEntryModel;
private TestReportTestMasterModel testReportTestMasterModel;
private TestNameTablePanel testNameTablePanel;
private AccountSectionPanel accountSectionPanel;
private PatientEntryModel patientEntryModel;
private TablePanel tablePanel;
private PatientEntryTestNameModel patientEntryTestNameModel;

private TestPackageDetailsManager testPackageDetailsManager;

private JPanel mainPanel;
private CenterPanel centerPanel;
private HeaderPanel headerPanel;
private DoctorMasterUI doctorMasterUI;

private DoctorMasterModel doctorMasterModel;
private int labNo;

private PatientEntry patientEntry;
private PatientEntryManager patientEntryManager;
public TestReportEntryUI(JPanel mainPanel,int labNo)  throws BLException
 {
     this.labNo=labNo;  
    patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
    patientDetailsPanel=new PatientDetailsPanel();
   patientEntry=TestReportEntryUI.this.patientEntryManager.DSGetByLabNo(labNo);        
    String modelGender=String.valueOf(patientEntry.getGender());

    
    String modelAge=String.valueOf(patientEntry.getAge());

    String modelAgeType=String.valueOf(patientEntry.getAgeType());

    testReportEntryModel=new TestReportEntryModel(labNo,modelGender,modelAge,modelAgeType); 
    testReportTestMasterModel=new TestReportTestMasterModel(labNo,testReportEntryModel);
    tablePanel=new TablePanel();
    testNameTablePanel=new TestNameTablePanel();
   
    testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
setBackground(new Color(230, 240, 250));

this.mainPanel=mainPanel;
doctorMasterModel=new DoctorMasterModel();
patientEntryModel=new PatientEntryModel();
initComponent();
setAppearence();
addListeners();
setInitialMode();
}
public void setInitialMode() throws BLException
{
patientDetailsPanel.setInitialMode();
accountSectionPanel.setInitialMode();
}
public void initComponent()
{
centerPanel=new CenterPanel();
headerPanel=new HeaderPanel();
}
public void setAddMoreTestListener(AddMoreTestListener addMoreTestListener)
    {
        this.addMoreTestListener=addMoreTestListener;
    }
public void setAppearence()
{
    Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
headerPanel.setPreferredSize(new Dimension(d.width-200,50));
centerPanel.setPreferredSize(new Dimension(d.width-200,d.height-50));
setLayout(new BorderLayout());
add(headerPanel,BorderLayout.NORTH);
add(centerPanel,BorderLayout.CENTER);
setSize(d.width-200,d.height);
setLocation(0,0);
}
public void addListeners()
{}

class CenterPanel extends JPanel
{
CenterPanel()
{
initComponent();
setAppearence();
addListeners();
}
public void initComponent() 
{
    setBackground(new Color(230, 240, 250));

accountSectionPanel=new AccountSectionPanel();
}
public void setAppearence() 
{
Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
setLayout(new BorderLayout());
JPanel leftPanel=new JPanel();
leftPanel.setLayout(new BorderLayout());
leftPanel.add(patientDetailsPanel,BorderLayout.NORTH);
leftPanel.add(tablePanel,BorderLayout.CENTER);
// patientDetailsPanel.setBounds(10,-10,d.width-600-30+5,130);
// tablePanel.setBounds(10,130,d.width-600-30+5,250+250);
JPanel rightPanel=new JPanel();
rightPanel.setLayout(new BorderLayout());
rightPanel.add(testNameTablePanel,BorderLayout.CENTER);
rightPanel.add(accountSectionPanel,BorderLayout.SOUTH);
// testNameTablePanel.setBounds(d.width-600-30+5+10+5,0,400+20-13,500-40);
// accountSectionPanel.setBounds(d.width-600-30+5+10+5,445,400+20-7,189);
add(leftPanel,BorderLayout.CENTER);
 add(rightPanel,BorderLayout.EAST);
 
}
public void addListeners()
{}
}

class HeaderPanel extends JPanel
{
private JPanel datePanel;
private JButton closeButton;
private JLabel dashboardLabel;
//yaha date ke liye koi veriable aayega
private JPanel rightPanel;
private JButton okButton;
HeaderPanel()
{
initComponent();
setAppearence();
addListeners();
}
public void initComponent()
{
datePanel=new JPanel();
closeButton=new JButton("Close");
rightPanel=new JPanel();
dashboardLabel=new JLabel("  Test Report Entry");
//yaha date veriable ka object banega
}
public void setAppearence()
{
datePanel.setLayout(null);
datePanel.setBackground(new Color(30,30,70));
setBackground(new Color(30, 30, 70));
setLayout(new GridLayout(1,3));
rightPanel.setLayout(null);
closeButton.setBounds(10,15,80,20);
rightPanel.add(closeButton);
rightPanel.setBackground(new Color(30, 30, 70));

dashboardLabel.setForeground(Color.WHITE);
dashboardLabel.setFont(new Font("Verdana",Font.BOLD,18));

add(dashboardLabel);
add(datePanel);
add(rightPanel);
setLocation(0,0);
}
public void addListeners()
{
closeButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
CardLayout cardLayout=(CardLayout)mainPanel.getLayout();
cardLayout.show(TestReportEntryUI.this.mainPanel,"dashboardUI"); 
}
});
}
}
class PatientDetailsPanel extends JPanel implements DoctorMasterUpdateListener
{
    
private Component editorComponent;

private JDateChooser dateChooser;

private JLabel dateLabel;
private JLabel labNoLabel;
private JLabel titleLabel;
private JLabel patientNameLabel;
private JLabel mobileNoLabel;
private JLabel ageLabel;
private JLabel ageTypeLabel;
private JLabel genderLabel;
private JLabel doctorNameLabel;


private JTextField dateTextField;
private JTextField labNoTextField;
private JComboBox titleComboBox;
private JTextField patientNameTextField;
private JTextField mobileNoTextField;
private JTextField ageTextField;
private JComboBox ageTypeComboBox;
private JComboBox genderComboBox;
private JComboBox doctorNameComboBox;
private JButton addMoreTestButton=new JButton("Add More Test");


private BigDecimal totalCost,extraCharges,discountAmount,netBalance,advanceAmount,dueAmount;
private int discountPercentage;

private JPanel doctorPanel;

private JPanel panel1;
private JPanel panel2;
private JPanel panel3;
private JPanel panel4;
private JPanel panel5;
PatientDetailsPanel() 
{
    try
    {
    DoctorMasterManager doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
    doctorMasterManager.addDoctorUpdateListener(this);
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getMessage());
    }
initComponent();
setAppearence();
addListner();
}
public void setInitialMode()
{ 
    labNo = patientEntry.getLabNo();
    patientDetailsPanel.labNoTextField.setText(String.valueOf(labNo));  
dateChooser.setDate(patientEntry.getCollectionDate());
patientNameTextField.setText(patientEntry.getPatientName());
mobileNoTextField.setText(patientEntry.getMobile());
ageTextField.setText(String.valueOf(patientEntry.getAge()));
titleComboBox.requestFocus();
titleComboBox.setSelectedItem(patientEntry.getTitle().getDbValue());
ageTypeComboBox.setSelectedItem(patientEntry.getAgeType().getDbValue());
    System.out.println("Age Type is :"+patientEntry.getAgeType().getDbValue());
genderComboBox.setSelectedItem(patientEntry.getGender().getDbValue());
int doctorId=patientEntry.getDoctorId();
doctorNameComboBox.setPrototypeDisplayValue("it  inshallah");
LoadDoctorInDoctorComboBox();
for(int i=0;i<doctorNameComboBox.getItemCount();i++)
{
    DoctorItem item=(DoctorItem) doctorNameComboBox.getItemAt(i);
    
    if(item.getDoctorId()==doctorId)
    {
        System.out.println(item.getDoctorId()+"=="+doctorId);
        doctorNameComboBox.setSelectedIndex(i);
        break;
    }
}
sampleType=patientEntry.getSampleType();




}
public void initComponent()
{
setBackground(new Color(230, 240, 250));
dateChooser=new JDateChooser();
dateChooser.setDateFormatString("dd-MM-yyyy");
dateChooser.setDate(new Date());
panel1=new JPanel();
panel2=new JPanel();
panel3=new JPanel();
panel4=new JPanel();
panel5=new JPanel();

doctorPanel=new JPanel();

dateLabel=new JLabel("Date");
labNoLabel=new JLabel("Lab No.");
titleLabel=new JLabel("Title");
patientNameLabel=new JLabel("Patient Name");
mobileNoLabel=new JLabel("Mobile No.");
ageLabel=new JLabel("Age");
ageTypeLabel=new JLabel("Age Type");
genderLabel=new JLabel("Gender");
doctorNameLabel=new JLabel("Doctor Name");


titleComboBox=new JComboBox();
titleComboBox.addItem("Mr");
titleComboBox.addItem("Miss");
titleComboBox.addItem("Ms");
titleComboBox.addItem("Mrs");
titleComboBox.addItem("Mst");
titleComboBox.addItem("Dr");
titleComboBox.addItem("Baby");
dateTextField=new JTextField();
labNoTextField=new JTextField();
labNoTextField.setEditable(false);
patientNameTextField=new JTextField();
mobileNoTextField=new JTextField();
ageTextField=new JTextField();
ageTypeComboBox=new JComboBox();
ageTypeComboBox.addItem("Years");
ageTypeComboBox.addItem("Months");
ageTypeComboBox.addItem("Days");

genderComboBox=new JComboBox();
genderComboBox.addItem("Male");
genderComboBox.addItem("Female");
genderComboBox.addItem("Other");

doctorNameComboBox=new JComboBox();
LoadDoctorInDoctorComboBox();


}
public void setAppearence()
{
setBackground(new Color(230, 240, 250));
setForeground(new Color(230, 240, 250));
panel1.setLayout(new GridLayout(4,1));
panel2.setLayout(new GridLayout(4,1));
panel3.setLayout(new GridLayout(4,1));
panel4.setLayout(new GridLayout(4,1));
panel5.setLayout(new GridLayout(4,1));
panel1.setBackground(new Color(230, 240, 250));
panel2.setBackground(new Color(230, 240, 250));
panel3.setBackground(new Color(230, 240, 250));
panel4.setBackground(new Color(230, 240, 250));
panel5.setBackground(new Color(230, 240, 250));

dateLabel.setHorizontalAlignment(SwingConstants.CENTER);
dateLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel1.add(dateLabel);
panel1.add(dateChooser);
ageTypeLabel.setVerticalAlignment(SwingConstants.BOTTOM);
ageTypeLabel.setHorizontalAlignment(SwingConstants.CENTER);
ageTypeLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel1.add(ageTypeLabel);
panel1.add(ageTypeComboBox);

labNoLabel.setVerticalAlignment(SwingConstants.BOTTOM);
labNoLabel.setHorizontalAlignment(SwingConstants.CENTER);
labNoTextField.setHorizontalAlignment(SwingConstants.CENTER);
panel2.add(labNoLabel);
panel2.add(labNoTextField);
ageLabel.setHorizontalAlignment(SwingConstants.CENTER);
ageLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel2.add(ageLabel);
panel2.add(ageTextField);

titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
titleLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel3.add(titleLabel);
panel3.add(titleComboBox);
genderLabel.setHorizontalAlignment(genderLabel.CENTER);
genderLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel3.add(genderLabel);
panel3.add(genderComboBox);

patientNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
patientNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel4.add(patientNameLabel);
panel4.add(patientNameTextField);
doctorNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
doctorNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel4.add(doctorNameLabel);

doctorPanel.setLayout(new BorderLayout());
doctorNameComboBox.setBounds(0,0,250,27);

doctorPanel.add(doctorNameComboBox,BorderLayout.CENTER);
panel4.add(doctorPanel);

mobileNoLabel.setHorizontalAlignment(SwingConstants.CENTER);
mobileNoLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel5.add(mobileNoLabel);
panel5.add(mobileNoTextField);


panel5.add(new JLabel(""));
panel5.add(addMoreTestButton);

setLayout(new GridLayout(1,5,5,5));
add(panel2);
add(panel1);
add(panel3);
add(panel4);
add(panel5);
}
public void onDoctorUpdated()
{
    LoadDoctorInDoctorComboBox();
}
public  void LoadDoctorInDoctorComboBox()
{
    try
    {
    com.thinking.machines.hr.bl.interfaces.manager.DoctorMasterManager doctorMasterManager=com.thinking.machines.hr.bl.manager.DoctorMasterManagerImpl.getDoctorMasterManager();
    java.util.List<DoctorMaster> doctorMasterList=doctorMasterManager.DSGetAll();
    doctorNameComboBox.removeAllItems();
doctorMasterList.forEach((k)->{    
doctorNameComboBox.addItem(new DoctorItem(k.getDoctorId(),k.getDoctorName()));
});
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getMessage());
    }
    
}
public boolean updatePatient()
{
// dateChooser.setDate(new Date());
// labNoTextField.setText("");
// patientNameTextField.setText("");
// mobileNoTextField.setText("");
// ageTextField.setText("");
// titleComboBox.requestFocus();
// titleComboBox.setSelectedIndex(0);
// ageTypeComboBox.setSelectedIndex(0);
// genderComboBox.setSelectedIndex(0);
// doctorNameComboBox.setSelectedIndex(-1);
// sampleTypeComboBox.setSelectedIndex(0);
int x=0;
java.util.Date CollectionDate=dateChooser.getDate();
TITLE title=TITLE.valueOf(titleComboBox.getSelectedItem().toString().toUpperCase());
String patientName=patientNameTextField.getText();
String mobileNo=mobileNoTextField.getText();
int age=0;
try
{
    if(ageTextField.getText().length()>0) age=Integer.parseInt(ageTextField.getText());
}catch(NumberFormatException nfe)
{
   System.out.println(nfe.getMessage());
}
AGE_TYPE ageType=AGE_TYPE.valueOf(ageTypeComboBox.getSelectedItem().toString().toUpperCase());
GENDER gender=GENDER.valueOf(genderComboBox.getSelectedItem().toString().toUpperCase());
int doctorId=0;
if(doctorNameComboBox.getSelectedIndex()!=-1)
{
    DoctorItem selectedDoc= (DoctorItem) doctorNameComboBox.getSelectedItem();
    doctorId =selectedDoc.getDoctorId();
}



// totalCostTextField.setText("0");
// extraChargesTextField.setText("0");
// discountTextField.setText("0");
// advanceTextField.setText("0");
// netBalanceTextField.setText("0");

    patientEntry.setTitle(title);
    patientEntry.setPatientName(patientName);
    patientEntry.setMobile(mobileNo);
    patientEntry.setAge(age);
    System.out.println("Age Type is :"+ageType.getDbValue());
    patientEntry.setAgeType(ageType);
    patientEntry.setGender(gender);
    patientEntry.setDoctorId(doctorId);
    patientEntry.setSampleType(sampleType);

    patientEntry.setTotalCost(totalCost);
    patientEntry.setExtraCharges(extraCharges);
    patientEntry.setDiscountPercentage(discountPercentage);
    patientEntry.setDiscountAmount(discountAmount);

    patientEntry.setAdvance(advanceAmount); 
    patientEntry.setNetPayable(netBalance);
    patientEntry.setNetBalance(dueAmount);
    try
    {
     TestReportEntryUI.this.testReportEntryModel.update(patientEntry);
}catch(BLException blException)
{       
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
    return false;
}
    return true;

    }
public void updateBillingValue()
{

//  extraCharges,discountAmount,discountPercentage,netBalance,advanceAmount,dueAmount;

 totalCost=new BigDecimal("0.00");
 extraCharges=new BigDecimal("0.00");
 discountPercentage=0;
advanceAmount=new BigDecimal("0.00");
netBalance=new BigDecimal("0.00");
dueAmount=new BigDecimal("0.00");

if(TestReportEntryUI.this.accountSectionPanel.totalCostTextField.getText().length()!=0) totalCost=new BigDecimal(TestReportEntryUI.this.accountSectionPanel.totalCostTextField.getText());
 if(TestReportEntryUI.this.accountSectionPanel.extraChargesTextField.getText().length()!=0)extraCharges=new BigDecimal(TestReportEntryUI.this.accountSectionPanel.extraChargesTextField.getText());
 if(TestReportEntryUI.this.accountSectionPanel.discountTextField.getText().length()!=0)discountPercentage=Integer.parseInt(TestReportEntryUI.this.accountSectionPanel.discountTextField.getText());
 if(TestReportEntryUI.this.accountSectionPanel.advanceTextField.getText().length()!=0) advanceAmount=new BigDecimal(TestReportEntryUI.this.accountSectionPanel.advanceTextField.getText());
 if(TestReportEntryUI.this.accountSectionPanel.discountTextField.getText().length()!=0) discountAmount=new BigDecimal(TestReportEntryUI.this.accountSectionPanel.discountTextField.getText());



BigDecimal grossAmount=totalCost.add(extraCharges);

if(TestReportEntryUI.this.accountSectionPanel.discountTypeComboBox.getSelectedItem().toString().equals("%"))
{
    discountAmount=(grossAmount.multiply(new BigDecimal(discountPercentage))).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);
}else
{
if(grossAmount!=null && grossAmount.compareTo(BigDecimal.ZERO)!=0)
{
 discountPercentage=((discountAmount.multiply(new BigDecimal("100"))).divide(grossAmount,2,RoundingMode.HALF_UP)).intValue();
}else
{
    discountPercentage=0;
}
}

netBalance=grossAmount.subtract(discountAmount);
if(netBalance.signum()==-1) TestReportEntryUI.this.accountSectionPanel.netBalanceTextField.setText("0");
else TestReportEntryUI.this.accountSectionPanel.netBalanceTextField.setText(String.valueOf(netBalance));
 dueAmount=netBalance.subtract(advanceAmount);
 if(dueAmount.signum()==-1)TestReportEntryUI.this.accountSectionPanel.dueTextField.setText("0");
 else TestReportEntryUI.this.accountSectionPanel.dueTextField.setText(String.valueOf(dueAmount));


}
    public boolean printPatientReceipt()
    {
        return false;// yaha pr reciept banane ka code aayega, 
    }
public void addListner()
{
Component dateEditor=dateChooser.getDateEditor().getUiComponent();
dateEditor.addKeyListener(new KeyAdapter(){
public void keyReleased(KeyEvent ev)
{
if(ev.getKeyCode()==KeyEvent.VK_ENTER)
{
titleComboBox.requestFocus();
}
}
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c) && c!='-' && c!='/')
{
ev.consume();
}
}
});


addMoreTestButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
if(addMoreTestListener!=null)
{
    addMoreTestListener.onAddMoreTestClicked(labNo);
}        

}
});

titleComboBox.addKeyListener(new KeyListener(){
public void keyReleased(KeyEvent ev)
{
if(ev.getKeyCode()==KeyEvent.VK_ENTER)
{
if(titleComboBox.isPopupVisible())
{
titleComboBox.setPopupVisible(false);
}
else
{
patientNameTextField.requestFocus();
}
}
}
public void keyPressed(KeyEvent ev)
{
}
public void keyTyped(KeyEvent ev)
{}
});
patientNameTextField.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
mobileNoTextField.requestFocus();
}
});

mobileNoTextField.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
ageTextField.requestFocus();
}
});
mobileNoTextField.addKeyListener(new KeyAdapter(){
    public void keyTyped(KeyEvent ev)
    {
        char c=ev.getKeyChar();
        if(!Character.isDigit(c))
        {
            ev.consume();
        }
    }
});
ageTextField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c))
{
ev.consume();
}
}
});
ageTextField.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
ageTypeComboBox.requestFocus();
}
});
ageTypeComboBox.addKeyListener(new KeyListener(){
public void keyPressed(KeyEvent ev)
{
if(ev.getKeyCode()==KeyEvent.VK_ENTER)
{
if(ageTypeComboBox.isPopupVisible())
{
ageTypeComboBox.setPopupVisible(false);
}
else
{
genderComboBox.requestFocus();
}
}
}
public void keyReleased(KeyEvent ev)
{}
public void keyTyped(KeyEvent ev)
{}
});



ageTextField.addFocusListener(new FocusAdapter(){ 
    public void focusLost(FocusEvent ev)
    {
        String ageText=ageTextField.getText();
        if(ageText.isEmpty()==false)
        {
        TestReportEntryUI.this.testReportEntryModel.setModuleAge(ageTextField.getText().toUpperCase());    
        }
    }
});



ageTypeComboBox.addItemListener(new ItemListener(){
    public void itemStateChanged(ItemEvent ev)
    {
        if(ev.getStateChange()==ItemEvent.SELECTED){
            String selectedAgeType=ev.getItem().toString();
        TestReportEntryUI.this.testReportEntryModel.setModuleGender(selectedAgeType.toUpperCase());
            
        }
    }
});


genderComboBox.addItemListener(new ItemListener(){
    public void itemStateChanged(ItemEvent ev)
    {
        if(ev.getStateChange()==ItemEvent.SELECTED){
            String selectedGender=ev.getItem().toString();
        TestReportEntryUI.this.testReportEntryModel.setModuleAgeType(selectedGender.toUpperCase());
            
        }
    }
});

genderComboBox.addKeyListener(new KeyListener(){
public void keyPressed(KeyEvent ev)
{
if(ev.getKeyCode()==KeyEvent.VK_ENTER)
{
if(genderComboBox.isPopupVisible())
{
genderComboBox.setPopupVisible(false);
}
else
{
doctorNameComboBox.requestFocus();
}
}
}
public void keyReleased(KeyEvent ev)
{
}
public void keyTyped(KeyEvent ev)
{   
}
});

}
}
public interface AddMoreTestListener
{
    public void onAddMoreTestClicked(int labNo);
}
class TablePanel extends JPanel
{
    private JTable testReportEntryTable;
    private JScrollPane scrollPane;
    
    public TablePanel() throws BLException
{
    initComponent();
    setAppearence();
    addListeners();
}public void initComponent()
{
    // JTable ko override karke prepareRenderer lagayenge
  testReportEntryTable = new JTable(TestReportEntryUI.this.testReportEntryModel) {

    @Override
    public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
        Component c = super.prepareRenderer(renderer, row, column);
        
        int modelRow = convertRowIndexToModel(row);
        TestReportEntryModel model = (TestReportEntryModel) getModel();
        Object rowData = model.getRowObject(modelRow);
        
        // 1. Agar yeh row TestMaster (Blue Heading) ki hai
        if (rowData instanceof com.thinking.machines.hr.bl.interfaces.pojo.TestMaster || rowData instanceof com.thinking.machines.hr.bl.pojo.TestMasterImpl) {
            c.setFont(new Font("Sans-serif", Font.BOLD, 15));
            c.setBackground(new Color(30, 30, 70));
            c.setForeground(Color.WHITE);
        } 
        // 2. Agar yeh apni Parameter ki row hai
        else if (rowData instanceof TestReportEntryModel.ParametersRowData) {
            
            // Ab hum isko bina kisi error ke safely access kar sakte hain
            TestReportEntryModel.ParametersRowData parameterData = (TestReportEntryModel.ParametersRowData) rowData;
            
            boolean isHeading = parameterData.testParameters.getIsTitleBold(); 
            
            if (isHeading) {
                // 🔥 DLC jaisi Sub-heading par Gray Color
                c.setFont(new Font("Sans-serif", Font.BOLD, 14));
                c.setBackground(new Color(230, 230, 230)); 
                c.setForeground(Color.BLACK);
            // ... aapka existing Heading aur Sub-heading ka logic (isHeading) ...

} else {
    // Normal Rows logic
    boolean isAbnormal = model.isRowAbnormal(modelRow);

    // Agar value abnormal hai aur column Result (2) hai, to BOLD aur RED kardo
    if (isAbnormal && column == 2) {
        c.setFont(new Font("Sans-serif", Font.BOLD, 15));
        c.setForeground(Color.RED); 
    } else {
        c.setFont(new Font("Sans-serif", Font.PLAIN, 14));
        c.setForeground(Color.BLACK);
    }

    // Selection background ka logic
    if (isRowSelected(row)) {
        c.setBackground(getSelectionBackground());
        // Selection par text white ho jata hai default, red ko red hi rakhne ke liye:
        if (!(isAbnormal && column == 2)) {
            c.setForeground(getSelectionForeground()); 
        }
    } else {
        c.setBackground(Color.WHITE);
    }
}

            // Cell Alignment (Aapka logic)
            if(c instanceof JLabel) {
                JLabel label = (JLabel) c;
                if(column == 0 || column == 2 || column == 6) {
                    label.setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    label.setHorizontalAlignment(SwingConstants.LEFT);
                }
            }
        }
        return c;
    }
};







// =======================================================
// F1 KEY FIX FOR ABNORMAL VALUES
// =======================================================
KeyStroke f1Key = KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0);
testReportEntryTable.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT).put(f1Key, "markAbnormal");
testReportEntryTable.getActionMap().put("markAbnormal", new AbstractAction() {
    @Override
    public void actionPerformed(ActionEvent e) {
        int currentRow = testReportEntryTable.getSelectedRow();
        int currentCol = testReportEntryTable.getSelectedColumn();
        
        // Agar koi cell select hai aur wo result column (2) hai
        if (currentRow != -1 && currentCol == 2) {
            // Agar user cell edit kar raha hai to pehle editing stop karo
            if (testReportEntryTable.isEditing()) {
                testReportEntryTable.getCellEditor().stopCellEditing();
            }
            
            int modelRow = testReportEntryTable.convertRowIndexToModel(currentRow);
            TestReportEntryUI.this.testReportEntryModel.setAbnormalValue(modelRow, currentCol);
        }
    }
});

// Maan le tere table ka variable name 'reportTable' hai
// Result column ka index image ke hisaab se 2 hai (0=S.No, 1=Test Name, 2=Result)

// 1. 'Enter' key ka keystroke capture karo
// =======================================================
// THE MAGIC EXCEL-LIKE ENTER KEY LOGIC (WITH EDT FIX)
// =======================================================

// 1. Aapka banaya hua JTable ka custom Enter Logic
InputMap im = testReportEntryTable.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
KeyStroke enter = KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0);

Object defaultEnterActionKey = im.get(enter); 
if (defaultEnterActionKey == null) {
    defaultEnterActionKey = "EnterAction";
    im.put(enter, defaultEnterActionKey);
}

testReportEntryTable.getActionMap().put(defaultEnterActionKey, new AbstractAction() {
    @Override
    public void actionPerformed(ActionEvent e) {
        int currentRow = testReportEntryTable.getSelectedRow();
        int currentCol = testReportEntryTable.getSelectedColumn();
        
        // 1. Agar cell edit ho raha hai, toh safely stop karo (Value save ho jayegi)
        if (testReportEntryTable.isEditing()) {
            testReportEntryTable.getCellEditor().stopCellEditing();
        }
        
        int targetCol = currentCol; 
        
        // 2. Agli Editable row dhundho (Headings skip karne ke liye)
        int nextRow = currentRow + 1;
        while (nextRow < testReportEntryTable.getRowCount() && !testReportEntryTable.isCellEditable(nextRow, targetCol)) {
            nextRow++; 
        }
        
        // 3. Agar agli row mil gayi
        if (nextRow < testReportEntryTable.getRowCount()) {
            final int finalTargetRow = nextRow;
            final int finalTargetCol = targetCol;
            
            testReportEntryTable.changeSelection(finalTargetRow, finalTargetCol, false, false);
            
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    boolean edited = testReportEntryTable.editCellAt(finalTargetRow, finalTargetCol);
                    if (edited) {
                        Component editor = testReportEntryTable.getEditorComponent();
                        if (editor != null) {
                            editor.requestFocusInWindow(); 
                            if (editor instanceof JTextField) {
                                ((JTextField) editor).selectAll(); 
                            }
                        }
                    }
                }
            });
        }
    }
});

// =======================================================
// 2. THE SINGLE ENTER FIX (JTextField se Enter Bypass)
// =======================================================
// JTable ke default Cell Editor (JTextField) ka 'Enter' behavior disable kar rahe hain
TableCellEditor cellEditor = testReportEntryTable.getDefaultEditor(Object.class);

// Agar aapki TableModel String.class return karti hai, toh Object.class ki jagah String.class likhein
if (cellEditor == null) {
    cellEditor = testReportEntryTable.getDefaultEditor(String.class);
}

if (cellEditor instanceof DefaultCellEditor) {
    JTextField textField = (JTextField) ((DefaultCellEditor) cellEditor).getComponent();
    // JTextField ko bol rahe hain ki Enter par "none" (kuch mat karo), event Table ko pass hone do!
    textField.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "none");
}

    scrollPane = new JScrollPane(testReportEntryTable, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
scrollPane.getViewport().setBackground(new Color(250,248,230));
 

 final TableCellRenderer defaultHeaderRenderer = testReportEntryTable.getTableHeader().getDefaultRenderer();

testReportEntryTable.getTableHeader().setDefaultRenderer(new TableCellRenderer() {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        // Swing ka default label nikalenge
        JLabel label = (JLabel) defaultHeaderRenderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        // Yahan hum strict rule laga rahe hain:
        if (column == 1) {
            label.setHorizontalAlignment(SwingConstants.LEFT);   // Test Name hamesha Left
        } else {
            label.setHorizontalAlignment(SwingConstants.CENTER); // Baaki saare columns (S.No, Result, Units) hamesha Center
        }
        
        return label;
    }
});
  JTableHeader tableHeader=testReportEntryTable.getTableHeader();
   tableHeader.setResizingAllowed(false);
   tableHeader.setReorderingAllowed(false);
   tableHeader.setFont(new Font("Sans-serif",Font.BOLD,15));
   testReportEntryTable.setRowHeight(25);
   testReportEntryTable.getColumnModel().getColumn(0).setPreferredWidth(1);
   testReportEntryTable.getColumnModel().getColumn(1).setPreferredWidth(250);
   testReportEntryTable.getColumnModel().getColumn(2).setPreferredWidth(90);
   testReportEntryTable.getColumnModel().getColumn(3).setPreferredWidth(90);
   testReportEntryTable.getColumnModel().getColumn(4).setPreferredWidth(90);
   testReportEntryTable.getColumnModel().getColumn(5).setPreferredWidth(110);
   testReportEntryTable.getColumnModel().getColumn(6).setPreferredWidth(1);
   

}
public void setAppearence()
{
setLayout(new BorderLayout());
    add(scrollPane,BorderLayout.CENTER);
}
public void addListeners()
{
    testReportEntryTable.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
    {

        try
        {
        int row=testReportEntryTable.rowAtPoint(ev.getPoint());
        int column=testReportEntryTable.columnAtPoint(ev.getPoint());
        if(column==6)
        {
     TestParameters testParameters=testReportEntryModel.getParameterByRow(row);
            if(testParameters!=null)
            {
   int confirm=JOptionPane.showConfirmDialog(TestReportEntryUI.this,"Are you sure, you want to delete this parameter?","Confirm",JOptionPane.YES_NO_OPTION);
   if(confirm==JOptionPane.YES_OPTION)
{

          TestReportEntryUI.this.testReportEntryModel.deleteByParameter(testParameters,row,labNo);
}
            }
//            TestReportEntryUI.this.testReportTestMasterModel.deleteRow(row);
        }
        }catch(BLException blException)
        {
 JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getGenericException());            
        }
        }
});

}
}









class TestNameTablePanel extends JPanel
{
    private JTable testNameTable;
    private JScrollPane scrollPane;
    
    public TestNameTablePanel() 
{
    initComponent();
    setAppearence();
    addListeners();
}
    public void initComponent()
    {
        testNameTable=new JTable(TestReportEntryUI.this.testReportTestMasterModel);
   JTableHeader tableHeader=testNameTable.getTableHeader();
   tableHeader.setResizingAllowed(false);
   tableHeader.setReorderingAllowed(false);
   tableHeader.setFont(new Font("Sans-serif",Font.BOLD,15));
   testNameTable.setRowHeight(25);

        
 final TableCellRenderer defaultHeaderRenderer = testNameTable.getTableHeader().getDefaultRenderer();

testNameTable.getTableHeader().setDefaultRenderer(new TableCellRenderer() {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        // Swing ka default label nikalenge
        JLabel label = (JLabel) defaultHeaderRenderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        // Yahan hum strict rule laga rahe hain:
        if (column == 1) {
            label.setHorizontalAlignment(SwingConstants.LEFT);   // Test Name hamesha Left
        } else {
            label.setHorizontalAlignment(SwingConstants.CENTER); // Baaki saare columns (S.No, Result, Units) hamesha Center
        }
        return label;
    }
});
  
        scrollPane=new JScrollPane(testNameTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
       scrollPane.getViewport().setBackground(new Color(250,248,230));
         testNameTable.getTableHeader().setResizingAllowed(false);
testNameTable.getTableHeader().setReorderingAllowed(false);
testNameTable.getTableHeader().setFont(new Font("Sans-serif",Font.BOLD,15));
testNameTable.getColumnModel().getColumn(0).setPreferredWidth(0);
testNameTable.getColumnModel().getColumn(1).setPreferredWidth(210);
testNameTable.getColumnModel().getColumn(2).setPreferredWidth(30);
testNameTable.getColumnModel().getColumn(3).setPreferredWidth(20);

    }
public void setAppearence()
    {
        setLayout(new BorderLayout());
        add(scrollPane,BorderLayout.CENTER);
    }
    public void addListeners()
    {
testNameTable.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
    {

        try
        {
        int row=testNameTable.rowAtPoint(ev.getPoint());
        int column=testNameTable.columnAtPoint(ev.getPoint());
        if(column==3)
        { 
            TestReportEntryUI.this.testReportTestMasterModel.deleteRow(row);
        }
        }catch(BLException blException)
        {
 JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getGenericException());            
        }
        }
});

    }

}


class AccountSectionPanel extends JPanel
{
private JLabel totalCostLabel;
private JLabel extraChargesLabel;
private JLabel discountLabel;
private JLabel advanceLabel;
private JLabel netBalanceLabel;
private JLabel dueLabel;

private JTextField totalCostTextField;
private JTextField extraChargesTextField;
private JTextField advanceTextField;
private JTextField netBalanceTextField;
private JTextField dueTextField;


private JButton resetButton;
private JButton updateButton;
private JButton printButton;

private JTextField discountTextField;
private JComboBox<String> discountTypeComboBox;
private JPanel discountInputPanel;


AccountSectionPanel()
{
initComponent();
setAppearence();
addListeners();
}
public void setInitialMode()
{
    totalCostTextField.setEditable(false);
totalCostTextField.setText(patientEntry.getTotalCost().toPlainString());
extraChargesTextField.setEditable(false);
extraChargesTextField.setText(patientEntry.getExtraCharges().toPlainString());
discountTextField.setEditable(false);
discountTypeComboBox.setEnabled(false);
discountTypeComboBox.setSelectedIndex(0);
discountTextField.setText(String.valueOf(patientEntry.getDiscountPercentage()));
netBalanceTextField.setEditable(false);
netBalanceTextField.setText(patientEntry.getNetPayable().toPlainString());
advanceTextField.setText("0");
dueTextField.setEditable(false);
dueTextField.setText(patientEntry.getNetBalance().toPlainString());
}
public void initComponent()
{
discountTypeComboBox=new JComboBox<>(new String[]{"%","₹"});
discountTypeComboBox.setFont(new Font("Verdana",Font.PLAIN,14));
discountTypeComboBox.setBorder(BorderFactory.createEmptyBorder());

discountLabel=new JLabel("Discount (%)");
discountLabel.setHorizontalAlignment(SwingConstants.CENTER);
discountLabel.setVerticalAlignment(SwingConstants.BOTTOM);
discountTextField=new JTextField();
discountTextField.setBorder(BorderFactory.createEmptyBorder());
discountInputPanel=new JPanel(new BorderLayout());
discountInputPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
discountInputPanel.setBackground(Color.WHITE);
discountInputPanel.add(discountTextField,BorderLayout.CENTER);
discountInputPanel.add(discountTypeComboBox,BorderLayout.EAST);


setBackground(new Color(230, 240, 250));
resetButton=new JButton("Reset");
resetButton.setFont(new Font("Verdana",Font.PLAIN,16));
resetButton.setForeground(Color.WHITE);
resetButton.setBackground(Color.GRAY);
updateButton=new JButton("Update");
updateButton.setFont(new Font("Verdana",Font.PLAIN,16));
updateButton.setForeground(Color.WHITE);
updateButton.setBackground(new Color(30,30,70));
printButton=new JButton("Print");
printButton.setFont(new Font("Verdana",Font.PLAIN,16));
printButton.setForeground(Color.WHITE);
printButton.setBackground(new Color(80, 200, 120));
totalCostLabel=new JLabel("Total Cost");
totalCostLabel.setHorizontalAlignment(SwingConstants.CENTER);
totalCostLabel.setVerticalAlignment(SwingConstants.BOTTOM);
extraChargesLabel=new JLabel("Extra Charges");
extraChargesLabel.setHorizontalAlignment(SwingConstants.CENTER);
extraChargesLabel.setVerticalAlignment(SwingConstants.BOTTOM);
advanceLabel=new JLabel("Paid Amount");
advanceLabel.setVerticalAlignment(SwingConstants.BOTTOM);
advanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
netBalanceLabel=new JLabel("Net Balance");
netBalanceLabel.setVerticalAlignment(SwingConstants.BOTTOM);
netBalanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
dueLabel=new JLabel("Due Amount");
dueLabel.setVerticalAlignment(SwingConstants.BOTTOM);
dueLabel.setHorizontalAlignment(SwingConstants.CENTER);

totalCostTextField=new JTextField();
extraChargesTextField=new JTextField();
advanceTextField=new JTextField();
netBalanceTextField=new JTextField();
netBalanceTextField.setEditable(false);
dueTextField=new JTextField();
dueTextField.setEditable(false);
}
public void setAppearence()
{
//setBackground(new Color(210,210,218));
totalCostTextField.setText("0");
totalCostTextField.setEditable(false);
totalCostTextField.setHorizontalAlignment(SwingConstants.CENTER);
extraChargesTextField.setText("0");
extraChargesTextField.setHorizontalAlignment(SwingConstants.CENTER);
discountTextField.setText("0");
discountTextField.setHorizontalAlignment(SwingConstants.CENTER);
advanceTextField.setText("0");
advanceTextField.setHorizontalAlignment(SwingConstants.CENTER);
netBalanceTextField.setText("0");
netBalanceTextField.setHorizontalAlignment(SwingConstants.CENTER);
dueTextField.setText("0");
dueTextField.setHorizontalAlignment(SwingConstants.CENTER);


setLayout(new GridLayout(5,3));
setSize(400+20-7,189);
add(totalCostLabel);
add(extraChargesLabel);
add(discountLabel);
add(totalCostTextField);
add(extraChargesTextField);
add(discountInputPanel);
add(netBalanceLabel);
add(advanceLabel);
add(dueLabel);
add(netBalanceTextField);
add(advanceTextField);
add(dueTextField);
add(updateButton);
add(printButton);
add(resetButton);
}
public void printCurrentEntryReceipt()// change krna he to report entry me
{
    try
    {
    java.util.List<Object> printReceiptData=TestReportEntryUI.this.patientEntryModel.getPrintReceiptData();
    PatientEntry patientEntry=(PatientEntry) printReceiptData.get(0);
    java.util.List<PatientTestDetails> patientTestDetailsList=(java.util.List<PatientTestDetails>) printReceiptData.get(1);
        ReceiptPrinterUtility.generateAndPrintReceipt(patientEntry,patientTestDetailsList);
    }catch(BLException blException)
    {
        
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
    }
}



@Override
public void addNotify() {
    super.addNotify();
    
    JRootPane rootPane = this.getRootPane(); 
    if (rootPane != null) {
        InputMap inputMap = rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = rootPane.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_U, InputEvent.ALT_DOWN_MASK), "updateButtonClick");

        actionMap.put("updateButtonClick", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent ev) {
                // MAGIC FIX: Sirf tabhi save button click ho jab Patient Entry panel screen par dikh raha ho!
                if (AccountSectionPanel.this.isShowing()) {
                    updateButton.doClick();
                }
            }
        });
    }

    
}
public void addListeners()
{
extraChargesTextField.addFocusListener(new FocusAdapter(){
public void focusGained(FocusEvent ev)
{
extraChargesTextField.selectAll();
}
});
extraChargesTextField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c))
{
ev.consume();
}
}
});
extraChargesTextField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        discountTextField.requestFocus();
    }
});

discountTypeComboBox.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
     TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();        
    }
});

extraChargesTextField.getDocument().addDocumentListener(new DocumentListener(){
    public void removeUpdate(DocumentEvent ev)
    {
     TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void insertUpdate(DocumentEvent ev)
    {
        TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void changedUpdate(DocumentEvent ev)
    {
        TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
});

discountTextField.addFocusListener(new FocusAdapter(){
public void focusGained(FocusEvent ev)
{
discountTextField.selectAll();
}
});
discountTextField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c))
{
ev.consume();
}
if(ev.getKeyCode()==KeyEvent.VK_ENTER)
{
 advanceTextField.requestFocus();
}
}
});


discountTextField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        advanceTextField.requestFocus();
    }
});


discountTextField.getDocument().addDocumentListener(new DocumentListener(){
    public void removeUpdate(DocumentEvent ev)
    {
     TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void insertUpdate(DocumentEvent ev)
    {
        TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void changedUpdate(DocumentEvent ev)
    {
        TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
});


advanceTextField.addFocusListener(new FocusAdapter(){
public void focusGained(FocusEvent ev)
{
advanceTextField.selectAll();
}
});
advanceTextField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c))
{
ev.consume();
}
}
});
advanceTextField.getDocument().addDocumentListener(new DocumentListener(){
    public void removeUpdate(DocumentEvent ev)
    {
     TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void insertUpdate(DocumentEvent ev)
    {
        TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void changedUpdate(DocumentEvent ev)
    {
        TestReportEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
});
netBalanceTextField.addFocusListener(new FocusAdapter(){
public void focusGained(FocusEvent ev)
{
netBalanceTextField.selectAll();
}
});
netBalanceTextField.addKeyListener(new KeyAdapter(){
public void keyTyped(KeyEvent ev)
{
char c=ev.getKeyChar();
if(!Character.isDigit(c))
{
ev.consume();
}
}
});

resetButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    try
    {
TestReportEntryUI.this.setInitialMode();
    }catch(BLException blException)
{
  JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getMessage());    
}
}
});
//aActionListener(new 
//printButton;
updateButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
   if(patientDetailsPanel.updatePatient()) 
   {
   JOptionPane.showMessageDialog(TestReportEntryUI.this,"patient is upated");
    // int response=JOptionPane.showConfirmDialog(TestReportEntryUI.this,"Would you like to print the report Diectly without Bar code and Header Setting?","Print Receipt",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
try
{
TestReportEntryUI.this.setInitialMode();
}catch(BLException blException)
{
  JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getMessage());    
}

// if(response==JOptionPane.YES_OPTION)





    try
    {            Window parentWindow=SwingUtilities.getWindowAncestor(TestReportEntryUI.this);
            JFrame parentFrame=(JFrame)parentWindow;
           PrintOptionsDialog printOptionsDialog=new PrintOptionsDialog(parentFrame,TestReportEntryUI.this.labNo); 
           printOptionsDialog.fetchData();
                        printOptionsDialog.setVisible(true);
    }catch(BLException blException)
    {
        blException.printStackTrace();
      JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getMessage());

    }

   }
   }

});
printButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        try
        {
            Window parentWindow=SwingUtilities.getWindowAncestor(TestReportEntryUI.this);
            JFrame parentFrame=(JFrame)parentWindow;
           PrintOptionsDialog printOptionsDialog=new PrintOptionsDialog(parentFrame,TestReportEntryUI.this.labNo);
           printOptionsDialog.fetchData();
                        printOptionsDialog.setVisible(true);

        }catch(BLException blException)
{
    blException.printStackTrace();
        JOptionPane.showMessageDialog(TestReportEntryUI.this,blException.getMessage());
    }
// else JOptionPane.showMessageDialog(TestReportEntryUI.this,"aap receipt print krwane ka code likhdo me print krwa dunga");
    }
});
}   
}
class DoctorItem
{
   private int doctorId;
    private String doctorName;
    DoctorItem(int doctorId,String doctorName)
    {
        this.doctorId=doctorId;
        this.doctorName=doctorName;
    }
    public int getDoctorId()
    {
        return this.doctorId;
    }
    public String toString()
    {
        return this.doctorName;
    }
}
// Yeh aapke PatientUI class ke andar rahega
}
