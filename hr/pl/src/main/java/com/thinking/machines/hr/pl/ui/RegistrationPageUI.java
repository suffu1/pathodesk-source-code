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
import java.net.*;
import java.time.*;
import java.util.*;
import javax.crypto.*;
import javax.crypto.spec.*;

public class RegistrationPageUI extends JFrame {
    private LeftPanel leftPanel;
    private RightPanel rightPanel;
    private Container container;

    public RegistrationPageUI() {
        initComponent();
        setAppearence();
        addListeners();
    }

    public void initComponent() {
        try {
            Image icon = ImageIO.read(getClass().getResourceAsStream("/icons/appIcon.png"));
            this.setIconImage(icon);
        } catch (Exception e) {
            System.out.println("Logo not found :" + e.getMessage());
        }

        this.setTitle("PathoDesk v1.0");
        container = getContentPane();
        leftPanel = new LeftPanel();
        rightPanel = new RightPanel();
    }

    public void setAppearence() {
        setSize(800, 700);
        setMinimumSize(new Dimension(800, 550));
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Right side (Form) ke liye ScrollPane
        JScrollPane rightScroll = new JScrollPane(rightPanel);
        rightScroll.setBorder(null);
        rightScroll.getVerticalScrollBar().setUnitIncrement(16);
        rightScroll.getViewport().setBackground(Color.WHITE);

        // Left side (Logo + Text) ke liye ScrollPane
        JScrollPane leftScroll = new JScrollPane(leftPanel);
        leftScroll.setBorder(null);
        leftScroll.getVerticalScrollBar().setUnitIncrement(16);
        leftScroll.getViewport().setBackground(new Color(230, 240, 250));

        // JSplitPane se dono ko divide kiya hai
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, rightScroll, leftScroll);
        splitPane.setResizeWeight(0.5); 
splitPane.setDividerLocation(0.5); // Ye dono sections ko exactly 50-50 width me divide kar dega // Form ko default thoda zyada space milega
        splitPane.setDividerSize(0); // Divider line hide kar di hai
        splitPane.setBorder(null);

