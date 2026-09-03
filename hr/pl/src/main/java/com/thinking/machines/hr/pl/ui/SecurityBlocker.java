package com.thinking.machines.hr.pl.ui;
import com.thinking.machines.hr.pl.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import java.text.*;
import java.net.*;
import java.time.*;
import java.util.*;
public class SecurityBlocker {

    // Yahan tera JFrame pass karna hai (jaise tera login screen ya main dashboard)
    public static void showDateMismatchPopup(JFrame parentFrame) {
        
        // 1. Dark Background Apply Karna
        DarkGlassPane darkPane = new DarkGlassPane();
        parentFrame.setGlassPane(darkPane);
        darkPane.setVisible(true); // Pura background black/dim ho jayega

        // 2. Dialog Banana (parentFrame pass karna zaroori hai)
        JDialog dialog = new JDialog(parentFrame, "⚠️ Security Alert - Date Mismatch", true);
        dialog.setUndecorated(true); // OPTIONAL: Isse upar ka title bar (X button) puri tarah gayab ho jayega! Ekdum modern look.
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        // 3. UI Setup (Professional Look)
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(parentFrame); // Exact parent ke center mein
        
        // Panel setup with padding and white background
        JPanel mainPanel = new JPanel(new BorderLayout(10, 20));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        // 4. Warning Message
        JLabel warningLabel = new JLabel("<html><center><h3>System Date Error</h3>Your computer's date seems incorrect.<br>Please verify from the internet or reset from system to continue.</center></html>", SwingConstants.CENTER);
        warningLabel.setForeground(Color.RED);
        mainPanel.add(warningLabel, BorderLayout.CENTER);

        // 5. Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        JButton checkBtn = new JButton("Check Date via Internet");
        JButton exitBtn = new JButton("Exit Software");

        buttonPanel.add(checkBtn);
        buttonPanel.add(exitBtn);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);

