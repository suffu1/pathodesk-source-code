package com.thinking.machines.hr.pl.ui;
import javax.imageio.*;
import java.io.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.pl.util.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.text.*;
import java.util.*;
public class UpdateLabProfileUI extends JFrame
{
  private LeftPanel leftPanel;
  private RightPanel rightPanel;
  private Container container;
public UpdateLabProfileUI()
{
    initComponent();
    setAppearence();
    addListeners();
}

       public void initComponent()
        {
            try
            {
        Image icon= ImageIO.read(getClass().getResourceAsStream("/icons/appIcon.png")); 
 this.setIconImage(icon);
        }catch(Exception e)
    { System.out.println("Logo not found :"+e.getMessage());}
        
        this.setTitle("PathoDesk v1.0");
            container=getContentPane();
        leftPanel=new LeftPanel();
        rightPanel=new RightPanel();
        }
     
     
       public void setAppearence()
        { 
            setLocation(500,60);
            setSize(800,700);
         setLocationRelativeTo(null);
         setExtendedState(JFrame.MAXIMIZED_BOTH);
        container.setLayout(new BorderLayout());
           
container.add(leftPanel,BorderLayout.CENTER);
container.add(rightPanel,BorderLayout.WEST);

        }
        public void addListeners()
        {}

  class RightPanel extends JPanel
  {
    private JLabel registrationLabel;
    private JLabel softwareActivationLabel;
    private JLabel enterYDTR;
    private JLabel labNameLabel;
    private JLabel addressLabel;
    private JLabel cityLabel;
    private JLabel stateLabel;
    private JLabel mobile1Label;
    private JLabel mobile2Label;
    private JLabel emailLabel;
    private JLabel disclaimerLabel;
    private JLabel ownerNameLabel;
    private JLabel userNameLabel;
    private JLabel passwordLabel;
    private JLabel licenseLabel;
    private JLabel errorLabel;
    private JButton registerButton;
    private JTextArea labNameArea;
    private JTextField addressField;
    private JTextField cityField;
    private JTextField stateField;
    private JTextField mobile1Field;
    private JTextField mobile2Field;
    private JTextField emailField;
    private JTextField ownerNameField;
    private JTextField userNameField;
    private JTextField passwordField;
    private JButton closeButton;
    private JButton activateButton;
    private JTextField licenseField;
    private JLabel generateLicenseLabel;

private JLabel labNameError;
private JLabel addressError;
private JLabel cityError;
private JLabel stateError;
private JLabel mobile1Error;
private JLabel mobile2Error;
private JLabel emailError;
private JLabel ownerNameError;
private JLabel userNameError;
private JLabel passwordError;
private LabProfileManager labProfileManager;
private LabProfile labProfile;

    RightPanel()
    {
        initComponent();
        setAppearence();
        addListeners();
        getLabDetails();
    }
            public void getLabDetails()
            {
                try
            {
                 labProfileManager=LabProfileManagerImpl.getLabProfileManager();
                 labProfile=labProfileManager.getProfile();
                
                System.out.println(labProfile.getLabName());
     labNameArea.setText(labProfile.getLabName());
     addressField.setText(labProfile.getAddress());
     cityField.setText(labProfile.getCity());
     stateField.setText(labProfile.getState());
     mobile1Field.setText(labProfile.getMobile1());
     mobile2Field.setText(labProfile.getMobile2());
     emailField.setText(labProfile.getEmail());
     ownerNameField.setText(labProfile.getOwnerName());
     userNameField.setText(labProfile.getUserName());
     passwordField.setText(labProfile.getPassword());

            }catch(BLException blException)
            {
                blException.printStackTrace();
                JOptionPane.showMessageDialog(UpdateLabProfileUI.this,blException.getMessage());
            }
            }
    