        container.setLayout(new BorderLayout());
        container.add(splitPane, BorderLayout.CENTER);
    }

    public void addListeners() {
    }

    class RightPanel extends JPanel {
        private JLabel registrationLabel, softwareActivationLabel, enterYDTR, labNameLabel, addressLabel, cityLabel, stateLabel;
        private JLabel mobile1Label, mobile2Label, emailLabel, disclaimerLabel, ownerNameLabel, userNameLabel, passwordLabel, licenseLabel, errorLabel;
        private JButton registerButton, closeButton, activateButton;
        private JTextArea labNameArea;
        private JTextField addressField, cityField, stateField, mobile1Field, mobile2Field, emailField, ownerNameField, userNameField, passwordField, licenseField;
        private JLabel generateLicenseLabel;
        private JLabel labNameError, addressError, cityError, stateError, mobile1Error, mobile2Error, emailError, ownerNameError, userNameError, passwordError;

        RightPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            setBackground(Color.WHITE);
            registrationLabel = new JLabel(" Registation Details");
            enterYDTR = new JLabel("Enter your details to register");
            labNameLabel = new JLabel("Enter Lab Name / Firm / Organization");
            addressLabel = new JLabel("Address");
            cityLabel = new JLabel("City");
            stateLabel = new JLabel("State");
            mobile1Label = new JLabel("Mobile 1.");
            mobile2Label = new JLabel("Mobile 2. (optional)");
            emailLabel = new JLabel("Email");
            ownerNameLabel = new JLabel("Owner Name");
            userNameLabel = new JLabel("User Name");
            passwordLabel = new JLabel("Password");
            licenseLabel = new JLabel("Enter License Key");
            softwareActivationLabel = new JLabel(" Software Activation");
            disclaimerLabel = new JLabel("Note: This license key is hardware-bound. Keys generated for other computers or expired keys are invalid.");
            errorLabel = new JLabel("");
            generateLicenseLabel = new JLabel("Don't have a key? Get one here");

            labNameError = new JLabel(""); labNameError.setForeground(Color.RED);
            addressError = new JLabel(""); addressError.setForeground(Color.RED);
            cityError = new JLabel(""); cityError.setForeground(Color.RED);
            stateError = new JLabel(""); stateError.setForeground(Color.RED);
            mobile1Error = new JLabel(""); mobile1Error.setForeground(Color.RED);
            mobile2Error = new JLabel(""); mobile2Error.setForeground(Color.RED);
            emailError = new JLabel(""); emailError.setForeground(Color.RED);
            ownerNameError = new JLabel(""); ownerNameError.setForeground(Color.RED);
            userNameError = new JLabel(""); userNameError.setForeground(Color.RED);
            passwordError = new JLabel(""); passwordError.setForeground(Color.RED);

            registerButton = new JButton("Register");
            registerButton.setBackground(new Color(99, 79, 227));
            registerButton.setForeground(Color.WHITE);
            registerButton.setFont(new Font("Verdana", Font.PLAIN, 16));
            
            closeButton = new JButton("Close Without Register");
            closeButton.setBackground(new Color(247, 37, 40));
            closeButton.setForeground(Color.WHITE);
            closeButton.setFont(new Font("Verdana", Font.PLAIN, 16));
            
            labNameArea = new JTextArea();
            labNameArea.setRows(2);
            labNameArea.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            labNameArea.setBackground(new Color(230, 240, 250));
            
            addressField = new JTextField(); cityField = new JTextField(); stateField = new JTextField();
            mobile1Field = new JTextField(); mobile2Field = new JTextField(); emailField = new JTextField();
            ownerNameField = new JTextField(); userNameField = new JTextField(); passwordField = new JTextField();
            licenseField = new JTextField();
            
            activateButton = new JButton("Activate");
        }

        public void setAppearence() {
            activateButton.setFont(new Font("Verdana", Font.PLAIN, 16));
            activateButton.setBackground(new Color(8, 153, 8));
            activateButton.setForeground(Color.WHITE);

            licenseField.setBackground(new Color(230, 240, 250));
            registrationLabel.setOpaque(true);
            registrationLabel.setBackground(new Color(30, 30, 70));
            registrationLabel.setForeground(Color.WHITE);
            registrationLabel.setFont(new Font("Verdana", Font.BOLD, 22));

            generateLicenseLabel.setForeground(Color.BLUE);
            generateLicenseLabel.setFont(new Font("Sans-serif", Font.PLAIN, 12));
            generateLicenseLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

            softwareActivationLabel.setBackground(new Color(30, 30, 70));
            softwareActivationLabel.setForeground(Color.WHITE);
            softwareActivationLabel.setOpaque(true);
            softwareActivationLabel.setFont(new Font("Verdana", Font.BOLD, 22));

            errorLabel.setFont(new Font("Arial", Font.BOLD, 12));
            errorLabel.setForeground(Color.RED);
            
            disclaimerLabel.setForeground(Color.GRAY);
            disclaimerLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            disclaimerLabel.setText("<html><body style='width:350px'>Note: This license key is hardware-bound. Keys generated for other computers or expired keys are invalid.</body></html>");

            // RESPONSIVE GRIDBAG LAYOUT
            setLayout(new GridBagLayout());
            int y = 0;

            put(registrationLabel, 0, y++, 4, 0, 8);

            put(labNameLabel, 0, y++, 4, 0, 0);
            put(labNameArea, 0, y++, 4, 0, 6);
            put(labNameError, 0, y++, 4, 0, 6);

            put(addressLabel, 0, y++, 4, 0, 0);
            put(addressField, 0, y++, 4, 0, 8);
            put(addressError, 0, y++, 4, 0, 6);

            put(cityLabel, 0, y, 2, 0, 0);       put(stateLabel, 2, y++, 2, 0, 0);
            put(cityField, 0, y, 2, 0, 8);       put(stateField, 2, y++, 2, 0, 8);
            put(cityError, 0, y, 2, 0, 6);       put(stateError, 2, y++, 2, 0, 6);

            put(mobile1Label, 0, y, 2, 0, 0);    put(mobile2Label, 2, y++, 2, 0, 0);
            put(mobile1Field, 0, y, 2, 0, 8);    put(mobile2Field, 2, y++, 2, 0, 8);
            put(mobile1Error, 0, y, 2, 0, 6);    put(mobile2Error, 2, y++, 2, 0, 6);

            put(emailLabel, 0, y, 2, 0, 0);      put(ownerNameLabel, 2, y++, 2, 0, 0);
            put(emailField, 0, y, 2, 0, 8);      put(ownerNameField, 2, y++, 2, 0, 8);
            put(emailError, 0, y, 2, 0, 6);      put(ownerNameError, 2, y++, 2, 0, 6);

            put(userNameLabel, 0, y, 2, 0, 0);   put(passwordLabel, 2, y++, 2, 0, 0);
            put(userNameField, 0, y, 2, 0, 8);   put(passwordField, 2, y++, 2, 0, 8);
            put(userNameError, 0, y, 2, 0, 6);   put(passwordError, 2, y++, 2, 0, 6);

            put(registerButton, 0, y, 2, 0, 10); put(closeButton, 2, y++, 2, 0, 10);

            put(softwareActivationLabel, 0, y++, 4, 0, 8);
            put(licenseLabel, 0, y, 2, 0, 0);
            put(generateLicenseLabel, 2, y++, 2, 0, 0);

            JPanel licensePanel = new JPanel(new BorderLayout(10, 0));
            licensePanel.setOpaque(false);
            licensePanel.add(licenseField, BorderLayout.CENTER);
            licensePanel.add(activateButton, BorderLayout.EAST);
            activateButton.setPreferredSize(new Dimension(150, 30));
            licenseField.setPreferredSize(new Dimension(100, 30));
            put(licensePanel, 0, y++, 4, 0, 8);

            put(errorLabel, 0, y++, 4, 0, 6);
            put(disclaimerLabel, 0, y++, 4, 0, 0);

            GridBagConstraints filler = new GridBagConstraints();
            filler.gridx = 0; filler.gridy = y; filler.gridwidth = 4; filler.weighty = 1.0;
            add(Box.createVerticalGlue(), filler);
        }

        private void put(Component c, int x, int y, int w, double wy, int ipady) {
            GridBagConstraints g = new GridBagConstraints();
            g.gridx = x; g.gridy = y; g.gridwidth = w;
            g.weightx = 1.0; g.weighty = wy;
            g.fill = GridBagConstraints.HORIZONTAL;
            g.anchor = GridBagConstraints.NORTHWEST;
            g.insets = new Insets(2, 10, 2, 10);
            g.ipady = ipady;
            add(c, g);
        }

        public boolean registerLabUser() {
            labNameError.setText(""); addressError.setText(""); cityError.setText(""); stateError.setText("");
            mobile1Error.setText(""); mobile2Error.setText(""); emailError.setText(""); ownerNameError.setText("");
            userNameError.setText(""); passwordError.setText("");

            String labName = labNameArea.getText().trim();
            String address = addressField.getText().trim();
            String city = cityField.getText().trim();
            String state = stateField.getText().trim();
            String mobile1 = mobile1Field.getText().trim();
            String mobile2 = mobile2Field.getText().trim();
            String email = emailField.getText().trim();
            String ownerName = ownerNameField.getText().trim();
            String userName = userNameField.getText().trim();
            String password = passwordField.getText().trim();

            LabProfile labProfile = new LabProfileImpl();
            labProfile.setLabName(labName); labProfile.setAddress(address); labProfile.setCity(city);
            labProfile.setState(state); labProfile.setMobile1(mobile1); labProfile.setMobile2(mobile2);
            labProfile.setEmail(email); labProfile.setOwnerName(ownerName); labProfile.setUserName(userName);
            labProfile.setPassword(password);

            try {
                LabProfileManager labProfileManager = LabProfileManagerImpl.getLabProfileManager();
                labProfileManager.add(labProfile);
            } catch (BLException blException) {
                if (blException.hasGenericException()) JOptionPane.showMessageDialog(RegistrationPageUI.this, blException.getGenericException());
                if (blException.hasExceptions()) {
                    java.util.List<String> properties = blException.getExceptions();
                    properties.forEach((property) -> {
                        if (property.equalsIgnoreCase("labName")) labNameError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("address")) addressError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("city")) cityError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("state")) stateError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("mobile1")) mobile1Error.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("mobile2")) mobile2Error.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("email")) emailError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("ownerName")) ownerNameError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("userName")) userNameError.setText(blException.getException(property));
                        if (property.equalsIgnoreCase("password")) passwordError.setText(blException.getException(property));
                    });
                }
                blException.printStackTrace();
                return false;
            }
            return true;
        }

        public void addListeners() {
            generateLicenseLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent ev) {
                    new Thread(() -> {
                        try {
                            String systemMac = null;
                            Enumeration<NetworkInterface> networks = NetworkInterface.getNetworkInterfaces();
                            while (networks.hasMoreElements()) {
                                NetworkInterface network = networks.nextElement();
                                if (network != null && !network.isLoopback() && !network.isVirtual()) {
                                    byte[] mac = network.getHardwareAddress();
                                    if (mac != null && mac.length == 6) {
                                        StringBuilder sb = new StringBuilder();
                                        for (int i = 0; i < mac.length; i++) {
                                            sb.append(String.format("%02X%s", (mac[i] & 0xFF), (i < mac.length - 1) ? "-" : ""));
                                        }
                                        systemMac = sb.toString();
                                        break;
                                    }
                                }
                            }
                            if (systemMac == null) {
                                throw new Exception("There is a problem in fetching system MAC address");
                            }

                            LabProfileManager labProfileManager = null;
                            String email = "";
                            try {
                                labProfileManager = LabProfileManagerImpl.getLabProfileManager();
                                LabProfile labProfile = labProfileManager.getProfile();
                                if(labProfile==null || labProfile.getEmail()==null || labProfile.getEmail().trim().length()==0) 
                                {
                                    JOptionPane.showMessageDialog(RegistrationPageUI.this,"Please create a lab profile first than try again");
                                    return;
                                }
                                email = labProfile.getEmail().trim();
                            } catch (BLException blException) {
                                blException.printStackTrace();
                                JOptionPane.showMessageDialog(RegistrationPageUI.this,"Please create a lab profile first thant try again");
                            }
         
String targetUrl = "https://pathodesk.in/FetchMacAddress.jsp?v="+ System.currentTimeMillis();
// String targetUrl="http://localhost:8080/pathodesk.in/FetchMacAddress.jsp?v="+ System.currentTimeMillis();
String htmlContent = "<!DOCTYPE html>"
      + "<html>"
      + "<head><meta charset='UTF-8'></head>"
      + "<body>"
      + "<form id='macForm' action='" + targetUrl + "' method='POST'>"
      + "<input type='hidden' id='macAddress' name='macAddress' value='" + systemMac + "'>"
      + "<input type='hidden' id='email' name='email' value='" + email + "'>"
      + "</form>"
      + "<script>"
      + "document.getElementById('macForm').submit();"
      + "</script>"
      + "</body>"
      + "</html>";

java.io.File tempFile =
        java.io.File.createTempFile("redirect_", ".html");

java.nio.file.Files.write(
        tempFile.toPath(),
        htmlContent.getBytes(java.nio.charset.StandardCharsets.UTF_8)
);

java.awt.Desktop.getDesktop().browse(tempFile.toURI());
tempFile.deleteOnExit();
                        } catch (Exception exception) {
                            JOptionPane.showMessageDialog(RegistrationPageUI.this, exception.getMessage());
                        }
                    }).start();
                }
            });

            labNameArea.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) addressField.requestFocus();
                }
            });
            addressField.addActionListener(e -> cityField.requestFocus());
            cityField.addActionListener(e -> stateField.requestFocus());
            stateField.addActionListener(e -> mobile1Field.requestFocus());
            mobile1Field.addActionListener(e -> mobile2Field.requestFocus());
            mobile2Field.addActionListener(e -> emailField.requestFocus());
            emailField.addActionListener(e -> ownerNameField.requestFocus());
            ownerNameField.addActionListener(e -> userNameField.requestFocus());
            userNameField.addActionListener(e -> passwordField.requestFocus());
            passwordField.addActionListener(e -> registerButton.doClick());

            activateButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    String licenseKey = licenseField.getText().trim();
                    LicenseValidator vl = new LicenseValidator();
                    String validationString = vl.validateKey(licenseKey);
                    
                    if (validationString.equalsIgnoreCase("INVALID_FORMAT")) {
                        errorLabel.setForeground(Color.RED);
                        errorLabel.setText("Invalid or Fake Key");
                        licenseField.requestFocus();
                    } else if (validationString.equalsIgnoreCase("HARDWARE_MISMATCH")) {
                        errorLabel.setForeground(Color.RED);
                        errorLabel.setText("Piracy Detected! This key belongs to another PC.");
                        licenseField.requestFocus();
                    } else if (validationString.equalsIgnoreCase("EXPIRED")) {
                        licenseField.requestFocus();
                        errorLabel.setForeground(Color.RED);
                        errorLabel.setText("Plan Expired! Please renew your license.");
                    } else if (validationString.equalsIgnoreCase("TAMPERED_KEY")) {
                        licenseField.requestFocus();
                        errorLabel.setForeground(Color.RED);
                        errorLabel.setText("Invalid Key, please type valid key");
                    } else {
                        boolean isDateCorrected = false;
                        try {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
                            LocalDate localDate = SecurityBlocker.getRealInternetDate();
                            Date internetDate = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                            String internetDateString = simpleDateFormat.format(internetDate);
                            String computerDateString = simpleDateFormat.format(new java.util.Date());
                            Date computerDate = null;
                            try {
                                internetDate = simpleDateFormat.parse(internetDateString);
                                computerDate = simpleDateFormat.parse(computerDateString);
                            } catch (ParseException parseException) {
                                System.out.println(parseException.getMessage());
                            }

                            if (computerDate.equals(internetDate)) {
                                SoftwareLicenseManager softwareLicenseManager = SoftwareLicenseManagerImpl.getSoftwareLicenseManager();
                                isDateCorrected = true;
                                softwareLicenseManager.updateLRDate(internetDate);
                            }
                            if (isDateCorrected == false) {
                                licenseField.requestFocus();
                                BLException blException = new BLException();
                                blException.setGenericException("Please correct your date according to internet than try again");
                                errorLabel.setForeground(Color.RED);
                                errorLabel.setText("Please correct your date according to internet than try again");
                                return;
                            }
                          licenseField.setText("");
                            errorLabel.setForeground(new Color(44, 212, 79));
                            errorLabel.setText("Software Activated Successfully! Plan type : " + validationString);
                            String[] licenseData = validationString.split("\\|");
                            String planType = licenseData[1];
                            String expiryDateString = licenseData[2].replace("-", "/");
                            Date expiryDate = null;
                            try {
                                expiryDate = simpleDateFormat.parse(expiryDateString);
                            } catch (ParseException pe) {
                                System.out.println(pe.getMessage());
                            }
                          SoftwareLicense softwareLicense = null;
try {
    SoftwareLicenseManager softwareLicenseManager = SoftwareLicenseManagerImpl.getSoftwareLicenseManager();
    softwareLicense = softwareLicenseManager.getLicense(); // Corrected manager reference
} catch (BLException blException) {
    softwareLicense = null;
}

Date todayDate = new java.util.Date();

if (softwareLicense != null) {
    softwareLicense.setLicenseKey(licenseKey);
    softwareLicense.setPlanType(planType);
    softwareLicense.setActivationDate(todayDate);

    // Modern License Rollover / Renewal Logic
    if (softwareLicense.getExpiryDate() != null && !todayDate.after(softwareLicense.getExpiryDate())) {
        // CASE 1: License ABHI EXPIRE NAHI HUA HAI (Rollover / Stack days)
        // Naye plan ke total milliseconds nikal kar purane remaining expiry date me add kar rahe hain
        long newPlanDurationInMillis = expiryDate.getTime() - todayDate.getTime();
        long extendedExpiryMillis = softwareLicense.getExpiryDate().getTime() + newPlanDurationInMillis;
        
        softwareLicense.setExpiryDate(new Date(extendedExpiryMillis));
    } else {
        // CASE 2: License EXPIRE HO CHUKA HAI (Fresh start from today)
        softwareLicense.setExpiryDate(expiryDate);
    }

    softwareLicense.setLastRecordedDate(todayDate);
} else {
    // CASE 3: PEHLI BAR LICENSE ACTIVATION
    softwareLicense = new SoftwareLicenseImpl();
    softwareLicense.setLicenseKey(licenseKey);
    softwareLicense.setPlanType(planType);
    softwareLicense.setActivationDate(todayDate);
    softwareLicense.setExpiryDate(expiryDate);
    softwareLicense.setLastRecordedDate(todayDate);
}

SoftwareLicenseManager softwareLicenseManager = SoftwareLicenseManagerImpl.getSoftwareLicenseManager();
UsedLicenseManager usedLicenseManager = UsedLicenseManagerImpl.getUsedLicenseManager();
UsedLicense usedLicense = new UsedLicenseImpl();

usedLicense.setLicenseKey(licenseKey);
usedLicenseManager.addUsedLicense(usedLicense);
if(softwareLicenseManager.licenseExists()) softwareLicenseManager.updateLicense(softwareLicense);
else softwareLicenseManager.addLicense(softwareLicense);
                        } catch (BLException blException) {
                            errorLabel.setForeground(Color.RED);
                            errorLabel.setText(blException.getMessage());
                            System.out.println(blException.getMessage());
                            blException.printStackTrace();
                            if (blException.hasGenericException()) errorLabel.setText(blException.getGenericException());
                        }
                    }
                }
            });

            closeButton.addActionListener(e -> {
                LoginUI loginUI = new LoginUI();
 loginUI.setExtendedState(JFrame.MAXIMIZED_BOTH);

                loginUI.setVisible(true);

                dispose();
            });

            registerButton.addActionListener(e -> {
                if (registerLabUser()) {
                    JOptionPane.showMessageDialog(RegistrationPageUI.this, "Registration success full, login to access your dashboard");
                    LoginUI loginUI = new LoginUI();
                    loginUI.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    loginUI.setVisible(true);
                    dispose();
                }
            });
        }
    }

    class LeftPanel extends JPanel {
        private ImageIcon logoImage;
        private JLabel logoLabel;
        private JTextArea headingTextArea;
        private JTextArea paraTextArea;

        public LeftPanel() {
            initComponent();
            setAppearence();
            addListeners();
        }

        public void initComponent() {
            // Fixed sizes removed so it can breathe and respond
            setBackground(new Color(230, 240, 250));

            headingTextArea = new JTextArea("");
            paraTextArea = new JTextArea("");

            logoImage = new ImageIcon(this.getClass().getResource("/icons/PATHOSYNC.png"));
            logoLabel = new JLabel(new ImageIcon(logoImage.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH)));
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }

        public void setAppearence() {
            headingTextArea.setFont(new Font("Verdana", Font.BOLD, 25));
            paraTextArea.setFont(new Font("Verdana", Font.PLAIN, 15));
            headingTextArea.setForeground(new Color(84, 110, 122));
            paraTextArea.setForeground(new Color(84, 110, 122));
            
            headingTextArea.append("Advanced Pathology Workspace");
            paraTextArea.append("Optimize your diagnostic center. Effectively organize patient records generate comprehensive test reports, and track daily billing securely through this highly efficient, integrated software.");

            headingTextArea.setLineWrap(true);
            headingTextArea.setWrapStyleWord(true);
            headingTextArea.setEditable(false);
            headingTextArea.setOpaque(false);

            paraTextArea.setLineWrap(true);
            paraTextArea.setWrapStyleWord(true);
            paraTextArea.setEditable(false);
            paraTextArea.setOpaque(false);

            // Responsive Layout Management
            setLayout(new GridBagLayout());
            GridBagConstraints g = new GridBagConstraints();
            g.gridx = 0;
            g.weightx = 1.0;
            g.insets = new Insets(8, 30, 8, 30);

            // Top vertical glue
            g.gridy = 0; g.weighty = 1.0; g.fill = GridBagConstraints.NONE;
            add(Box.createVerticalGlue(), g);

            // Logo
            g.weighty = 0;
            g.gridy = 1; g.anchor = GridBagConstraints.CENTER; g.fill = GridBagConstraints.NONE;
            add(logoLabel, g);

            // Heading
            g.gridy = 2; g.fill = GridBagConstraints.HORIZONTAL;
            add(headingTextArea, g);

            // Paragraph
            g.gridy = 3; g.fill = GridBagConstraints.HORIZONTAL;
            add(paraTextArea, g);

            // Bottom vertical glue
            g.gridy = 4; g.weighty = 1.0; g.fill = GridBagConstraints.NONE;
            add(Box.createVerticalGlue(), g);
        }

        public void addListeners() {
        }
    }
}