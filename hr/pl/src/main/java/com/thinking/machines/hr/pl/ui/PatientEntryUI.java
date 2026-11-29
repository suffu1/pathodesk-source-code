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


public class PatientEntryUI extends JPanel
{
private PatientDetailsPanel patientDetailsPanel;
private SearchTestNamePanel searchTestNamePanel;
private ChooseTestTablePanel chooseTestTablePanel;
private FinalListTablePanel finalListTablePanel;
private AccountSectionPanel accountSectionPanel;
private PatientEntryModel patientEntryModel;
private PatientEntryChooseTestModel patientEntryChooseTestModel;
private PatientEntryTestToPerformModel patientEntryTestToPerformModel;
private PatientEntryTestNameModel patientEntryTestNameModel;
private PatientEntryManager patientEntryManager;
private TestPackageDetailsManager testPackageDetailsManager;

private JPanel mainPanel;
private CenterPanel centerPanel;
private HeaderPanel headerPanel;
private DoctorMasterUI doctorMasterUI;

private DoctorMasterModel doctorMasterModel;
private int lastLabNo;
private boolean isUpdateMode=false;


public PatientEntryUI(JPanel mainPanel) throws BLException
{
    testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
setBackground(new Color(230, 240, 250));
patientDetailsPanel=new PatientDetailsPanel();
patientEntryTestToPerformModel=PatientEntryTestToPerformModel.getPatientEntryTestToPerformModel();

String moduleGender=PatientEntryUI.this.patientDetailsPanel.genderComboBox.getSelectedItem().toString().toUpperCase();
String moduleAge=PatientEntryUI.this.patientDetailsPanel.ageTextField.getText();
String moduleAgeType=PatientEntryUI.this.patientDetailsPanel.ageTypeComboBox.getSelectedItem().toString().toUpperCase();
patientEntryChooseTestModel=new PatientEntryChooseTestModel(patientEntryTestToPerformModel,moduleGender,moduleAge,moduleAgeType);
patientEntryTestNameModel=new PatientEntryTestNameModel(patientEntryTestToPerformModel);
this.mainPanel=mainPanel;
patientEntryModel=new PatientEntryModel(patientEntryTestToPerformModel);
doctorMasterModel=new DoctorMasterModel();
initComponent();
setAppearence();
addListeners();
setInitialMode();
}
public void loadPatientDataByLabNo(int labNo)
{
    try
    {
    isUpdateMode=true;
    PatientEntryUI.this.accountSectionPanel.saveButton.setText("Update");
   patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
   PatientEntry patientEntry=patientEntryManager.DSGetByLabNo(labNo);
   PatientEntryUI.this.patientDetailsPanel.editPatient(patientEntry);
   patientEntryTestNameModel.populateSelectedTestMasterList(labNo);
   patientEntryTestToPerformModel.populateTestToPerformByLabNo(labNo);
    }catch(BLException blException)
    {
        blException.printStackTrace();
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getMessage());
    }
}
public void setInitialMode()
{
isUpdateMode=false;
patientDetailsPanel.setInitialMode();
searchTestNamePanel.setInitialMode();
chooseTestTablePanel.setInitialMode();
accountSectionPanel.setInitialMode();
finalListTablePanel.setInitialMode();
}
public void initComponent()
{
centerPanel=new CenterPanel();
headerPanel=new HeaderPanel();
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
finalListTablePanel=new FinalListTablePanel();
chooseTestTablePanel=new ChooseTestTablePanel();

searchTestNamePanel=new SearchTestNamePanel();
accountSectionPanel=new AccountSectionPanel();
}public void setAppearence() {
    // 1. Main layout set kiya (10px ka gap de diya dono (left/right) ke beech mein)
    setLayout(new BorderLayout(10, 10)); 
    
    // Thodi si padding de dete hain taaki edges se na chipke
    setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    // ==========================================
    // LEFT PANEL SETUP
    // ==========================================
    JPanel leftPanel = new JPanel();
    leftPanel.setLayout(new BorderLayout(0, 10)); // 10px vertical gap

    // Top: Patient Details (Isko fix 130px height chahiye)
    patientDetailsPanel.setPreferredSize(new Dimension(0, 140)); // Width 0 matlab available poori width lega
    leftPanel.add(patientDetailsPanel, BorderLayout.NORTH);

    // Center: Tables (Bachi hui jagah ko dono tables mein 50-50 baantne ke liye GridLayout theek hai yahan)
    JPanel tablesPanel = new JPanel();
    tablesPanel.setLayout(new GridLayout(2, 1, 0, 10)); 
    tablesPanel.add(chooseTestTablePanel);
    tablesPanel.add(finalListTablePanel);

    // Tables ko left panel ke center mein daal diya taaki wo bachi hui saari jagah le lein
    leftPanel.add(tablesPanel, BorderLayout.CENTER);


    // ==========================================
    // RIGHT PANEL SETUP
    // ==========================================
    JPanel rightPanel = new JPanel();
    rightPanel.setLayout(new BorderLayout(0, 10)); // 10px vertical gap
    rightPanel.setPreferredSize(new Dimension(420, 0)); // Right panel ki fix width 420px kardi

    // Center: Search Test Panel (Upar ki bachi hui saari jagah lega)
    rightPanel.add(searchTestNamePanel, BorderLayout.CENTER);

    // Bottom: Account Section (Isko fix 190px height chahiye)
    accountSectionPanel.setPreferredSize(new Dimension(420, 190));
    rightPanel.add(accountSectionPanel, BorderLayout.SOUTH);


    // ==========================================
    // FINAL ADD TO MAIN PANEL
    // ==========================================
    add(leftPanel, BorderLayout.CENTER); // Left panel ko stretch hone do
    add(rightPanel, BorderLayout.EAST);  // Right panel ko side mein fix rakho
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
dashboardLabel=new JLabel("  PATIENT ENTRY");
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
cardLayout.show(PatientEntryUI.this.mainPanel,"dashboardUI"); 
}
});
}
}
class PatientDetailsPanel extends JPanel implements DoctorMasterUpdateListener
{
private JButton plusButton;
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
private JLabel sampleTypeLabel;

private JTextField dateTextField;
private JTextField labNoTextField;
private JComboBox titleComboBox;
private JTextField patientNameTextField;
private JTextField mobileNoTextField;
private JTextField ageTextField;
private JComboBox ageTypeComboBox;
private JComboBox genderComboBox;
private JComboBox doctorNameComboBox;
private JComboBox sampleTypeComboBox;
private PatientEntry patientEntry;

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
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getMessage());
    }
