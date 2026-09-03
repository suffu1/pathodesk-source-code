package com.thinking.machines.hr.pl;
import com.thinking.machines.hr.pl.ui.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.util.Locale;
class Main
{
public static void main(String gg[])
{
    try
     {
System.setProperty("sun.java2d.uiScale","1.0");
        // Yeh check karega ki app GraalVM Native Image (.exe) ke roop mein chal rahi hai ya normal Java mein
if (System.getProperty("org.graalvm.nativeimage.imagecode") != null) {
    System.setProperty("java.home", ".");
}


javax.swing.JPopupMenu.setDefaultLightWeightPopupEnabled(false);
    
    // Agar ToolTip bhi peeche chhup raha ho, toh uske liye yeh:
    javax.swing.ToolTipManager.sharedInstance().setLightWeightPopupEnabled(false);


    System.setProperty("sun.jnu.encoding", "UTF-8");




    System.setProperty("user.language", "en");
    System.setProperty("user.country", "US");
    System.setProperty("file.encoding", "UTF-8");

    try
    {
        UIManager.setLookAndFeel(
            UIManager.getCrossPlatformLookAndFeelClassName()
        );
    }catch(Exception e)
    {

    }
        // Agar Swing UI hai
   
// PatientEntryUI m=new PatientEntryUI(new JPanel());

    // Tera baaki ka code yahan se shuru hog
        LoginUI m=new LoginUI();
//  RegistrationPageUI m= new RegistrationPageUI();
//  MainFrame  m=new MainFrame();
 
    m.setVisible(true);
    m.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }catch(Exception blException)
    {
            System.out.println(blException.getMessage());
        
    }
    }
}