        // --- BUTTON ACTIONS ---
        checkBtn.addActionListener(e -> {
            boolean isDateCorrected = false; // Yahan real internet check logic aayega
                try
                {
                            SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
                    LocalDate localDate=getRealInternetDate();
                    Date internetDate=Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                    String internetDateString=simpleDateFormat.format(internetDate);
                    String computerDateString=simpleDateFormat.format(new java.util.Date());
                    Date computerDate=null;
 
try
{

                     internetDate=simpleDateFormat.parse(internetDateString);
                     computerDate=simpleDateFormat.parse(computerDateString);
}catch(ParseException parseException)
{
    System.out.println(parseException.getMessage());
}
         if(computerDate.equals(internetDate))
         {
         SoftwareLicenseManager softwareLicenseManager=SoftwareLicenseManagerImpl.getSoftwareLicenseManager();
         isDateCorrected=true;
         softwareLicenseManager.updateLRDate(internetDate);
         }
                         }catch(BLException blException)
                {
                    JOptionPane.showMessageDialog(dialog,blException.getMessage());
                }
            if (isDateCorrected) {
                // Agar successful ho jaye, toh dark background aur popup dono hata do
                darkPane.setVisible(false);
                dialog.dispose();
                JOptionPane.showMessageDialog(parentFrame, "Date Verified! Starting system...");
            } else {
                JOptionPane.showMessageDialog(dialog, "Still incorrect. Please correct your date according to internet than try again", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));

        // 6. Dialog show karne se pehle ensure karo ki parent load ho chuka hai
        SwingUtilities.invokeLater(() -> {
            dialog.setVisible(true); // Yeh UI ko rok dega jab tak verify na ho
        });
    }


public static void showMacMisMatchPopup(JFrame parentFrame,String error) {
        
        // 1. Dark Background Apply Karna
        DarkGlassPane darkPane = new DarkGlassPane();
        parentFrame.setGlassPane(darkPane);
        darkPane.setVisible(true); // Pura background black/dim ho jayega

        // 2. Dialog Banana (parentFrame pass karna zaroori hai)
        JDialog dialog = new JDialog(parentFrame, "⚠️ Security Alert - HARDWARE_MISMATCH", true);
        dialog.setUndecorated(true); // OPTIONAL: Isse upar ka title bar (X button) puri tarah gayab ho jayega! Ekdum modern look.
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        // 3. UI Setup (Professional Look)
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(parentFrame); // Exact parent ke center mein
        
        // Panel setup with padding and white background
        JPanel mainPanel = new JPanel(new BorderLayout(10, 20));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        // 4. Warning Message
        JLabel warningLabel = new JLabel("<html><center><h3>HARDWARE_MISMATCH</h3>"+error+"</center></html>", SwingConstants.CENTER);
        warningLabel.setForeground(Color.RED);
        mainPanel.add(warningLabel, BorderLayout.CENTER);

        // 5. Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        JButton exitBtn = new JButton("Exit Software");


        buttonPanel.add(exitBtn);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);

        // --- BUTTON ACTIONS ---
        

        exitBtn.addActionListener(e -> System.exit(0));

        // 6. Dialog show karne se pehle ensure karo ki parent load ho chuka hai
        SwingUtilities.invokeLater(() -> {
            dialog.setVisible(true); // Yeh UI ko rok dega jab tak verify na ho
        });
    }



public static void showInActivePlanPopup(JFrame parentFrame) {
        
        // 1. Dark Background Apply Karna
        DarkGlassPane darkPane = new DarkGlassPane();
        parentFrame.setGlassPane(darkPane);
        darkPane.setVisible(true); // Pura background black/dim ho jayega

        // 2. Dialog Banana (parentFrame pass karna zaroori hai)
        JDialog dialog = new JDialog(parentFrame, "⚠️ Security Alert - In Active Plan", true);
        dialog.setUndecorated(true); // OPTIONAL: Isse upar ka title bar (X button) puri tarah gayab ho jayega! Ekdum modern look.
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        // 3. UI Setup (Professional Look)
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(parentFrame); // Exact parent ke center mein
        
        // Panel setup with padding and white background
        JPanel mainPanel = new JPanel(new BorderLayout(10, 20));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        // 4. Warning Message
        JLabel warningLabel = new JLabel("<html><center><h3>Your Plan Has Expired</h3>Your PathoDesk subscription has expired or is currently inactive.\nTo continue managing your lab and generating reports without\ninterruption, please renew your plan or enter a valid License Key</center></html>", SwingConstants.CENTER);
        warningLabel.setForeground(Color.RED);
        mainPanel.add(warningLabel, BorderLayout.CENTER);

        // 5. Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        JButton purchasePlanBtn = new JButton("Go to Activation Page");
        JButton exitBtn = new JButton("Exit Software");

        buttonPanel.add(purchasePlanBtn);
        buttonPanel.add(exitBtn);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);

        // --- BUTTON ACTIONS ---
        purchasePlanBtn.addActionListener(e -> {
             RegistrationPageUI r=new RegistrationPageUI();
             r.setVisible(true);
             parentFrame.dispose();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        // 6. Dialog show karne se pehle ensure karo ki parent load ho chuka hai
        SwingUtilities.invokeLater(() -> {
            dialog.setVisible(true); // Yeh UI ko rok dega jab tak verify na ho
        });
    }
    public static LocalDate getRealInternetDate() throws BLException
    {
        try
        {
            URL url=new URL("https://www.google.com");
            URLConnection connection=url.openConnection();
            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);
            connection.connect();
            Long internetTimeMillis=connection.getDate();
            
            LocalDate realDate=Instant.ofEpochMilli(internetTimeMillis).atZone(ZoneId.of("Asia/Kolkata")).toLocalDate();
            return realDate;  

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
            BLException blException=new BLException();
            blException.setGenericException("Internet connection is weak or disconnect, or Invalid date please correct from internet");
            throw blException;
        }
    }

}