initComponent();
setAppearence();
addListner();
}
public void setInitialMode()
{
    patientEntry=null;
    lastLabNo = PatientEntryUI.this.patientEntryModel.getLastLabNo();    
    patientDetailsPanel.labNoTextField.setText(String.valueOf(lastLabNo));  
dateChooser.setDate(new Date());
patientNameTextField.setText("");
mobileNoTextField.setText("");
ageTextField.setText("");
titleComboBox.requestFocus();
titleComboBox.setSelectedIndex(0);
ageTypeComboBox.setSelectedIndex(0);
genderComboBox.setSelectedIndex(0);
doctorNameComboBox.setSelectedIndex(-1);
doctorNameComboBox.setPrototypeDisplayValue("it  inshallah");
sampleTypeComboBox.setSelectedIndex(0);
LoadDoctorInDoctorComboBox();
}
public void initComponent()
{
setBackground(new Color(230, 240, 250));
plusButton=new JButton();
plusButton.setIcon(new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/PLUS.png")).getImage().getScaledInstance(17,17,Image.SCALE_SMOOTH)));
dateChooser=new JDateChooser();
dateChooser.setDateFormatString("dd-MM-yyyy");
dateChooser.setDate(new Date());
panel1=new JPanel();
panel2=new JPanel();
panel3=new JPanel();
panel4=new JPanel();
panel5=new JPanel();

doctorPanel=new JPanel();

dateLabel=new JLabel("Date");;
labNoLabel=new JLabel("Lab No.");;
titleLabel=new JLabel("Title");
patientNameLabel=new JLabel("Patient Name");
mobileNoLabel=new JLabel("Mobile No.");
ageLabel=new JLabel("Age");
ageTypeLabel=new JLabel("Age Type");
genderLabel=new JLabel("Gender");
doctorNameLabel=new JLabel("Doctor Name");
sampleTypeLabel=new JLabel("Sample Type");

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

sampleTypeComboBox=new JComboBox();
sampleTypeComboBox.addItem("Blood");
sampleTypeComboBox.addItem("Urine");
sampleTypeComboBox.addItem("Stool");
sampleTypeComboBox.addItem("Sputum");
sampleTypeComboBox.addItem("Semen");
sampleTypeComboBox.addItem("Swab");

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
doctorNameComboBox.setSelectedIndex(-1); 
panel4.add(doctorNameLabel);

doctorPanel.setLayout(new BorderLayout());

doctorPanel.add(doctorNameComboBox,BorderLayout.CENTER);
doctorNameComboBox.setPreferredSize(new Dimension(getWidth()-20,0));
doctorPanel.add(plusButton,BorderLayout.EAST);
plusButton.setPreferredSize(new Dimension(20,0));
panel4.add(doctorPanel);

mobileNoLabel.setHorizontalAlignment(SwingConstants.CENTER);
mobileNoLabel.setVerticalAlignment(SwingConstants.BOTTOM);
panel5.add(mobileNoLabel);
panel5.add(mobileNoTextField);
sampleTypeLabel.setHorizontalAlignment(SwingConstants.CENTER);
sampleTypeLabel.setVerticalAlignment(SwingConstants.BOTTOM);
sampleTypeComboBox.setEditable(true);
panel5.add(sampleTypeLabel);
panel5.add(sampleTypeComboBox);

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
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getMessage());
    }
    
}
public boolean addPatient()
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

String sampleType=sampleTypeComboBox.getSelectedItem().toString().trim();

// totalCostTextField.setText("0");
// extraChargesTextField.setText("0");
// discountTextField.setText("0");
// advanceTextField.setText("0");
// netBalanceTextField.setText("0");
    patientEntry=new PatientEntryImpl(); 
    patientEntry.setTitle(title);
    patientEntry.setPatientName(patientName);
    patientEntry.setMobile(mobileNo);
    patientEntry.setAge(age);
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
    PatientEntryUI.this.patientEntryModel.add(patientEntry,PatientEntryUI.this.patientEntryTestNameModel.getSelectedTestMasterListToAdd(),PatientEntryUI.this.patientEntryTestToPerformModel.getTestToPerformListToAdd());
    PatientEntryUI.this.patientEntryTestNameModel.clearAllList();   //DONE DONE DONE
    PatientEntryUI.this.patientEntryTestToPerformModel.clearAllList();

    return true;
    }catch(BLException blException)
    {
        patientEntry=null;
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getException(property));
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
    blException.printStackTrace();

   }
return false;
 }
    }


public void editPatient(PatientEntry patientEntry)
{
 PatientEntryUI.this.patientDetailsPanel.labNoTextField.setText(String.valueOf(patientEntry.getLabNo()));
 PatientEntryUI.this.patientDetailsPanel.dateChooser.setDate(patientEntry.getCollectionDate());
 PatientEntryUI.this.patientDetailsPanel.titleComboBox.setSelectedItem(patientEntry.getTitle().getDbValue());
 PatientEntryUI.this.patientDetailsPanel.patientNameTextField.setText(patientEntry.getPatientName());
 PatientEntryUI.this.patientDetailsPanel.mobileNoTextField.setText(patientEntry.getMobile());
 PatientEntryUI.this.patientDetailsPanel.ageTextField.setText(String.valueOf(patientEntry.getAge()));
 PatientEntryUI.this.patientDetailsPanel.ageTypeComboBox.setSelectedItem(patientEntry.getAgeType().getDbValue());
 PatientEntryUI.this.patientDetailsPanel.genderComboBox.setSelectedItem(patientEntry.getGender().getDbValue());
//   PatientEntryUI.this.patientDetailsPanel.doctorNameComboBox.setSelectedItem(patientEntry.getDoctorName());
PatientEntryUI.this.patientDetailsPanel.sampleTypeComboBox.setSelectedItem(patientEntry.getSampleType());


 PatientEntryUI.this.accountSectionPanel.totalCostTextField.setText(patientEntry.getTotalCost().toPlainString());
if(PatientEntryUI.this.accountSectionPanel.discountTypeComboBox.getSelectedItem().toString().equals("%"))
{
 PatientEntryUI.this.accountSectionPanel.discountTextField.setText(String.valueOf(patientEntry.getDiscountPercentage()));
}
else
{
     PatientEntryUI.this.accountSectionPanel.discountTextField.setText(patientEntry.getDiscountAmount().toPlainString());
}
 PatientEntryUI.this.accountSectionPanel.extraChargesTextField.setText(patientEntry.getExtraCharges().toPlainString());
 PatientEntryUI.this.accountSectionPanel.advanceTextField.setText(patientEntry.getAdvance().toPlainString());
PatientEntryUI.this.accountSectionPanel.netBalanceTextField.setText(patientEntry.getNetPayable().toPlainString());
 PatientEntryUI.this.accountSectionPanel.dueTextField.setText(patientEntry.getNetBalance().toPlainString());
}

