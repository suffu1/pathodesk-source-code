

package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import java.awt.*;
import javax.imageio.*;
import java.io.*;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.event.*;
public class LoginUI extends JFrame
{
private ImageIcon logoImage;
private JLabel logoLabel;
private Container container;
private LoginUIPanel loginUIPanel;
private JTextArea headingTextArea;
private JTextArea paraTextArea;


public LoginUI()
{
initComponent();
setAppearence();
addListeners();
}
public void initComponent()
 {  

    
    try
    {
      
        ImageIcon icon= new ImageIcon(getClass().getResource("/icons/appIcon.png")); 
        Image scaledImage=icon.getImage().getScaledInstance(512,512,Image.SCALE_SMOOTH);
 this.setIconImage(scaledImage);
        }catch(Exception e)
    { System.out.println("Logo not found :"+e.getMessage());}
        
        this.setTitle("PathoDesk v1.0");
headingTextArea=new JTextArea("");
paraTextArea=new JTextArea("");
logoImage=new ImageIcon(this.getClass().getResource("/icons/PATHOSYNC.png"));
logoLabel=new JLabel(new ImageIcon(logoImage.getImage().getScaledInstance(300,300,Image.SCALE_SMOOTH)));
container=getContentPane();
loginUIPanel=new LoginUIPanel();
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
public void setAppearence()
{
int lm,tm;
lm=0;
tm=0;
container.setForeground(new Color(210, 210, 218));
container.setBackground(new Color(210, 210, 218));
container.setBackground(new Color(240, 244, 248));
headingTextArea.setFont(new Font("Verdana",Font.BOLD,25));
paraTextArea.setFont(new Font("Verdana",Font.PLAIN,15));
headingTextArea.setForeground(new Color(84, 110, 122));
paraTextArea.setForeground(new Color(84, 110, 122));
headingTextArea.append("Advanced Pathology Workspace"); 
paraTextArea.append("Optimize your diagnostic center. Effectively organize patient records generate comprehensive test reports, and track daily billing securely through this highly efficient, integrated software.");
headingTextArea.setLineWrap(true);//line khatam hone pr niche bhej dega
headingTextArea.setWrapStyleWord(true	);// word ko bich se nahi katega
headingTextArea.setEditable(false); // user change nahi kr skega
headingTextArea.setOpaque(false); // Background transparance krne ke liye

paraTextArea.setLineWrap(true);
paraTextArea.setWrapStyleWord(true);
paraTextArea.setEditable(false);
paraTextArea.setOpaque(false);
container.setLayout(null);
headingTextArea.setBounds(lm+150+10,tm+150+100,600,32);
paraTextArea.setBounds(lm+150+10,tm+185+100,500,300);
loginUIPanel.setBounds(lm+900-100-90,tm+30+30,800,700);
loginUIPanel.setBackground(Color.WHITE);
logoLabel.setBounds(lm+250-35,tm+400-30,300,300); //done done
container.add(logoLabel);
container.add(headingTextArea);
container.add(loginUIPanel);
container.add(paraTextArea);
Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
// setSize(d.width+5+5,d.height);
// setLocation(-5,0);
}
public void addListeners()
{}
class LoginUIPanel extends JPanel
{
private JButton loginButton;
private JTextField nameTextField;
private JPasswordField passwordField;
private JLabel nameLabel;
private JLabel passwordLabel;
private JLabel welcomeLabel;
private JLabel errorLabel;
private JLabel createAccountLabel;
private MainFrame mainFrame;
LoginUIPanel()
{
initComponent();
setAppearence();
addListener();
}
public void initComponent()
{
    createAccountLabel=new JLabel("<html><u>"+"Create Account/Software Activation"+"</u></html>");
    // Yahan apne label ka variable name daal dena
createAccountLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    createAccountLabel.setForeground(Color.GRAY);
        errorLabel=new JLabel();
headingTextArea=new JTextArea("");
paraTextArea=new JTextArea("");
loginButton=new JButton("Login");
// Yahan apne label ka variable name daal dena
loginButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
nameTextField=new JTextField();
passwordField=new JPasswordField();
nameLabel=new JLabel("User Name");
passwordLabel=new JLabel("Password");
welcomeLabel=new JLabel("Welcome Back!");
}
public void setAppearence()
{
        errorLabel.setOpaque(false);
    errorLabel.setForeground(Color.RED);

loginButton.setFont(new Font("Verdana",Font.PLAIN,18));
loginButton.setBackground(new Color(8, 153, 8));
loginButton.setForeground(Color.WHITE);
nameTextField.setFont(new Font("SansSerif",Font.PLAIN,20));
passwordField.setFont(new Font("SansSerif",Font.PLAIN,20));
welcomeLabel.setFont(new Font("Verdana",Font.BOLD,30));
welcomeLabel.setForeground(new Color(26,75,200));
nameLabel.setFont(new Font("Verdana",Font.PLAIN,15));
passwordLabel.setFont(new Font("Verdana",Font.PLAIN,15));
createAccountLabel.setFont(new Font("sans-serif",Font.PLAIN,13));
setLayout(null);
int lm=0;
int tm=0;
welcomeLabel.setBounds(lm+220+25+20,tm+90,400,50);
nameLabel.setBounds(lm+100+10,tm+200,150,15);
nameTextField.setBounds(lm+100+10,tm+235,600,53);
passwordLabel.setBounds(lm+100+10,tm+345,100,15);
passwordField.setBounds(lm+100+10,tm+380,600,53);
loginButton.setBounds(lm+220+25+20,tm+415+30+30+20,250,53);
errorLabel.setBounds(lm+110,tm+415+5,600,40);
createAccountLabel.setBounds(288,600,250,15);
add(nameTextField);
add(passwordField);
add(welcomeLabel);
add(nameLabel);
add(passwordLabel);
add(loginButton);
add(errorLabel);
add(createAccountLabel);
}
public void addListener()
{
    nameTextField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        passwordField.requestFocus();
       } 
    });
    
