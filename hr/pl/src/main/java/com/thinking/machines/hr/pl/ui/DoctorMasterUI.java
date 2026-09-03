package com.thinking.machines.hr.pl.ui; 
import com.toedter.calendar.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;

import java.awt.*;
import java.text.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.math.*;
class DoctorMasterUI extends JDialog
{
private HeaderPanel headerPanel;
private CenterPanel centerPanel;
private Container container;
DoctorMasterUI(JFrame parent)
{
super(parent,"Doctor Master",true);
initComponent();
setAppearence();
addListeners();
}
public void initComponent()
{
centerPanel=new CenterPanel();
container=getContentPane();
headerPanel=new HeaderPanel();
}
public void setAppearence()
{
setResizable(false);
Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
headerPanel.setPreferredSize(new Dimension(300,50));
setLayout(new BorderLayout());
container.add(headerPanel,BorderLayout.NORTH);
container.add(centerPanel,BorderLayout.CENTER);
setSize(500,580);
setLocation((d.width/2)-(500/2),(d.height/2)-(580/2));
}
public void addListeners()
{}
class HeaderPanel extends JPanel
{
private JLabel doctorMasterLabel;
HeaderPanel()
{
setBackground(new Color(30,30,70));
setLayout(null);
doctorMasterLabel=new JLabel("DOCTOR MASTER");
doctorMasterLabel.setForeground(Color.WHITE);
doctorMasterLabel.setFont(new Font("Verdana",Font.BOLD,20));
doctorMasterLabel.setBounds(15,10+4,200,20);
add(doctorMasterLabel);
}
}
class CenterPanel extends JPanel
{
private JLabel doctorNameLabel,degreeLabel,address1Label,address2Label,cityLabel;
private JLabel emailIdLabel,contactNumberLabel, commLabel;
private JTextField doctorNameTextField,degreeTextField,cityTextField;
private JTextField emailIdTextField,contactNumberTextField,commTextField;
private JTextArea address1TextArea,address2TextArea;
private JButton saveButton,deleteButton;
CenterPanel()
{
setBorder(BorderFactory.createLineBorder(Color.BLACK));
initComponent();
setAppearence();
addListeners();
}
public void initComponent()
{
doctorNameLabel=new JLabel("Doctor Name");
degreeLabel=new JLabel("Degree");
address1Label=new JLabel("Address 1.");
address2Label=new JLabel("Address 2.");
cityLabel=new JLabel("City");
emailIdLabel=new JLabel("Email ID");
contactNumberLabel=new JLabel("Contact No.");
commLabel=new JLabel("comm.[%]");

doctorNameTextField=new JTextField();
degreeTextField=new JTextField();
address1TextArea=new JTextArea();
address2TextArea=new JTextArea();
cityTextField=new JTextField();
emailIdTextField=new JTextField();
contactNumberTextField=new JTextField();
commTextField=new JTextField();

saveButton=new JButton("Save");
deleteButton=new JButton("Delete");
}
public void setAppearence()
{
saveButton.setBackground(new Color(30,30,70));
saveButton.setForeground(Color.WHITE);
deleteButton.setBackground(Color.RED);
deleteButton.setForeground(Color.WHITE);
setBackground(new Color(230,240,250));
setLayout(null);

doctorNameLabel.setBounds(20,20,120,30);
doctorNameLabel.setFont(new Font("Verdana",Font.PLAIN,14));
degreeLabel=new JLabel("Degree");
degreeLabel.setFont(new Font("Verdana",Font.PLAIN,14));
degreeLabel.setBounds(20,20+40+20,120,20);
address1Label=new JLabel("Address 1.");
address1Label.setFont(new Font("Verdana",Font.PLAIN,14));
address1Label.setBounds(20,20+40+40+20+20,120,20);

address2Label=new JLabel("Address 2.");
address2Label.setFont(new Font("Verdana",Font.PLAIN,14));
address2Label.setBounds(20,20+40+40+40+20+20+20,120,20);
cityLabel=new JLabel("City");
cityLabel.setFont(new Font("Verdana",Font.PLAIN,14));
cityLabel.setBounds(20,20+40+40+40+40+20+20+20+20,120,20);

emailIdLabel=new JLabel("Email ID");
emailIdLabel.setFont(new Font("Verdana",Font.PLAIN,14));
emailIdLabel.setBounds(20,20+40+40+40+20+20+20+20+20+20,120,20);
cityLabel.setFont(new Font("Verdana",Font.PLAIN,14));
cityLabel.setBounds(20,20+40+40+40+40+20+20+20+20+20+20+20,120,20);

contactNumberLabel=new JLabel("Contact No.");
contactNumberLabel.setFont(new Font("Verdana",Font.PLAIN,14));
contactNumberLabel.setBounds(20,20+40+40+40+40+40+20+20+20+20+20+20+44,120,20);

commLabel=new JLabel("comm.[%]");
commLabel.setFont(new Font("Verdana",Font.PLAIN,14));
commLabel.setBounds(130+170+10+5,20+5+55+60+60+60+60+60,80,20);

doctorNameTextField=new JTextField();
doctorNameTextField.setFont(new Font("Verdana",Font.PLAIN,14));
doctorNameTextField.setBounds(130,20+5,340,26);
degreeTextField=new JTextField();
degreeTextField.setFont(new Font("Verdana",Font.PLAIN,14));
degreeTextField.setBounds(130,20+5+55,340,26);
address1TextArea=new JTextArea();
address1TextArea.setFont(new Font("Verdana",Font.PLAIN,14));
address1TextArea.setBounds(130,20+5+55+60,340,24+24);
address2TextArea=new JTextArea();
address2TextArea.setFont(new Font("Verdana",Font.PLAIN,14));
address2TextArea.setBounds(130,20+5+55+60+60,340,24+24);
cityTextField=new JTextField();
cityTextField.setFont(new Font("Verdana",Font.PLAIN,14));
cityTextField.setBounds(130,20+5+55+60+60+60,340,24);
emailIdTextField=new JTextField();
emailIdTextField.setFont(new Font("Verdana",Font.PLAIN,14));
emailIdTextField.setBounds(130,20+5+55+60+60+60+60,340,26);
contactNumberTextField=new JTextField();
contactNumberTextField.setFont(new Font("Verdana",Font.PLAIN,14));
contactNumberTextField.setBounds(130,20+5+55+60+60+60+60+60,170,26);
commTextField=new JTextField();
commTextField.setBounds(130+170+10+80+10,20+5+55+60+60+60+60+60,70,26);
saveButton.setBounds(150,20+60+60+60+60+60+60+60,100,26);
deleteButton.setBounds(150+100+10,20+60+60+60+60+60+60+60,100,26);
add(doctorNameLabel);add(doctorNameTextField);
add(degreeLabel);add(degreeTextField);
add(address1Label);add(address1TextArea);
add(address2Label);add(address2TextArea);
add(cityLabel);add(cityTextField);
add(emailIdLabel);add(emailIdTextField);
add(contactNumberLabel);add(contactNumberTextField);
add(commLabel);add(commTextField);
add(saveButton);add(deleteButton);
}
private void setInitialState()
{   
    doctorNameTextField.setText("");
    degreeTextField.setText("");
    address1TextArea.setText("");
    address2TextArea.setText("");
    emailIdTextField.setText("");
    contactNumberTextField.setText("");
    commTextField.setText("");
    cityTextField.setText("");
}
public boolean addDoctor()
{
String doctorName=doctorNameTextField.getText().trim();   
if(doctorName.length()==0) 
{
    JOptionPane.showMessageDialog(this,"doctor Name cannot be empty");
    doctorNameTextField.requestFocus();
    return false;

}
String degree=degreeTextField.getText().trim();
 String address1=address1TextArea.getText().trim();
 String address2=address2TextArea.getText().trim();
 String city=cityTextField.getText().trim();
 String emailId=emailIdTextField.getText().trim();
 String contactNo=contactNumberTextField.getText().trim();
 String commInput=commTextField.getText().trim();
  BigDecimal commPercentage;
 if(commInput.isEmpty()) commPercentage=new BigDecimal("0");
 else  commPercentage=new BigDecimal(commInput);
 
 DoctorMaster d=new DoctorMasterImpl();
 d.setDoctorName(doctorName);
 d.setDegree(degree);
 d.setAddress1(address1);
 d.setAddress2(address2);
 d.setCity(city);
 d.setEmailId(emailId);
 d.setContactNo(contactNo);
 d.setCommissionPercentage(commPercentage);
 try
 {
    DoctorMasterModel doctorMasterModel=new DoctorMasterModel();
    doctorMasterModel.add(d);
 JOptionPane.showMessageDialog(this,"doctor is added");
 setInitialState();
 return true;
 }catch(BLException blException)
 {
    JOptionPane.showMessageDialog(this,blException.getGenericException());
    return false;
 }
}
public void addListeners()
{
   saveButton.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent ev)
{
    addDoctor();
}
}); 

}
}
}