public boolean updatePatient()
{
java.util.Date CollectionDate=dateChooser.getDate();
int labNo=Integer.parseInt(labNoTextField.getText());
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

String sampleType=sampleTypeComboBox.getSelectedItem().toString().trim();

// totalCostTextField.setText("0");
// extraChargesTextField.setText("0");
// discountTextField.setText("0");
// advanceTextField.setText("0");
// netBalanceTextField.setText("0");
    patientEntry=new PatientEntryImpl(); 
    patientEntry.setLabNo(labNo);
    patientEntry.setTitle(title);
    patientEntry.setPatientName(patientName);
    patientEntry.setMobile(mobileNo);
    patientEntry.setAge(age);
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
    PatientEntryUI.this.patientEntryModel.update(patientEntry,PatientEntryUI.this.patientEntryTestNameModel.getSelectedTestMasterListToAdd(),PatientEntryUI.this.patientEntryTestNameModel.getSelectedTestMasterListToDelete(),PatientEntryUI.this.patientEntryTestToPerformModel.getTestToPerformListToAdd(),PatientEntryUI.this.patientEntryTestToPerformModel.getTestToPerformListToDelete());

PatientEntryUI.this.patientEntryTestNameModel.clearAllList();
PatientEntryUI.this.patientEntryTestToPerformModel.clearAllList();
    return true;
    }catch(BLException blException)
    {
        patientEntry=null;
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getException(property));
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
    blException.printStackTrace();

   }
return false;
 }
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

if(PatientEntryUI.this.accountSectionPanel.totalCostTextField.getText().length()!=0) totalCost=new BigDecimal(PatientEntryUI.this.accountSectionPanel.totalCostTextField.getText());
 if(PatientEntryUI.this.accountSectionPanel.extraChargesTextField.getText().length()!=0)extraCharges=new BigDecimal(PatientEntryUI.this.accountSectionPanel.extraChargesTextField.getText());
 if(PatientEntryUI.this.accountSectionPanel.discountTextField.getText().length()!=0)discountPercentage=Integer.parseInt(PatientEntryUI.this.accountSectionPanel.discountTextField.getText());
 if(PatientEntryUI.this.accountSectionPanel.advanceTextField.getText().length()!=0) advanceAmount=new BigDecimal(PatientEntryUI.this.accountSectionPanel.advanceTextField.getText());
 if(PatientEntryUI.this.accountSectionPanel.discountTextField.getText().length()!=0) discountAmount=new BigDecimal(PatientEntryUI.this.accountSectionPanel.discountTextField.getText());



BigDecimal grossAmount=totalCost.add(extraCharges);