        public void initComponent()
        {
             setPreferredSize(new Dimension(800,500));        
             setBackground(Color.WHITE);
            registrationLabel=new JLabel(" Update Registation Details");
            enterYDTR=new JLabel("Enter your details to register");
            labNameLabel=new JLabel("Enter Lab Name / Firm / Organization");
            addressLabel=new JLabel("Address");
            cityLabel=new JLabel("City");
            stateLabel=new JLabel("State");
            mobile1Label=new JLabel("Mobile 1.");
            mobile2Label=new JLabel("Mobile 2. (optional)");
            emailLabel=new JLabel("Email");
            ownerNameLabel=new JLabel("Owner Name");
            userNameLabel=new JLabel("User Name");
            passwordLabel=new JLabel("Password");
            licenseLabel=new JLabel("Enter License Key");
            softwareActivationLabel=new JLabel(" Software Activation");
            disclaimerLabel=new JLabel("Note: This license key is hardware-bound. Keys generated for other computers or expired keys are invalid.");
            errorLabel=new JLabel("");
            generateLicenseLabel=new JLabel("Don't have a key? Get one here");



 labNameError=new JLabel("");
 labNameError.setForeground(Color.RED);
 addressError=new JLabel("");
 addressError.setForeground(Color.RED);
 cityError=new JLabel("");
 cityError.setForeground(Color.RED);
 stateError=new JLabel("");
 stateError.setForeground(Color.RED);
 mobile1Error=new JLabel("");
 mobile1Error.setForeground(Color.RED);
 mobile2Error=new JLabel("");
 mobile2Error.setForeground(Color.RED);
 emailError=new JLabel("");
 emailError.setForeground(Color.RED);
 ownerNameError=new JLabel("");
 ownerNameError.setForeground(Color.RED);
 userNameError=new JLabel("");
 userNameError.setForeground(Color.RED);
 passwordError=new JLabel("");
 passwordError.setForeground(Color.RED);



registerButton=new JButton("Update Profile");
registerButton.setBackground(new Color(99, 79, 227));
registerButton.setForeground(Color.WHITE);
registerButton.setFont(new Font("Verdana",Font.PLAIN,16));
closeButton=new JButton("Close Without Update");
closeButton.setBackground(new Color(247, 37, 40));
closeButton.setForeground(Color.WHITE);
closeButton.setFont(new Font("Verdana",Font.PLAIN,16));
 labNameArea=new JTextArea();
 labNameArea.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
 labNameArea.setBackground(new Color(230,240,250));
 addressField=new JTextField();
cityField=new JTextField();
stateField=new JTextField();
 mobile1Field=new JTextField();
 mobile2Field=new JTextField();
 emailField=new JTextField();
 ownerNameField=new JTextField();
 userNameField=new JTextField();
 passwordField=new JTextField();
licenseField=new JTextField();
activateButton=new JButton("Activate");
}
        public void setAppearence() 
        {
            activateButton.setFont(new Font("Verdana",Font.PLAIN,16));
            activateButton.setBackground(new Color(8, 153, 8));
            activateButton.setForeground(Color.WHITE);

             licenseField.setBackground(new Color(230,240,250));
            registrationLabel.setOpaque(true);
            registrationLabel.setBackground(new Color(30, 30, 70));
            registrationLabel.setForeground(Color.WHITE);
            registrationLabel.setFont(new Font("Verdana",Font.BOLD,22));

            generateLicenseLabel.setForeground(Color.BLUE);
            generateLicenseLabel.setFont(new Font("Sans-serif",Font.PLAIN,12));

            softwareActivationLabel.setBackground(new Color(30, 30, 70));
            softwareActivationLabel.setForeground(Color.WHITE);
            softwareActivationLabel.setOpaque(true);
            softwareActivationLabel.setFont(new Font("Verdana",Font.BOLD,22));

             errorLabel.setFont(new Font("Arial",Font.BOLD,12));
             errorLabel.setForeground(Color.RED);
             disclaimerLabel.setForeground(Color.GRAY);
             disclaimerLabel.setFont(new Font("Arial",Font.ITALIC,16));

           setForeground(new Color(210, 210, 218));

           
setLayout(null);
registrationLabel.setBounds(0,0,800,40);
labNameLabel.setBounds(10,53,300,20);
labNameArea.setBounds(10,72,780,40);
labNameError.setBounds(10,112,400,14);
addressLabel.setBounds(10,120+10,300,20);
addressField.setBounds(10,150,780,30);
addressError.setBounds(10,180,300,14);
cityLabel.setBounds(10,200,300,20);
cityField.setBounds(10,220,383,30);
cityError.setBounds(10,250,300,14);
stateLabel.setBounds(405,200,300,20);
stateField.setBounds(405,220,383,30);
stateError.setBounds(405,250,300,14);
mobile1Label.setBounds(10,270,300,20);
mobile1Field.setBounds(10,290,383,30);
mobile1Error.setBounds(10,320,300,14);
mobile2Label.setBounds(405,270,300,20);
mobile2Field.setBounds(405,290,383,30);
mobile2Error.setBounds(405,320,300,14);
emailLabel.setBounds(10,340,300,20);
emailField.setBounds(10,360,383,30);
emailError.setBounds(10,390,300,14);
ownerNameLabel.setBounds(405,340,300,20);
ownerNameField.setBounds(405,360,383,30);
ownerNameError.setBounds(405,390,300,14);
userNameLabel.setBounds(10,410,300,20);
userNameField.setBounds(10,430,383,30);
userNameError.setBounds(10,460,300,14);
passwordLabel.setBounds(405,410,300,20);
passwordField.setBounds(405,430,383,30);
passwordError.setBounds(405,460,300,14);
registerButton.setBounds(10,480,383,35);
closeButton.setBounds(405,480,383,35);
softwareActivationLabel.setBounds(0,530,800,40);
licenseLabel.setBounds(10,600,120,20);
licenseField.setBounds(10,620,600,30);
errorLabel.setBounds(10,655,500,20);
activateButton.setBounds(620,620,168,30);
disclaimerLabel.setBounds(10,620+100,750,30);
generateLicenseLabel.setBounds(440,605,300,13);
generateLicenseLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
add(registrationLabel);
add(labNameLabel);
add(labNameArea);
add(labNameError);
add(addressLabel);
add(addressField);
add(addressError);
add(cityLabel);
add(cityField);
add(cityError);
add(stateLabel);
add(stateField);
add(stateError);
add(mobile1Label);add(mobile1Error);
add(mobile1Field);add(mobile2Error);
add(mobile2Label);
add(mobile2Field);
add(emailLabel);
add(emailField);add(emailError);
add(ownerNameLabel);
add(ownerNameField);add(ownerNameError);
add(userNameLabel);
add(userNameField);add(userNameError);
add(passwordLabel);
add(passwordField);add(passwordError);
add(registerButton);
add(closeButton);
add(softwareActivationLabel);
add(licenseLabel);
add(licenseField);
add(generateLicenseLabel);
add(activateButton);
add(errorLabel);
add(disclaimerLabel);
    }
    public boolean updateLabUser()
    {
// labNameError.setText("");
// addressError.setText("");
// cityError.setText("");
// stateError.setText("");
// mobile1Error.setText("");
// mobile2Error.setText("");
// emailError.setText("");
// ownerNameError.setText("");
// userNameError.setText("");
// passwordError.setText("");

 String labName=labNameArea.getText().trim();
String address= addressField.getText().trim();
String city=cityField.getText().trim();
String state=stateField.getText().trim();
 String mobile1=mobile1Field.getText().trim();
 String mobile2=mobile2Field.getText().trim();
 String email=emailField.getText().trim();
 String ownerName=ownerNameField.getText().trim();
 String userName=userNameField.getText().trim();
 String password=passwordField.getText().trim();

 labProfile.setLabName(labName);
 labProfile.setAddress(address);
 labProfile.setCity(city);
 labProfile.setState(state);
 System.out.println(labProfile.getState());
 labProfile.setMobile1(mobile1);
 labProfile.setMobile2(mobile2);
 labProfile.setEmail(email);
 labProfile.setOwnerName(ownerName);
 labProfile.setUserName(userName);
 labProfile.setPassword(password);
 try
 {
labProfileManager=LabProfileManagerImpl.getLabProfileManager();
labProfileManager.update(labProfile);
 }catch(BLException blException)
 {
    if(blException.hasGenericException()) System.out.println(blException.getGenericException());
    if(blException.hasExceptions())
    {
        java.util.List<String> properties=blException.getExceptions();
        properties.forEach((property)->{
            if(property.equalsIgnoreCase("labName"))  labNameError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("address"))  addressError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("city"))  cityError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("state"))  stateError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("mobile1"))  mobile1Error.setText(blException.getException(property));
            if(property.equalsIgnoreCase("mobile2"))  mobile2Error.setText(blException.getException(property));
            if(property.equalsIgnoreCase("email"))  emailError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("ownerName"))  ownerNameError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("userName"))  userNameError.setText(blException.getException(property));
            if(property.equalsIgnoreCase("password"))  passwordError.setText(blException.getException(property));