    passwordField.addActionListener(new ActionListener(){
       public void actionPerformed(ActionEvent ev)
       {
        loginButton.doClick();
       } 
    });
    createAccountLabel.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent ev)
        {
if(createAccountLabel.isEnabled()==false)
{
return;
}
         RegistrationPageUI registrationPageUI= new RegistrationPageUI();
         
         registrationPageUI.setVisible(true);
        dispose();
        }
    });
    loginButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            errorLabel.setText("");
            String userName=nameTextField.getText().trim();
            String password=String.valueOf(passwordField.getPassword());                
try
{
    LabProfileManager labProfileManager=LabProfileManagerImpl.getLabProfileManager();
                labProfileManager.authenticate(userName,password);
}catch(BLException blException)
{
errorLabel.setText(blException.getMessage());
return;
}               
loginButton.setText("Please wait.....");
                loginButton.setBackground(Color.BLACK);
                loginButton.setEnabled(false);
                    
            passwordField.setEnabled(false);
            nameTextField.setEnabled(false);              
             createAccountLabel.setEnabled(false);
                 setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            new Thread(new Runnable(){
                public void run()
                {
                    
boolean isValid=true;
                    try
                    {
                                    mainFrame=new MainFrame();
    dispose();                              
                    }catch(Exception exception)
                    {
                        isValid=false;

                        exception.printStackTrace();
                        SwingUtilities.invokeLater(()->{
                            loginButton.setText("Login");
                             loginButton.setEnabled(true);
                               
            passwordField.setEnabled(true);
            nameTextField.setEnabled(true);              
             createAccountLabel.setEnabled(true);
                                         
                loginButton.setBackground(new Color(8, 153, 8));
                            setCursor(Cursor.getDefaultCursor());
                            errorLabel.setText(exception.getMessage());
            
                        });
                    }
                    finally
                    {
                    valid(isValid,mainFrame);
                    }         
                }
            }).start();
        }
    });
}

public void valid(boolean valid,MainFrame m)
                    {
                        if(valid)
                        {
                            SwingUtilities.invokeLater( new Runnable(){
    public void run()
{
             m.setExtendedState(JFrame.MAXIMIZED_BOTH);    
         m.setVisible(true);
}
});                    
}
}
}
}