if(PatientEntryUI.this.accountSectionPanel.discountTypeComboBox.getSelectedItem().toString().equals("%"))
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
if(netBalance.signum()==-1) PatientEntryUI.this.accountSectionPanel.netBalanceTextField.setText("0");
else PatientEntryUI.this.accountSectionPanel.netBalanceTextField.setText(String.valueOf(netBalance));
 dueAmount=netBalance.subtract(advanceAmount);
 if(dueAmount.signum()==-1)PatientEntryUI.this.accountSectionPanel.dueTextField.setText("0");
 else PatientEntryUI.this.accountSectionPanel.dueTextField.setText(String.valueOf(dueAmount));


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
ageTextField.addFocusListener(new FocusAdapter(){ 
    public void focusLost(FocusEvent ev)
    {
        String ageText=ageTextField.getText();
        if(ageText.isEmpty()==false)
        {
        PatientEntryUI.this.patientEntryChooseTestModel.setModuleAge(ageTextField.getText().toUpperCase());    
        }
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


genderComboBox.addItemListener(new ItemListener(){
    public void itemStateChanged(ItemEvent ev)
    {
        if(ev.getStateChange()==ItemEvent.SELECTED){
            String selectedGender=ev.getItem().toString();
        PatientEntryUI.this.patientEntryChooseTestModel.setModuleGender(selectedGender.toUpperCase(),Integer.parseInt(ageTextField.getText()));
            
        }
    }
});

ageTextField.addActionListener(new ActionListener(){
   public void actionPerformed(ActionEvent ev)
   {
      int age=Integer.parseInt(ageTextField.getText()); 
      String gender=genderComboBox.getSelectedItem().toString().toUpperCase();
        PatientEntryUI.this.patientEntryChooseTestModel.setModuleGender(gender,age);
   } 
});


ageTypeComboBox.addItemListener(new ItemListener(){
    public void itemStateChanged(ItemEvent ev)
    {
        if(ev.getStateChange()==ItemEvent.SELECTED){
            String selectedAgeType=ev.getItem().toString();
        PatientEntryUI.this.patientEntryChooseTestModel.setModuleAgeType(selectedAgeType.toUpperCase());
            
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

doctorNameComboBox.addKeyListener(new KeyAdapter(){
    public void keyPressed(KeyEvent ev)
    {
        if(ev.getKeyCode()==KeyEvent.VK_ENTER)
        {
            if(genderComboBox.isPopupVisible())
            {
                genderComboBox.setPopupVisible(false);
            }else
            {
                sampleTypeComboBox.requestFocus();
            }
        }
    }
});



editorComponent=sampleTypeComboBox.getEditor().getEditorComponent();
editorComponent.addKeyListener(new KeyListener(){
public void keyPressed(KeyEvent ev)
{
if(ev.getKeyCode()==KeyEvent.VK_ENTER)
{
if(sampleTypeComboBox.isPopupVisible())
{
sampleTypeComboBox.setPopupVisible(false);
}
else
{
searchTestNamePanel.searchTestNameTextField.requestFocus();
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

plusButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{   
JFrame parentFrame=(JFrame)SwingUtilities.getWindowAncestor(PatientEntryUI.this);
PatientEntryUI.this.doctorMasterUI=new DoctorMasterUI(parentFrame);
PatientEntryUI.this.doctorMasterUI.setVisible(true); 
}
});

}
}
class SearchTestNamePanel extends JPanel
{
private JLabel searchTestNameLabel;
private JTextField searchTestNameTextField;
private JTable testNameTable;
private JScrollPane scrollPane;
private JPanel panel1;
private JPopupMenu suggestionMenu;
private JLabel selectPackageLabel;
SearchTestNamePanel()
{
initComponent();
setAppearence();
addListeners();
}
public void setInitialMode()
{
searchTestNameTextField.setText("");
PatientEntryUI.this.patientEntryTestNameModel.clearSelectedTestName();
}
public void initComponent()
{
selectPackageLabel=new JLabel("<HTML><u>Select Package</u></HTML>");
selectPackageLabel.setOpaque(true);
suggestionMenu=new JPopupMenu();
searchTestNameLabel=new JLabel("Search Test Name");
searchTestNameTextField=new JTextField();
searchTestNameTextField.setFont(new Font("Verdana",Font.PLAIN,15));
searchTestNameTextField.setEditable(true);

testNameTable=new JTable(PatientEntryUI.this.patientEntryTestNameModel);//yaha table wali class ka object aayega
testNameTable.setRowHeight(30);
testNameTable.setFont(new Font("SansSarif",Font.PLAIN,15));
scrollPane=new JScrollPane(testNameTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
panel1=new JPanel();
}
public void setAppearence()
{
    suggestionMenu.setOpaque(true);
    Font menuFont=new Font("SansSerif",Font.BOLD,15);
    Color skyBlueColor=new Color(250,248,230);
     suggestionMenu.setBackground(skyBlueColor);
     suggestionMenu.setBorder(BorderFactory.createLineBorder(Color.GRAY,1));
    
JTableHeader tableHeader=testNameTable.getTableHeader();
DefaultTableCellRenderer customRenderer0= (DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
customRenderer0.setHorizontalAlignment(JLabel.LEFT);

Border originalBorder=UIManager.getBorder("TableHeader.cellBorder");

if(originalBorder==null)
{
        originalBorder=BorderFactory.createLineBorder(Color.GRAY);
}

Border paddingBorder=BorderFactory.createEmptyBorder(0,10,0,0);
customRenderer0.setBorder(BorderFactory.createCompoundBorder(originalBorder,paddingBorder));
testNameTable.getColumnModel().getColumn(1).setHeaderRenderer(customRenderer0);

testNameTable.getTableHeader().setResizingAllowed(false);
testNameTable.getTableHeader().setReorderingAllowed(false);
testNameTable.getTableHeader().setFont(new Font("Sans-serif",Font.BOLD,15));
testNameTable.getColumnModel().getColumn(0).setPreferredWidth(0);
testNameTable.getColumnModel().getColumn(1).setPreferredWidth(210);
testNameTable.getColumnModel().getColumn(2).setPreferredWidth(30);
testNameTable.getColumnModel().getColumn(3).setPreferredWidth(20);

setBackground(new Color(230, 240, 250));
searchTestNameLabel.setOpaque(true);
searchTestNameLabel.setBackground(new Color(230, 240, 250));
searchTestNameLabel.setVerticalAlignment(SwingConstants.BOTTOM);
selectPackageLabel.setVerticalAlignment(SwingConstants.BOTTOM);
selectPackageLabel.setBackground(new Color(230, 240, 250));
JPanel panel0=new JPanel();
panel0.setLayout(new GridLayout(1,2));
searchTestNameLabel.setHorizontalAlignment(SwingConstants.LEFT);
panel0.add(searchTestNameLabel);
selectPackageLabel.setHorizontalAlignment(SwingConstants.RIGHT);
panel0.add(selectPackageLabel);
panel1.setLayout(new GridLayout(2,1));
panel1.add(panel0);
searchTestNameTextField.setSize(340,30);
panel1.add(searchTestNameTextField);
panel1.setPreferredSize(new Dimension(300,55));
scrollPane.getViewport().setBackground(new Color(250,248,230));
setLayout(new BorderLayout());
add(panel1,BorderLayout.NORTH);
add(scrollPane,BorderLayout.CENTER);
}
public void loadTestNameAndParameter(TestMaster testMaster)
{
    try
    {
PatientEntryUI.this.patientEntryTestNameModel.putTestNameAndParameter(new TestNameItem(testMaster.getTestId(),testMaster.getTestName(),testMaster.getCost(),false));

BigDecimal previousTotalAmount=new BigDecimal(PatientEntryUI.this.accountSectionPanel.totalCostTextField.getText());
        BigDecimal totalAmount=testMaster.getCost().add(previousTotalAmount);
        PatientEntryUI.this.accountSectionPanel.totalCostTextField.setText(totalAmount.toString());
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();

    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getMessage());
    }
    }
private void fetchAndShowData()
{
    suggestionMenu.setVisible(false);
    suggestionMenu.removeAll();
String typedText=searchTestNameTextField.getText().trim();
    if(typedText.isEmpty()){
        suggestionMenu.setVisible(false);
        return;
    }
    boolean matchFound=false;
    try
    {
java.util.List<TestMaster> matchedTests=PatientEntryUI.this.patientEntryTestNameModel.getTestNameBySearchName(typedText);
 for(TestMaster testObject : matchedTests)
 {
    JMenuItem item=new JMenuItem(testObject.getTestName());
    item.setFont(new Font("SansSarif",Font.BOLD,15));
    item.setOpaque(true);
    item.setBackground(new Color(230, 240, 250));
    item.setForeground(Color.BLACK);
    item.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
    item.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            searchTestNameTextField.setText("");
               suggestionMenu.setVisible(false);
              loadTestNameAndParameter(testObject);
              
int lastRowIndex=testNameTable.getRowCount()-1;
if(lastRowIndex>=0)
{
    testNameTable.setRowSelectionInterval(lastRowIndex,lastRowIndex);
}

        }
    });item.addKeyListener(new KeyAdapter(){
    public void keyPressed(KeyEvent ev) {
        if(ev.getKeyCode() == KeyEvent.VK_ENTER) {
            // MAGIC FIX: Pata lagao ki 'Visually' kaunsa item highlighted hai
            MenuElement[] path = MenuSelectionManager.defaultManager().getSelectedPath();
            if (path != null && path.length > 0 && path[path.length - 1] instanceof JMenuItem) {
                JMenuItem highlightedItem = (JMenuItem) path[path.length - 1];
                highlightedItem.doClick();
            } else {
                item.doClick(); // Fallback
            }
        }
        else if(ev.getKeyCode() == KeyEvent.VK_UP) {
            // Check karo ki kya first item par UP arrow dabaya hai
            MenuElement[] path = MenuSelectionManager.defaultManager().getSelectedPath();
            if (path != null && path.length > 0 && path[path.length - 1] instanceof JMenuItem) {
                JMenuItem highlightedItem = (JMenuItem) path[path.length - 1];
                if(suggestionMenu.getComponentZOrder(highlightedItem) == 0) {
                    MenuSelectionManager.defaultManager().clearSelectedPath();
                    searchTestNameTextField.requestFocus(); // Wapas text field mein jao
                }
            }
        }
    }
});
    suggestionMenu.add(item);
 }
 if(!matchedTests.isEmpty())
 {
    suggestionMenu.setPreferredSize(null);
    Dimension naturalSize=suggestionMenu.preferredSize();
    naturalSize.width=searchTestNameTextField.getWidth();
    suggestionMenu.setPreferredSize(naturalSize);
         suggestionMenu.setPopupSize(searchTestNameTextField.getWidth(),suggestionMenu.getPreferredSize().height);
suggestionMenu.show(searchTestNameTextField,0,searchTestNameTextField.getHeight());
searchTestNameTextField.requestFocus();
 }else
 {
    suggestionMenu.setVisible(false);
 }

    }catch(Exception e)
    {
e.printStackTrace();
    }
}
public void addListeners()
{
    selectPackageLabel.addMouseListener(new MouseAdapter(){
public void mouseClicked(MouseEvent ev)
    {
        JFrame parentFrame=(JFrame) SwingUtilities.getWindowAncestor(PatientEntryUI.this);
PackageSelectionDialog dialog=new PackageSelectionDialog(parentFrame);
Point p=selectPackageLabel.getLocationOnScreen();
dialog.setLocation(p.x-150,p.y+selectPackageLabel.getHeight());
dialog.setVisible(true);        
    }
    
    });
    testNameTable.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent ev)
        {
            int row=testNameTable.rowAtPoint(ev.getPoint());
            int column=testNameTable.columnAtPoint(ev.getPoint());
            if(column==3)
            {try
            {
                TestNameItem testNameItem=PatientEntryUI.this.patientEntryTestNameModel.getTestNameItemAt(row);
                PatientEntryUI.this.patientEntryTestNameModel.deleteSelectedTestMaster(testNameItem);

                BigDecimal previousTotalAmount=new BigDecimal(PatientEntryUI.this.accountSectionPanel.totalCostTextField.getText());
        BigDecimal totalAmount=previousTotalAmount.subtract(testNameItem.getRate()); 
        PatientEntryUI.this.accountSectionPanel.totalCostTextField.setText(totalAmount.toString());
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();

                if(testNameItem.getIsPackage())
              {
                  java.util.List<TestPackageDetails> testPackageDetailsList=testPackageDetailsManager.DSGetByPackageCode(testNameItem.getId());
                 testPackageDetailsList.forEach((testPackageDetails)->{
                 PatientEntryUI.this.patientEntryTestToPerformModel.deleteTestParametersByTestId(testPackageDetails.getTestMasterId());      
                 });
              }
              else
              {
                 PatientEntryUI.this.patientEntryTestToPerformModel.deleteTestParametersByTestId(testNameItem.getId());
                PatientEntryUI.this.patientEntryChooseTestModel.clearFetchedParameters();
                }

               
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
            }
            }
        }
    });
testNameTable.getSelectionModel().addListSelectionListener(new ListSelectionListener(){
    public void valueChanged(ListSelectionEvent ev)
    {
        try
        {
        int selectedRow=testNameTable.getSelectedRow();
        if(selectedRow==-1) return;
        int testId=PatientEntryUI.this.patientEntryTestNameModel.getTestNameItemAt(selectedRow).getId();
      PatientEntryUI.this.patientEntryChooseTestModel.fetchParameters(testId);
        }catch(BLException blException)
        {
            JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
        }
        }
});searchTestNameTextField.addKeyListener(new KeyAdapter(){
    public void keyPressed(KeyEvent ev) {
        
        // 1. Agar Enter Dabaya
        if(ev.getKeyCode() == KeyEvent.VK_ENTER) {
            if(suggestionMenu.isVisible() && suggestionMenu.getComponentCount() > 0) {
                MenuElement[] path = MenuSelectionManager.defaultManager().getSelectedPath();
                if (path != null && path.length > 0 && path[path.length - 1] instanceof JMenuItem) {
                    ((JMenuItem) path[path.length - 1]).doClick();
                } else {
                    ((JMenuItem)suggestionMenu.getComponent(0)).doClick();
                }
            }
        }
        
        // 2. Agar Down Arrow Dabaya
        else if (ev.getKeyCode() == KeyEvent.VK_DOWN) {
            if(suggestionMenu.isVisible() && suggestionMenu.getComponentCount() > 0) {
                MenuElement[] path = MenuSelectionManager.defaultManager().getSelectedPath();
                int currentIndex = -1;
                if (path != null && path.length > 0 && path[path.length - 1] instanceof JMenuItem) {
                    // MAGIC FIX YAHAN HAI: (JMenuItem) se cast kar diya
                    currentIndex = suggestionMenu.getComponentZOrder((JMenuItem) path[path.length - 1]);
                }
                int nextIndex = currentIndex + 1;
                if (nextIndex < suggestionMenu.getComponentCount()) {
                    MenuSelectionManager.defaultManager().setSelectedPath(
                        new MenuElement[]{suggestionMenu, (JMenuItem) suggestionMenu.getComponent(nextIndex)}
                    );
                }
                ev.consume();
            }
        }
        
        // 3. Agar Up Arrow Dabaya
        else if (ev.getKeyCode() == KeyEvent.VK_UP) {
            if(suggestionMenu.isVisible() && suggestionMenu.getComponentCount() > 0) {
                MenuElement[] path = MenuSelectionManager.defaultManager().getSelectedPath();
                int currentIndex = -1;
                if (path != null && path.length > 0 && path[path.length - 1] instanceof JMenuItem) {
                    // MAGIC FIX YAHAN BHI HAI: (JMenuItem) se cast kar diya
                    currentIndex = suggestionMenu.getComponentZOrder((JMenuItem) path[path.length - 1]);
                }
                int prevIndex = currentIndex - 1;
                if (prevIndex >= 0) {
                    MenuSelectionManager.defaultManager().setSelectedPath(
                        new MenuElement[]{suggestionMenu, (JMenuItem) suggestionMenu.getComponent(prevIndex)}
                    );
                } else {
                    MenuSelectionManager.defaultManager().clearSelectedPath();
                }
                ev.consume();
            }
        }
    }
});
    searchTestNameTextField.getDocument().addDocumentListener(new DocumentListener(){
    public void insertUpdate(DocumentEvent e)
    {
        fetchAndShowData();
    }
    public void removeUpdate(DocumentEvent e)
    {
        fetchAndShowData();
    }
    public void changedUpdate(DocumentEvent e)
    {
        fetchAndShowData();
    }
    });
}
}
class ChooseTestTablePanel extends JPanel
{
private JLabel chooseTestLabel;
private JCheckBox selectAllCheckBox;
private JLabel selectAllLabel;
private JTable chooseTestTable;
private JScrollPane scrollPane;
ChooseTestTablePanel()
{
initComponent();
setAppearence();
addListeners();
}
public void setInitialMode()
{
    PatientEntryUI.this.patientEntryChooseTestModel.clearFetchedParameters();
    selectAllCheckBox.setSelected(false);
}
public void initComponent()
{
selectAllCheckBox=new JCheckBox();
selectAllLabel=new JLabel("Select All");
chooseTestLabel=new JLabel("Choose Test");
chooseTestTable=new JTable(patientEntryChooseTestModel);// yaha pr jo test choose kiya gaya he uske test containsts aayyne jese  liver function test, to sari field yaha ajayegi uska object aayge yaha
scrollPane=new JScrollPane(chooseTestTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
}
public void setAppearence()
{
JTableHeader tableHeader=chooseTestTable.getTableHeader();
tableHeader.setResizingAllowed(false);
tableHeader.setReorderingAllowed(false);
tableHeader.setFont(new Font("SansSerif",Font.BOLD,16));
DefaultTableCellRenderer headerRenderer=(DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
headerRenderer.setHorizontalAlignment(JLabel.LEFT);
Border originalBorder=UIManager.getBorder("TableHeader.cellBorder");
if(originalBorder==null)
{
    originalBorder=BorderFactory.createLineBorder(Color.GRAY);
}
Border paddingBorder=BorderFactory.createEmptyBorder(0,10,0,0);
headerRenderer.setBorder(BorderFactory.createCompoundBorder(originalBorder,paddingBorder));

chooseTestTable.getColumnModel().getColumn(0).setPreferredWidth(2);
chooseTestTable.getColumnModel().getColumn(1).setPreferredWidth(500);
chooseTestTable.getColumnModel().getColumn(2).setPreferredWidth(200);
chooseTestTable.getColumnModel().getColumn(3).setPreferredWidth(150);
chooseTestTable.setRowHeight(30);
chooseTestTable.setFont(new Font("SansSarif",Font.PLAIN,16));


Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
chooseTestLabel.setHorizontalAlignment(SwingConstants.CENTER);
chooseTestLabel.setFont(new Font("Verdana",Font.PLAIN,14));
chooseTestLabel.setForeground(Color.WHITE);
chooseTestLabel.setBackground(new Color(30,30,70));
chooseTestLabel.setOpaque(true);

JPanel chooseTestLabelPanel=new JPanel();
JPanel selectAllPanel=new JPanel();
chooseTestLabelPanel.setPreferredSize(new Dimension(0,22));
chooseTestLabelPanel.setBackground(new Color(30,30,70));
selectAllCheckBox.setMargin(new java.awt.Insets(0, 0, 0, 0));
selectAllPanel.add(selectAllCheckBox);
selectAllPanel.add(selectAllLabel);
selectAllPanel.setBackground(new Color(30,30,70));
selectAllPanel.setPreferredSize(new Dimension(0,20));
chooseTestLabelPanel.setLayout(null);
selectAllPanel.setBounds(0,-1,100,20);
chooseTestLabel.setBounds(420,1,100,20);
chooseTestLabelPanel.add(selectAllPanel);
selectAllLabel.setForeground(Color.WHITE);
selectAllLabel.setFont(new Font("Verdana",Font.PLAIN,14));
chooseTestLabelPanel.add(chooseTestLabel);
scrollPane.getViewport().setBackground(new Color(250,248,230));

setLayout(new BorderLayout());
add(chooseTestLabelPanel,BorderLayout.NORTH);
add(scrollPane,BorderLayout.CENTER);
}
public void addListeners()
{
    selectAllCheckBox.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            boolean isSelected=selectAllCheckBox.isSelected();
            int i=0;
            if(isSelected)
            {
            try
            {
           for(i=0;true;i++) PatientEntryUI.this.patientEntryChooseTestModel.setValueAt(true,i,0);
           
            }catch(Exception e)
            {
                if(i==0) selectAllCheckBox.setSelected(false);
            }
            }
            else
            {

            try
            {
           for( i=0;true;i++) PatientEntryUI.this.patientEntryChooseTestModel.setValueAt(false,i,0);
            }catch(Exception e)
            {
            }
                
            }
        }
    });
}
}
class FinalListTablePanel extends JPanel
{
private JLabel finalListOfTestLabel;
private JTable finalListTestTable;
private JScrollPane scrollPane;
FinalListTablePanel()
{
setInitialMode();
initComponent();
setAppearence();
addListeners();
}
public void setInitialMode()
{
    PatientEntryUI.this.patientEntryTestToPerformModel.clearTestToPerformList();
}
public void initComponent()
{
finalListOfTestLabel=new JLabel("Test To Perform");
finalListTestTable=new JTable(patientEntryTestToPerformModel);// yaha pr object aayega jis object me final list ki definations he
}
public void setAppearence()
{
JTableHeader tableHeader = finalListTestTable.getTableHeader();
tableHeader.setFont(new Font("SansSerif",Font.BOLD,16));
tableHeader.setResizingAllowed(false);
tableHeader.setReorderingAllowed(false);

DefaultTableCellRenderer headerRenderer=(DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
headerRenderer.setHorizontalAlignment(JLabel.LEFT);

finalListTestTable.getColumnModel().getColumn(0).setPreferredWidth(20);
finalListTestTable.getColumnModel().getColumn(1).setPreferredWidth(330);
finalListTestTable.getColumnModel().getColumn(2).setPreferredWidth(130);
finalListTestTable.getColumnModel().getColumn(3).setPreferredWidth(130);
finalListTestTable.getColumnModel().getColumn(4).setPreferredWidth(130);
finalListTestTable.getColumnModel().getColumn(5).setPreferredWidth(30);


finalListTestTable.setFont(new Font("SansSarif",Font.PLAIN,16));
finalListTestTable.setRowHeight(30);


Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
finalListOfTestLabel.setForeground(Color.WHITE);
finalListOfTestLabel.setHorizontalAlignment(SwingConstants.CENTER);
finalListOfTestLabel.setFont(new Font("Verdana",Font.PLAIN,14));
scrollPane=new JScrollPane(finalListTestTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
scrollPane.getViewport().setBackground(new Color(250,248,230));
finalListOfTestLabel.setPreferredSize(new Dimension(d.width-600-30+5-20,22));
finalListOfTestLabel.setBackground(new Color(30,30,70));
finalListOfTestLabel.setOpaque(true);	
setLayout(new BorderLayout());
add(finalListOfTestLabel,BorderLayout.NORTH);
add(scrollPane,BorderLayout.CENTER);

}
public void addListeners()
{
    finalListTestTable.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent ev)
    {
        int row=  finalListTestTable.rowAtPoint(ev.getPoint());
        int column=finalListTestTable.columnAtPoint(ev.getPoint());
        if(column==5)
        {
            try
            {
          TestParameters testParameter=PatientEntryUI.this.patientEntryTestToPerformModel.getTestParametersAt(row);
          PatientEntryUI.this.patientEntryTestToPerformModel.deleteTestParameter(testParameter);     
          PatientEntryUI.this.patientEntryChooseTestModel.fireTableDataChanged();           
            }catch(BLException blException)
            {
                JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
            }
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
private JButton saveButton;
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
    saveButton.setText("Save");
totalCostTextField.setText("0");
extraChargesTextField.setText("0");
discountTextField.setText("0");
advanceTextField.setText("0");
netBalanceTextField.setText("0");
dueTextField.setText("0");
}
public void initComponent()
{
discountTypeComboBox=new JComboBox<>(new String[]{"%","₹"});
discountTypeComboBox.setFont(new Font("Verdana",Font.PLAIN,14));
discountTypeComboBox.setBorder(BorderFactory.createEmptyBorder());

discountLabel=new JLabel("Discount");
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
saveButton=new JButton("Save");
saveButton.setFont(new Font("Verdana",Font.PLAIN,16));
saveButton.setForeground(Color.WHITE);
saveButton.setBackground(new Color(30,30,70));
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
advanceLabel=new JLabel("Advance");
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
add(saveButton);
add(printButton);
add(resetButton);
}
public void printCurrentEntryReceipt()
{
    try
    {
    java.util.List<Object> printReceiptData=PatientEntryUI.this.patientEntryModel.getPrintReceiptData();
    PatientEntry patientEntry=(PatientEntry) printReceiptData.get(0);
    java.util.List<PatientTestDetails> patientTestDetailsList=(java.util.List<PatientTestDetails>) printReceiptData.get(1);
        ReceiptPrinterUtility.generateAndPrintReceipt(patientEntry,patientTestDetailsList);
    }catch(BLException blException)
    {
        
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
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

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.ALT_DOWN_MASK), "saveButtonClick");

        actionMap.put("saveButtonClick", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent ev) {
                // MAGIC FIX: Sirf tabhi save button click ho jab Patient Entry panel screen par dikh raha ho!
                if (AccountSectionPanel.this.isShowing()) {
                    saveButton.doClick();
                }
            }
        });
    }

        if (rootPane != null) {
        InputMap inputMap = rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = rootPane.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.ALT_DOWN_MASK), "resetButtonClick");

        actionMap.put("resetButtonClick", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent ev) {
                // MAGIC FIX: Sirf tabhi save button click ho jab Patient Entry panel screen par dikh raha ho!
                if (AccountSectionPanel.this.isShowing()) {
                    resetButton.doClick();
                }
            }
        });
    }
        if (rootPane != null) {
        InputMap inputMap = rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = rootPane.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.ALT_DOWN_MASK), "printButtonClick");

        actionMap.put("printButtonClick", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent ev) {
                // MAGIC FIX: Sirf tabhi save button click ho jab Patient Entry panel screen par dikh raha ho!
                if (AccountSectionPanel.this.isShowing()) {
                    printButton.doClick();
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
     PatientEntryUI.this.patientDetailsPanel.updateBillingValue();        
    }
});