            System.out.println(blException.getException(property));
        });
    }
    blException.printStackTrace();
    return false;
 }
 return true;
    }
        public void addListeners()
        {


     labNameArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Check karein kya Enter key dabayi gayi hai
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    
           addressField.requestFocus();
                }
            }
        });
    addressField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        cityField.requestFocus();
       } 
    });
    
    cityField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        stateField.requestFocus();
       } 
    });
    
    stateField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        mobile1Field.requestFocus();
       } 
    });
    
    mobile1Field.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        mobile2Field.requestFocus();
       } 
    });
    
  mobile2Field.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        emailField.requestFocus();
       } 
    });
    
    emailField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        ownerNameField.requestFocus();
       } 
    });
    
    ownerNameField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        userNameField.requestFocus();
       } 
    });
    
    
    userNameField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        passwordField.requestFocus();
       } 
    });
    
    passwordField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        registerButton.doClick();
       } 
    });
    // private JTextField emailField;
    // private JTextField ownerNameField;
    // private JTextField userNameField;
    // private JTextField passwordField;

            activateButton.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
            {
                String licenseKey=licenseField.getText().trim();
                LicenseValidator vl=new LicenseValidator();
                String validationString=vl.validateKey(licenseKey);
                if(validationString.equalsIgnoreCase("INVALID_FORMAT"))
                {
                    
                    errorLabel.setForeground(Color.RED);
                    errorLabel.setText("Invalid or Fake Key");
                }
                else if(validationString.equalsIgnoreCase("HARDWARE_MISMATCH"))
                {
                    errorLabel.setForeground(Color.RED);
                    errorLabel.setText("Piracy Dectected! This key belongs to another PC.");
                }
                else if(validationString.equalsIgnoreCase("EXPIRED"))
                {
                    errorLabel.setForeground(Color.RED);
                   errorLabel.setText("Plan Expired! Please renew your license.");
                }
                else if(validationString.equalsIgnoreCase("TAMPERED_KEY"))
                {
                    errorLabel.setForeground(Color.RED);
                    errorLabel.setText("Invalid Key, please type valid key");
                }
                else
                {
                    SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
                errorLabel.setForeground(new Color(44, 212, 79));
                errorLabel.setText("Software Activated Successfully! Plan type : "+validationString);
                String[] licenseData=validationString.split("\\|");
                String status=licenseData[0];
                String planType=licenseData[1];
                String expiryDateString=licenseData[2].replace("-","/");
                Date expiryDate=null;
                try
                {
                  expiryDate=simpleDateFormat.parse(expiryDateString);
                }catch(ParseException pe)
                {
                    System.out.println(pe.getMessage());
                }
                System.out.println("Lisense Key :"+licenseKey);
                System.out.println("Status :"+status);
                System.out.println("Plan Type :"+planType);
                System.out.println("Expiry Date :"+expiryDate);
                SoftwareLicense softwareLicense = new SoftwareLicenseImpl();
                softwareLicense.setLicenseKey(licenseKey);
                softwareLicense.setPlanType(planType);
                softwareLicense.setActivationDate(new java.util.Date());
                softwareLicense.setExpiryDate(expiryDate);
                softwareLicense.setLastRecordedDate(new java.util.Date());
try
{
    System.out.println("License key IS :"+licenseKey);
SoftwareLicenseManager softwareLicenseManager=SoftwareLicenseManagerImpl.getSoftwareLicenseManager();
System.out.println("License key IS :"+licenseKey);
UsedLicenseManager usedLicenseManager=UsedLicenseManagerImpl.getUsedLicenseManager();
System.out.println("License key IS :"+licenseKey);
UsedLicense usedLicense=new UsedLicenseImpl();

usedLicense.setLicenseKey(licenseKey);
usedLicenseManager.addUsedLicense(usedLicense);
softwareLicenseManager.updateLicense(softwareLicense);
}catch(BLException blException)
{
    errorLabel.setForeground(Color.RED);
    errorLabel.setText(blException.getMessage());
System.out.println(blException.getMessage());
blException.printStackTrace();
 if(blException.hasGenericException()) errorLabel.setText(blException.getGenericException());
 java.util.List<String> properties=blException.getExceptions();
 properties.forEach((property)->{
    System.out.println(blException.getException(property));
 });
}
            
                }


            }
            });
            closeButton.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    try
                    {
                    MainFrame mainFrame=new MainFrame();
                    mainFrame.setVisible(true);
                    mainFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);    
                    dispose();
                    }catch(BLException blException)
                    {}
                    // LoginUI loginUI=new LoginUI();
                    // loginUI.setVisible(true);
                    // dispose();
                }
            });
                        registerButton.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent ev)
                {
                    if(updateLabUser())
                    {
                        JOptionPane.showMessageDialog(UpdateLabProfileUI.this,"Profile Updated Successfully!\nPlease login again with your new credentials.", "Update Success",JOptionPane.INFORMATION_MESSAGE);
                      LoginUI loginUI=new LoginUI();
                      loginUI.setVisible(true);
                      dispose();
                     }

                }
            });
        }
  }
  class LeftPanel extends JPanel
  {
private ImageIcon logoImage;
private JLabel logoLabel;
private JTextArea headingTextArea;
private JTextArea paraTextArea;

public LeftPanel()
{
initComponent();
setAppearence();
addListeners();
}
public void initComponent()
 {  
    setPreferredSize(new Dimension(800,500));
    setBackground(new Color(230,240,250));

headingTextArea=new JTextArea("");
paraTextArea=new JTextArea("");
logoImage=new ImageIcon(this.getClass().getResource("/icons/PATHOSYNC.png"));
logoLabel=new JLabel(new ImageIcon(logoImage.getImage().getScaledInstance(300,300,Image.SCALE_SMOOTH)));
container=getContentPane();
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
public void setAppearence()
{
int lm,tm;
lm=0;
tm=0;
container.setBackground(new Color(240, 244, 248));
headingTextArea.setFont(new Font("Verdana",Font.BOLD,25));
paraTextArea.setFont(new Font("Verdana",Font.PLAIN,15));
headingTextArea.setForeground(new Color(84, 110, 122));
paraTextArea.setForeground(new Color(84, 110, 122));
headingTextArea.append("Advanced Pathology Workspace"); 
paraTextArea.append("Optimize your diagnostic center. Effectively organize patient records generate comprehensive test reports, and track daily billing securely through this highly efficient, integrated software.");
headingTextArea.setLineWrap(true);//line khatam hone pr niche bhej dega
headingTextArea.setWrapStyleWord(true);// word ko bich se nahi katega
headingTextArea.setEditable(false); // user change nahi kr skega
headingTextArea.setOpaque(false); // Background transparance krne ke liye

paraTextArea.setLineWrap(true);
paraTextArea.setWrapStyleWord(true);
paraTextArea.setEditable(false);
paraTextArea.setOpaque(false);
setLayout(null);
headingTextArea.setBounds(lm+150+10,tm+150+100,600,32);
paraTextArea.setBounds(lm+150+10,tm+185+100,500,300);
logoLabel.setBounds(lm+250-35,tm+400-30,300,300); //done done
add(logoLabel);
add(headingTextArea);
add(paraTextArea);
}
public void addListeners()
{}

  } 
}