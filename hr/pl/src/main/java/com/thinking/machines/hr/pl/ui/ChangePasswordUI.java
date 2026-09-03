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
public class ChangePasswordUI extends JFrame
{
private ImageIcon logoImage;
private JLabel logoLabel;
private Container container;
private LoginUIPanel loginUIPanel;
private JTextArea headingTextArea;
private JTextArea paraTextArea;


public ChangePasswordUI()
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
setSize(d.width+5+5,d.height);
setLocation(-5,0);
}
public void addListeners()
{}
class LoginUIPanel extends JPanel
{
private JButton ChangePasswordButton;
private JPasswordField currentPasswordField;
private JPasswordField passwordField;
private JLabel currentPasswordLabel;
private JLabel passwordLabel;
private JLabel welcomeLabel;
private JLabel errorLabel;
private JLabel cancelAndContinueLabel;
LoginUIPanel()
{
initComponent();
setAppearence();
addListener();
}
public void initComponent()
{
    cancelAndContinueLabel=new JLabel("<html><u>"+"cancel & continue to dashboard"+"</u></html>");
    // Yahan apne label ka variable name daal dena
cancelAndContinueLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cancelAndContinueLabel.setForeground(Color.GRAY);
        errorLabel=new JLabel();
headingTextArea=new JTextArea("");
paraTextArea=new JTextArea("");
ChangePasswordButton=new JButton("Change Password");
// Yahan apne label ka variable name daal dena
ChangePasswordButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
currentPasswordField=new JPasswordField();
passwordField=new JPasswordField();
currentPasswordLabel=new JLabel("Current Password");
passwordLabel=new JLabel("New Password");
welcomeLabel=new JLabel("Change Your Password!");
}
public void setAppearence()
{
        errorLabel.setOpaque(false);
    errorLabel.setForeground(Color.RED);

ChangePasswordButton.setFont(new Font("Verdana",Font.PLAIN,18));
ChangePasswordButton.setBackground(new Color(8, 153, 8));
ChangePasswordButton.setForeground(Color.WHITE);
currentPasswordField.setFont(new Font("SansSerif",Font.PLAIN,20));
passwordField.setFont(new Font("SansSerif",Font.PLAIN,20));
welcomeLabel.setFont(new Font("Verdana",Font.BOLD,30));
welcomeLabel.setForeground(new Color(26,75,200));
currentPasswordLabel.setFont(new Font("Verdana",Font.PLAIN,15));
passwordLabel.setFont(new Font("Verdana",Font.PLAIN,15));
cancelAndContinueLabel.setFont(new Font("sans-serif",Font.PLAIN,13));
setLayout(null);
int lm=0;
int tm=0;
welcomeLabel.setBounds(lm+210,tm+90,400,50);
currentPasswordLabel.setBounds(lm+100+10,tm+200,150,15);
currentPasswordField.setBounds(lm+100+10,tm+235,600,53);
passwordLabel.setBounds(lm+100+10,tm+345,150,15);
passwordField.setBounds(lm+100+10,tm+380,600,53);
ChangePasswordButton.setBounds(lm+220+25+20,tm+415+30+30+20,250,53);
errorLabel.setBounds(lm+110,tm+415+5,600,40);
cancelAndContinueLabel.setBounds(295,600,250,15);
add(currentPasswordField);
add(passwordField);
add(welcomeLabel);
add(currentPasswordLabel);
add(passwordLabel);
add(ChangePasswordButton);
add(errorLabel);
add(cancelAndContinueLabel);
}
public void addListener()
{
    cancelAndContinueLabel.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent ev)
        {
            try
            {
         MainFrame mainFrame=new MainFrame();
         mainFrame.setVisible(true);
                  mainFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);    
            }catch(BLException blException)
            {
                blException.printStackTrace();
                JOptionPane.showMessageDialog(ChangePasswordUI.this,blException.getMessage());
            }
        dispose();
        }
    });
    ChangePasswordButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            errorLabel.setText("");
            String currentPassword=String.valueOf(currentPasswordField.getPassword());
            String newPassword=String.valueOf(passwordField.getPassword());
            
            
                
try
{
    LabProfileManager labProfileManager=LabProfileManagerImpl.getLabProfileManager();
                labProfileManager.changePassword(currentPassword,newPassword);
}catch(BLException blException)
{
errorLabel.setText(blException.getMessage());
return;
}               
ChangePasswordButton.setText("Please wait.....");
                ChangePasswordButton.setBackground(Color.BLACK);
                ChangePasswordButton.setEnabled(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            new Thread(new Runnable(){
                public void run()
                {
                    try
                    {
                    JOptionPane.showMessageDialog(ChangePasswordUI.this,"Password is changed!");                        
                    MainFrame m=new MainFrame();

dispose();
SwingUtilities.invokeLater( new Runnable(){
    public void run()
{
         m.setVisible(true);
         m.setExtendedState(JFrame.MAXIMIZED_BOTH);    
}
});                    
    
                    }catch(Exception exception)
                    {
                        exception.printStackTrace();
                        SwingUtilities.invokeLater(()->{
                            ChangePasswordButton.setText("Login");
                            ChangePasswordButton.setEnabled(true);
                             
                ChangePasswordButton.setBackground(new Color(8, 153, 8));
                            setCursor(Cursor.getDefaultCursor());
                            errorLabel.setText(exception.getMessage());
                        });
                    }
                }
            }).start();
            
        }
    });
}
}
}