extraChargesTextField.getDocument().addDocumentListener(new DocumentListener(){
    public void removeUpdate(DocumentEvent ev)
    {
     PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void insertUpdate(DocumentEvent ev)
    {
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void changedUpdate(DocumentEvent ev)
    {
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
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
     PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void insertUpdate(DocumentEvent ev)
    {
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void changedUpdate(DocumentEvent ev)
    {
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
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
     PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void insertUpdate(DocumentEvent ev)
    {
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
    }
    public void changedUpdate(DocumentEvent ev)
    {
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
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
PatientEntryUI.this.setInitialMode();
}
});
//aActionListener(new 
//printButton;
// WHEN_IN_FOCUSED_WINDOW use karne se window me kahin bhi focus ho, shortcut kaam karega
// JComponent.WHEN_IN_FOCUSED_WINDOW ke sath panel ka root pane extract karein
saveButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    if(PatientEntryUI.this.isUpdateMode==false)
{
   if(patientDetailsPanel.addPatient()) 
   {
   JOptionPane.showMessageDialog(PatientEntryUI.this,"patient is added with lab No. "+lastLabNo);
 PatientEntryUI.this.setInitialMode();
     int response=JOptionPane.showConfirmDialog(PatientEntryUI.this,"Would you like to print the receipt?","Print Receipt",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

if(response==JOptionPane.YES_OPTION)
{
    printCurrentEntryReceipt();
}
}
}else
{
   if(patientDetailsPanel.updatePatient()) 
   {
PatientEntryUI.this.isUpdateMode=false;
   JOptionPane.showMessageDialog(PatientEntryUI.this,"patient is updated with lab No. ");
    int response=JOptionPane.showConfirmDialog(PatientEntryUI.this,"Would you like to print the receipt?","Print Receipt",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
PatientEntryUI.this.setInitialMode();
if(response==JOptionPane.YES_OPTION)
{
    printCurrentEntryReceipt();
}
}
}
}
});
printButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        try
        {
        ReceiptPrinterUtility.generateAndPrintReceipt(null,null);
        }catch(BLException blException)
        {
            
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
        }
//         if(patientDetailsPanel.patientEntry==null)JOptionPane.showMessageDialog(PatientEntryUI.this,"please");
// else JOptionPane.showMessageDialog(PatientEntryUI.this,"aap receipt print krwane ka code likhdo me print krwa dunga");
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
private class PackageSelectionDialog extends JDialog {
    
    private JComboBox packageComboBox;
    private JButton btnAddPackage;
    private TestPackageManager testPackageManager;
    private java.util.List<TestPackage> testPackageList;

public PackageSelectionDialog(JFrame parentFrame) {
         
    super(parentFrame, "Select Lab Package", true);
    try
    { 
    testPackageManager=TestPackageManagerImpl.getTestPackageManager();
     }catch(BLException blException)
     {
        
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
     }
     testPackageManager.addTestPackageUpdateListener(new TestPackageUpdateListener(){
        public void onPackageUpdated()
        {
            fetchPackageInComboBox();
        }
    });
    // 1. Sleek Borderless Look
    setUndecorated(true); 
    setSize(320, 160); // Size thodi badi kar di taaki box khula-khula lage
    setLayout(new BorderLayout()); // Layout update for Header & Content
    
    // --- 2. HEADER PANEL (Your Theme Blue Color) ---
    JPanel headerPanel = new JPanel(new BorderLayout());
    // Yahan apna application wala RGB code daal lijiye. (Example: Dark Blue)
headerPanel.setBackground(new Color(30, 30, 70));
    headerPanel.setPreferredSize(new Dimension(320, 35));

    // Header Title (White text so it shines on blue)
    JLabel lblTitle = new JLabel("  Select Lab Package");
    lblTitle.setForeground(Color.WHITE);
    lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
    headerPanel.add(lblTitle, BorderLayout.WEST);

    // Cross Button (X) - White Color
    JButton btnClose = new JButton("X");
    btnClose.setForeground(Color.WHITE);
    btnClose.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnClose.setFocusPainted(false);
    btnClose.setBorderPainted(false);
    btnClose.setContentAreaFilled(false);
    btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btnClose.addActionListener(e -> dispose());
    headerPanel.add(btnClose, BorderLayout.EAST);
    // ----------------------------------------------

    // --- 3. MAIN CONTENT PANEL ---
    // Content panel ka background normal White/Off-white rakha hai
    JPanel contentPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 25));
    contentPanel.setBackground(new Color(230, 240, 250));
contentPanel.setOpaque(true);
    JLabel lblChoose = new JLabel("Choose Package:");
    lblChoose.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    
    // JComboBox Size & Font Update
    packageComboBox = new JComboBox();
   fetchPackageInComboBox();
    packageComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    // Yeh line aapke Combo Box ko lamba aur chauda karegi (Width: 180, Height: 30)
    packageComboBox.setPreferredSize(new Dimension(180, 30)); 

    // Add Button (Themed Blue)
    btnAddPackage = new JButton("Add");
    btnAddPackage.setBackground(new Color(0, 102, 204)); // Bright Blue button
    btnAddPackage.setForeground(Color.WHITE); // White text
    btnAddPackage.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnAddPackage.setFocusPainted(false);
    btnAddPackage.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Add Button Action (Aapka DB add karne ka logic)    //DONE DONE DONE
    btnAddPackage.addActionListener(e -> {
 TestPackageItem testPackageItem=(TestPackageItem)packageComboBox.getSelectedItem();
try
{
        PatientEntryUI.this.patientEntryTestNameModel.putTestPackageAndTestToPerform(new TestNameItem(testPackageItem.getCode(),testPackageItem.toString(),testPackageItem.getRate(),true));
        PatientEntryUI.this.patientEntryChooseTestModel.fireTableDataChanged();
        BigDecimal previousTotalAmount=new BigDecimal(PatientEntryUI.this.accountSectionPanel.totalCostTextField.getText());
        BigDecimal totalAmount=testPackageItem.getRate().add(previousTotalAmount);
        PatientEntryUI.this.accountSectionPanel.totalCostTextField.setText(totalAmount.toString());
        PatientEntryUI.this.patientDetailsPanel.updateBillingValue();
}catch(BLException blException)
{
    
   if(blException.hasExceptions())
   {
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getException(property));
        System.out.println(blException.getException(property));
        blException.printStackTrace();
    });
    if(blException.hasGenericException()) JOptionPane.showMessageDialog(PatientEntryUI.this,blException.getGenericException());
    blException.printStackTrace();
    }
}
        dispose();

    });

    // Content Panel mein sab add kar diya
    contentPanel.setLayout(null);
packageComboBox.setBounds(10,30,300,30);
btnAddPackage.setBounds(110 ,78,80,25);
    contentPanel.add(packageComboBox);
    contentPanel.add(btnAddPackage);
    // ----------------------------------------------

    // Dono panels ko Dialog mein fix kar diya
    add(headerPanel, BorderLayout.NORTH);
    add(contentPanel, BorderLayout.CENTER);
    
    // Custom Border de di taaki popup hawa mein na tairta hua lage
    getRootPane().setBorder(BorderFactory.createLineBorder(new Color(0, 51, 102), 2));
}

    public void fetchPackageInComboBox()
    {
        try
        {
testPackageList=testPackageManager.DSGetAll();
        }catch(BLException blException)
    {
    }
    packageComboBox.removeAllItems();
testPackageList.forEach((testPackage)->{ 
 if(testPackage.getIsActive())   
 { 
 packageComboBox.addItem(new TestPackageItem(testPackage.getCode(),testPackage.getTitle(),testPackage.getPackageRate()));
    }
    });
     }
     private class TestPackageItem
{
    private int code;
    private String title;
    private BigDecimal rate;
    public TestPackageItem(int code,String title,BigDecimal rate)
    {
        this.code=code;
        this.title=title;
        this.rate=rate;
    }
    public int getCode()
    {
        return this.code;
    }
    public String toString()
    {
        return this.title;
    }
    public BigDecimal getRate()
    {
        return this.rate;
    }
}
}
}
