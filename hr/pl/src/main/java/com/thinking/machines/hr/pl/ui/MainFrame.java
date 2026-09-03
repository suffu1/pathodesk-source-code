    package com.thinking.machines.hr.pl.ui;
    import javax.imageio.*;
    import java.io.*;
    import java.time.*;
    import com.thinking.machines.hr.bl.exceptions.*;
    import com.thinking.machines.hr.pl.notifications.*;
    import com.thinking.machines.hr.bl.interfaces.pojo.*;
    import com.thinking.machines.hr.bl.pojo.*;
    import com.thinking.machines.hr.bl.interfaces.manager.*;
    import com.thinking.machines.hr.bl.manager.*;
    import com.thinking.machines.hr.pl.util.*;
    import java.util.*;
    import java.text.*;
    import java.awt.*;
    import javax.swing.*;
    import javax.swing.table.*;
    import javax.swing.event.*;
    import java.awt.event.*;
    public class MainFrame extends JFrame
    {
        private SoftwareLicense softwareLicense;
    private MenuBarPanel menuBarPanel;
    private NavigationBarPanel navigationBarPanel;
    private FooterPanel footerPanel;
    private Container container;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private MainPanel mainPanel;
    private DashboardUI dashboardUI;
    private PatientEntryUI patientEntryUI;
    private TestReportUI testReportUI;
    private TestReportUI completeTest;
    private TestReportUI pendingTest;
    private TestReportEntryUI testReportEntryUI;
    private TestMasterUI testMasterUI;
    private TestGroupUI testGroupUI;
    private TestPackageUI testPackageUI;
    private LedgerUI ledgerUI;
    private OutstandingUI outstandingUI;
    private DoctorMasterUI doctorMasterUI;
    private DoctorSummaryUI doctorSummaryUI;
    private DoctorSharingUI doctorSharingUI;
    private QuickPaymentUI quickPaymentUI;
    private QuickReceiptUI quickReceiptUI;
    private CalculatorUI calculatorUI;
    private TestSummaryUI testSummaryUI;
    private CardLayout cardLayout;
    private SoftwareLicenseManager softwareLicenseManager;
    private LabProfile labProfile=null;
    private     SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
    public MainFrame()  throws BLException
    {
        System.setProperty("sun.java2d.uiscale","1.0");
    initComponent();
    setAppearence();
    addListener();

    if(isPlanActive())
    {
        
    String softwareName= "PathoDesk v1.0";
            String labName= labProfile.getLabName();
            String planType=softwareLicense.getPlanType();
            String expiryDate=simpleDateFormat.format(softwareLicense.getExpiryDate());
            String finalTitle= softwareName+"    |   Licensed To:  "+labName
                                            +"    |   Current Plan:  "+planType
                                            +"    |   Expires On:  "+expiryDate;
    this.setTitle(finalTitle);
        
    }

    }
    public boolean isPlanActive()  throws BLException
    {
        boolean isPlanActive=false;

        
        isPlanActive = softwareLicenseManager.isPlanActive();


        if(isPlanActive==false)
        {
            boolean isTrialUsed=false;
            LabProfileManager labProfileManager=LabProfileManagerImpl.getLabProfileManager();
            isTrialUsed=labProfileManager.isTrialUsed();
            if(isTrialUsed==false)
            {
            
                boolean isDateCorrected = false; // Yahan real internet check logic aayega

                        LocalDate localDatec=SecurityBlocker.getRealInternetDate();
                        Date internetDate=Date.from(localDatec.atStartOfDay(ZoneId.systemDefault()).toInstant());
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
                if (isDateCorrected==false) {
                    BLException blException=new BLException();
                    blException.setGenericException("Please correct your date according to internet than try again ");
                    dispose();
                    throw blException;
                }

                softwareLicense=new SoftwareLicenseImpl();
                softwareLicense.setPlanType("Trial");
                softwareLicense.setLicenseKey("FREE-TRIAL-15-DAYS");

    LocalDate localDate=LocalDate.now().plusDays(15);

                String stringDate=simpleDateFormat.format(new java.util.Date());
                Date activationDate=null;
                try
                {
                activationDate=simpleDateFormat.parse(stringDate);
                }catch(ParseException parseException)
                {
    BLException blException=new BLException();
    blException.setGenericException(parseException.getMessage());
    throw blException;
                }
                Date expiryDate= java.util.Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

                softwareLicense.setActivationDate(activationDate);
                softwareLicense.setExpiryDate(expiryDate);
                softwareLicense.setLastRecordedDate(activationDate);

                softwareLicenseManager.addLicense(softwareLicense);
                labProfileManager.updateTrialUsed(true);
    JOptionPane.showMessageDialog(MainFrame.this, 
        "🎉 Congratulations! Your 15-Days Smart Trial is Activated.\nEnjoy frictionless pathology reporting!", 
        "Trial Activated", 
        JOptionPane.INFORMATION_MESSAGE);
        isPlanActive=true;
            }else
            {
                SecurityBlocker.showInActivePlanPopup(MainFrame.this);
            }
        
        }else
        {
            softwareLicense=softwareLicenseManager.getLicense();
            String validationString=LicenseValidator.validateKey(softwareLicense.getLicenseKey());
                    if(validationString.equalsIgnoreCase("HARDWARE_MISMATCH"))
                    {
                        SecurityBlocker.showMacMisMatchPopup(MainFrame.this,"This PathoDesk license is registered to another computer. \n Copying or transferring the software to an unauthorized machine is not allowed. \n Please purchase a new license for this computer to continue.");
                    }
                    
            Date lastRecordedDate=softwareLicense.getLastRecordedDate();
            Date todayDate=new java.util.Date();

            String lRDateString=simpleDateFormat.format(lastRecordedDate);
            String todayDateString=simpleDateFormat.format(todayDate);
            try
        {
            lastRecordedDate=simpleDateFormat.parse(lRDateString);
            todayDate=simpleDateFormat.parse(todayDateString);

        }catch(ParseException pe)
        {        
        }
                if(todayDate.before(lastRecordedDate))
            {
                            SecurityBlocker.showDateMismatchPopup(MainFrame.this);
            }else
            {
                lastRecordedDate=new java.util.Date();
                softwareLicenseManager.updateLRDate(lastRecordedDate);
            }
            

            System.out.println("Your trial plan is active");
        }
        return isPlanActive;
    }
    public void initComponent() throws BLException
    {
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
    softwareLicenseManager=SoftwareLicenseManagerImpl.getSoftwareLicenseManager();
        try
        {
            ImageIcon icon= new ImageIcon(getClass().getResource("/icons/appIcon.png")); 
            Image scaledImage=icon.getImage().getScaledInstance(512,512,Image.SCALE_SMOOTH);
    this.setIconImage(scaledImage);
            }catch(Exception e)
        { System.out.println("Logo not found :"+e.getMessage());}
            

    LabProfileManager labProfileManager=null;
        
        SoftwareLicense softwareLicense=null;
        try
        {
        softwareLicense=softwareLicenseManager.getLicense();
        labProfileManager=LabProfileManagerImpl.getLabProfileManager();
        labProfile=labProfileManager.getProfile();
        }catch(BLException blException)
        {
            blException.printStackTrace();
            JOptionPane.showMessageDialog(MainFrame.this,blException.getMessage());
        }


        mainPanel=new MainPanel();
    dashboardUI=new DashboardUI();
    leftPanel=new JPanel();
    rightPanel=new JPanel();
    menuBarPanel=new MenuBarPanel();
    navigationBarPanel=new NavigationBarPanel();
    footerPanel=new FooterPanel();
    container=getContentPane();

    }
public void setAppearence()
{

    setBackground(new Color(230, 240, 250));

    Dimension d = Toolkit.getDefaultToolkit().getScreenSize();

    leftPanel.setLayout(new BorderLayout());
    rightPanel.setLayout(new BorderLayout());
    container.setLayout(new BorderLayout());
 
    footerPanel.setPreferredSize(
        new Dimension(d.width-250+50, 130)
    );
 

    // Main Panel + Footer
    leftPanel.add(mainPanel, BorderLayout.CENTER);
    leftPanel.add(footerPanel, BorderLayout.SOUTH);

    // Navigation Bar
    rightPanel.add(navigationBarPanel, BorderLayout.CENTER);

    navigationBarPanel.setPreferredSize(
        new Dimension(200, d.height)
    );

    // Navigation bar WEST side
    container.add(rightPanel, BorderLayout.WEST);

    // Main content CENTER
    container.add(leftPanel, BorderLayout.CENTER);
     container.add(menuBarPanel,BorderLayout.NORTH);
    setSize(1000, 700);
    // setResizable(false);
    setLocationRelativeTo(null);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
    public void testReportEntryUISetVisible(int labNo) 
    {
        try
        {
            if(testReportEntryUI != null) {
                MainFrame.this.mainPanel.remove(testReportEntryUI); //[cite: 7]
            }

            // Aapka form yahan labNo le kar ban raha hai
            testReportEntryUI = new TestReportEntryUI(MainFrame.this.mainPanel, labNo); //[cite: 7]

            // --- SIRF YEH NAYA LISTENER ADD KARNA HAI ---
            // Jab user TestReportEntryUI form ke andar "Add More Test" par click karega, 
            // toh wo apne aap yahan is current labNo ko bhej dega
            testReportEntryUI.setAddMoreTestListener(new TestReportEntryUI.AddMoreTestListener() {
                public void onAddMoreTestClicked(int labNoToEdit) {
                    // Seedha Patient Entry form me data load karo
                    MainFrame.this.patientEntryUI.loadPatientDataByLabNo(labNoToEdit); 
                    
                    // Card switch kardo
                    MainFrame.this.mainPanel.cardLayout.show(MainFrame.this.mainPanel, "patientEntryUI"); 
                }
            });
            // ------------------------------------

            MainFrame.this.mainPanel.add(testReportEntryUI, "testReportEntryUI"); //[cite: 7]
            MainFrame.this.mainPanel.cardLayout.show(mainPanel,"testReportEntryUI"); //[cite: 7]
            MainFrame.this.mainPanel.revalidate(); //[cite: 7]
            MainFrame.this.mainPanel.repaint(); //[cite: 7]

        } catch(BLException blException) {
            System.out.println(blException.getMessage()); //[cite: 7]
        }
    }
    public void addListener()
    {}
    public class MainPanel extends JPanel
    {
    CardLayout cardLayout;
    public MainPanel() throws BLException
    {
    initComponent();
    setAppearence();
    addListener();
    }
    public PatientEntryUI getPatientEntryUI()
    {                
        return patientEntryUI;
    }

    void initComponent() throws BLException
    {
    cardLayout=new CardLayout();
    dashboardUI=new DashboardUI();
    dashboardUI.setListener(new TestReportEntryUIListener(){
        public void onTestReportTableClicked(int labNo)
        {
            testReportEntryUISetVisible(labNo);
        }
    });
    patientEntryUI=new PatientEntryUI(this);

    testReportUI=new TestReportUI(this,"both");
    testReportUI.setListener(new TestReportEntryUIListener(){
        public void onTestReportTableClicked(int labNo)
        {
    testReportEntryUISetVisible(labNo);
        }
    }
    );//done done

    completeTest=new TestReportUI(this,"complete");
    completeTest.setListener(new TestReportEntryUIListener(){
        public void onTestReportTableClicked(int labNo)
        {
    testReportEntryUISetVisible(labNo);
        }
    }
    );


    pendingTest=new TestReportUI(this,"pending");
    pendingTest.setListener(new TestReportEntryUIListener(){
        public void onTestReportTableClicked(int labNo)
        {
    testReportEntryUISetVisible(labNo);
        }
    }
    );


    testMasterUI=new TestMasterUI(this);
    testPackageUI=new TestPackageUI(this);
    ledgerUI=new LedgerUI(this);
    outstandingUI=new OutstandingUI(this);
    doctorSummaryUI=new DoctorSummaryUI(this);
    doctorSharingUI=new DoctorSharingUI(this);
    quickPaymentUI=new QuickPaymentUI(this);
    quickReceiptUI=new QuickReceiptUI(this);
    testSummaryUI=new TestSummaryUI(this);

    setLayout(cardLayout);
    add(dashboardUI,"dashboardUI");
    add(patientEntryUI,"patientEntryUI");
    add(testReportUI,"testReportUI");

    add(completeTest,"completeTest");
    add(pendingTest,"pendingTest");
    add(testMasterUI,"testMasterUI");
    add(testPackageUI,"testPackageUI");
    add(ledgerUI,"ledgerUI");
    add(outstandingUI,"outstandingUI");
    add(doctorSummaryUI,"doctorSummaryUI");
    add(doctorSharingUI,"doctorSharingUI");
    add(quickPaymentUI,"quickPaymentUI");
    add(quickReceiptUI,"quickReceiptUI");
    add(testSummaryUI,"testSummaryUI");
    }
    public void setAppearence()
    {}
    public void addListener()
    {}
    }class MenuBarPanel extends JMenuBar
    {
        private JMenu file;
        private JMenu masters;
        private JMenu help;

        private JMenuItem backupData;
        private JMenuItem changePassword;
        private JMenuItem updateProfile;
        private JMenuItem logout;

        private JMenuItem addNewDoctor;
        private JMenuItem addNewTest;

        private JMenuItem aboutPathosync;
        private JMenuItem sendFeedBack;
        private JMenuItem contactSupport;

        MenuBarPanel()
        {
            initComponent();
            setAppearance();
            addListener();
        }

        public void initComponent()
        {
            file = new JMenu("File");
            masters = new JMenu("Masters");
            help = new JMenu("Help");

            backupData = new JMenuItem("Backup Data");
            changePassword = new JMenuItem("Change Password");
            updateProfile = new JMenuItem("Update Profile");
            logout = new JMenuItem("Logout");

            addNewDoctor = new JMenuItem("Add New Doctor");
            addNewTest = new JMenuItem("Add New Test/Package");

            aboutPathosync = new JMenuItem("About PathoSync");
            sendFeedBack = new JMenuItem("Send Feedback");
            contactSupport = new JMenuItem("Contact Support");
        }

        public void setAppearance()
        {
            file.add(backupData);
            file.add(changePassword);
            file.add(updateProfile);
            file.add(logout);

            masters.add(addNewDoctor);
            masters.add(addNewTest);

            help.add(aboutPathosync);
            help.add(sendFeedBack);
            help.add(contactSupport);

            add(file);
            add(masters);
            add(help);
        }


        public void addListener()
        {
            changePassword.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent ev)
                {
                    ChangePasswordUI changePasswordUI =
                        new ChangePasswordUI();

                    changePasswordUI.setVisible(true);
                    dispose();
                }
            });

            updateProfile.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent ev)
                {
                    UpdateLabProfileUI updateLabProfileUI =
                        new UpdateLabProfileUI();

                    updateLabProfileUI.setVisible(true);
                    dispose();
                }
            });

            logout.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent ev)
                {
                    LoginUI loginUI = new LoginUI();

                    loginUI.setVisible(true);
                    dispose();
                }
            });

            addNewDoctor.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent ev)
                {
                    doctorMasterUI =
                        new DoctorMasterUI(MainFrame.this);

                    doctorMasterUI.setVisible(true);
                }
            });

            addNewTest.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent ev)
                {
                    MainFrame.this.mainPanel.cardLayout.show(
                        mainPanel,
                        "testPackageUI"
                    );
                }
            });
        }
    }
    class NavigationBarPanel extends JPanel
    {
    private JButton logoutButton;
    private JButton dashboardButton;
    private JButton patientEntryButton;
    private JButton testReportButton;
    private JButton pendingReportsButton;
    private JButton completeReportsButton;
    private JButton entryRegisterButton;
    private JButton doctorCommReportButton;
    private JButton doctorSharingButton;
    private JButton testMasterButton;
    private JButton testGroupButton;
    private JButton testPackageButton;
    private JButton doctorMasterButton;
    private JButton quickPaymentButton;
    private JButton quickReceiptButton;
    private JButton ledgerButton;
    private JButton outstandingButton;
    private JButton calculatorButton;
    private JButton testSummaryButton;
    private Color buttonColor;
    NavigationBarPanel()
    {
    initComponent();
    setAppearence();
    addListener();
    }
    public void initComponent()
    {
    buttonColor=new Color(30, 30, 70);
    logoutButton=new JButton("Logout");
    logoutButton.setForeground(Color.WHITE);
    logoutButton.setBackground(new Color(80, 200, 120));
    dashboardButton=new JButton("Ctrl + D - Dashboard");
    dashboardButton.setBackground(buttonColor);
    dashboardButton.setForeground(Color.WHITE);
    setBackground(buttonColor);
    setForeground(Color.WHITE);
    patientEntryButton=new JButton("Ctrl + E - Patient Entry");
    patientEntryButton.setBackground(buttonColor);
    patientEntryButton.setForeground(Color.WHITE);
    testReportButton=new JButton("Ctrl + R - Test Report");
    testReportButton.setBackground(buttonColor);
    testReportButton.setForeground(Color.WHITE);
    pendingReportsButton=new JButton("Ctrl + A - Pending Reports");
    pendingReportsButton.setBackground(buttonColor);
    pendingReportsButton.setForeground(Color.WHITE);

    completeReportsButton=new JButton("Ctrl + C - Complete Reports");
    completeReportsButton.setBackground(buttonColor);
    completeReportsButton.setForeground(Color.WHITE);

    //entryRegisterButton=new JButton("Ctrl + RT - Entry Register");
    //entryRegisterButton.setBackground(buttonColor);
    //entryRegisterButton.setForeground(Color.WHITE);

    doctorCommReportButton=new JButton("Ctrl + M - Doctor Report");
    doctorCommReportButton.setBackground(buttonColor);
    doctorCommReportButton.setForeground(Color.WHITE);

    doctorSharingButton=new JButton("Ctrl + K - Doctor Sharing");
    doctorSharingButton.setBackground(buttonColor);
    doctorSharingButton.setForeground(Color.WHITE);

    testMasterButton=new JButton("Ctrl + T - Test Master");
    testMasterButton.setBackground(buttonColor);
    testMasterButton.setForeground(Color.WHITE);

    testGroupButton=new JButton("Ctrl + G - Test Group");
    testGroupButton.setBackground(buttonColor);
    testGroupButton.setForeground(Color.WHITE);

    testPackageButton=new JButton("Ctrl + Z - Test Package");
    testPackageButton.setBackground(buttonColor);
    testPackageButton.setForeground(Color.WHITE);

    doctorMasterButton=new JButton("Ctrl + N - Doctor Master");
    doctorMasterButton.setBackground(buttonColor);
    doctorMasterButton.setForeground(Color.WHITE);

    quickPaymentButton=new JButton("F1 - Quick Payment");
    quickPaymentButton.setBackground(buttonColor);
    quickPaymentButton.setForeground(Color.WHITE);

    quickReceiptButton=new JButton("F2 - Quick Receipt");
    quickReceiptButton.setBackground(buttonColor);
    quickReceiptButton.setForeground(Color.WHITE);

    ledgerButton=new JButton("Ctrl + L - Ledger");
    ledgerButton.setBackground(buttonColor);
    ledgerButton.setForeground(Color.WHITE);

    outstandingButton=new JButton("Ctrl + Y - Outstanding");
    outstandingButton.setBackground(buttonColor);
    outstandingButton.setForeground(Color.WHITE);

    calculatorButton=new JButton("F11 - Calculator");
    calculatorButton.setBackground(buttonColor);
    calculatorButton.setForeground(Color.WHITE);

    testSummaryButton=new JButton("Ctrl + H - Test Summary");
    testSummaryButton.setBackground(buttonColor);
    testSummaryButton.setForeground(Color.WHITE);

    setBorder(BorderFactory.createLineBorder(Color.GRAY));
    setBackground(new Color(30, 30, 70));
    //setForeground(new Color(44, 62, 80));
    //navigationBarPanel.setBounds(lm+(d.width-200),tm+0,200,d.height);
    Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
    setLocation(d.width-255,0);
    }
    public void setAppearence()
    {
    this.setLayout(new GridLayout(25,1));
    add(dashboardButton);
    add(patientEntryButton);
    add(testReportButton);
    add(pendingReportsButton);
    add(completeReportsButton);
    //add(entryRegisterButton);
    add(doctorCommReportButton);
    add(doctorSharingButton);
    add(testMasterButton);
    add(testGroupButton);
    add(testPackageButton);
    add(testSummaryButton);
    add(quickPaymentButton);
    add(quickReceiptButton);
    add(calculatorButton);
    add(doctorMasterButton);
    add(outstandingButton);
    add(ledgerButton);
    add(new Label(""));
    add(new Label(""));
    add(logoutButton);
    }
    public void addListener()
    {

    dashboardButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {

    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"dashboardUI");
    }
    });
    patientEntryButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"patientEntryUI");
    }
    });
    testReportButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"testReportUI");
    }
    });
    pendingReportsButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"pendingTest");
    }
    });
    completeReportsButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"completeTest");
    }
    });
    testMasterButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"testMasterUI");
    }
    });
    testGroupButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    testGroupUI=new TestGroupUI(MainFrame.this);
    testGroupUI.setVisible(true);
    }
    });
    testPackageButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.mainPanel.cardLayout.show(mainPanel,"testPackageUI");
    }
    });
    ledgerButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"ledgerUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });
    outstandingButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"outstandingUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });
    doctorMasterButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.doctorMasterUI=new DoctorMasterUI(MainFrame.this);
    MainFrame.this.doctorMasterUI.setVisible(true);
    }
    });

    doctorCommReportButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"doctorSummaryUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });
    doctorSharingButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"doctorSharingUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });

    quickPaymentButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"quickPaymentUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });
    quickReceiptButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"quickReceiptUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });
    calculatorButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    MainFrame.this.calculatorUI=new CalculatorUI(MainFrame.this);
    MainFrame.this.calculatorUI.setVisible(true);
    }
    });

    testSummaryButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
    // MainFrame.this.mainPanel.cardLayout.show(mainPanel,"testSummaryUI");
    JOptionPane.showMessageDialog(MainFrame.this,"Premium Feature! This module will be unlocked in PathoDesk Version 2.0. Coming Soon!");
    }
    });


    //key binding(shorcuts)

    InputMap inputMap=getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
    ActionMap actionMap=this.getActionMap();

    //shortcut 1: Ctrl+D (Dashboard)
    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_D,InputEvent.CTRL_DOWN_MASK),"ClickDashboard");
    actionMap.put("ClickDashboard",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    dashboardButton.doClick();
    }
    });
    logoutButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            LoginUI loginUI=new LoginUI();
            loginUI.setVisible(true);
            dispose();
        }
    });
    //shortcut 2: Ctrl+E(patient Entry)

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_E,InputEvent.CTRL_DOWN_MASK),"ClickPatientEntry");
    actionMap.put("ClickPatientEntry",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    patientEntryButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_R,InputEvent.CTRL_DOWN_MASK),"ClickTestReport");
    actionMap.put("ClickTestReport",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    testReportButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_A,InputEvent.CTRL_DOWN_MASK),"ClickPendingReports");
    actionMap.put("ClickPendingReports",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    pendingReportsButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_C,InputEvent.CTRL_DOWN_MASK),"ClickCompleteReports");
    actionMap.put("ClickCompleteReports",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    completeReportsButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_M,InputEvent.CTRL_DOWN_MASK),"ClickDoctorCommisionRe");
    actionMap.put("ClickDoctorCommisionRe",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    doctorCommReportButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_K,InputEvent.CTRL_DOWN_MASK),"ClickDoctorCommisionSh");
    actionMap.put("ClickDoctorCommisionSh",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    doctorSharingButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_T,InputEvent.CTRL_DOWN_MASK),"ClickTestMaster");
    actionMap.put("ClickTestMaster",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    testMasterButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_G,InputEvent.CTRL_DOWN_MASK),"ClickTestGroup");
    actionMap.put("ClickTestGroup",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    testGroupButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_Z,InputEvent.CTRL_DOWN_MASK),"ClickTestPackage");
    actionMap.put("ClickTestPackage",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    testPackageButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_H,InputEvent.CTRL_DOWN_MASK),"ClickTestSummary");
    actionMap.put("ClickTestSummary",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    testSummaryButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F1,0),"ClickQuickPayment");
    actionMap.put("ClickQuickPayment",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    quickPaymentButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F2,0),"ClickQuickReceipt");
    actionMap.put("ClickQuickReceipt",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    quickReceiptButton.doClick();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F11,0),"ClickCalculator");
    actionMap.put("ClickCalculator",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    calculatorButton.doClick();
    }
    });
    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_N,InputEvent.CTRL_DOWN_MASK),"ClickDoctorMaster");
    actionMap.put("ClickDoctorMaster",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    doctorMasterButton.doClick();
    }
    });
    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_Y,InputEvent.CTRL_DOWN_MASK),"ClickOutstanding");
    actionMap.put("ClickOutstanding",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    outstandingButton.doClick();
    }
    });
    inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_L,InputEvent.CTRL_DOWN_MASK),"ClickLedger");
    actionMap.put("ClickLedger",new AbstractAction(){
    public void actionPerformed(ActionEvent ev)
    {
    ledgerButton.doClick();
    }
    });



    }
    }
    class FooterPanel extends JPanel
    {
    private JPanel firmDetailsPanel;
    private JPanel logoPanel;
    private JPanel softwareDeveloperDetailsPanel;
    FooterPanel()
    {
    initComponent();
    setAppearence();
    addListener();
    }
    public void initComponent()
    {
    firmDetailsPanel=new JPanel();
    logoPanel=new JPanel();
    softwareDeveloperDetailsPanel=new JPanel();

    // firm Details left components

    // logo panel center components

    //company details panel right East


    }
    public void setAppearence()
    {
    //firm details left code
    try
    {
    LabProfileManager labProfileManager=LabProfileManagerImpl.getLabProfileManager();
    LabProfile labProfile=labProfileManager.getProfile();

    JLabel firmDetailsLabel=new JLabel("Login Firm Details :");
    JLabel firmNameLabel=new JLabel(labProfile.getLabName().toUpperCase());
    firmNameLabel.setFont(new Font("Verdana",Font.BOLD,14));
    firmNameLabel.setForeground(Color.RED);
    JLabel addressLabel=new JLabel(" Address : "+labProfile.getAddress());
    JLabel cityLabel=new JLabel(" City : "+labProfile.getCity());
    String mobile=labProfile.getMobile1();
    if(labProfile.getMobile2()!=null) mobile=mobile+","+labProfile.getMobile2();
    JLabel mobileLabel=new JLabel(" Mobile : "+mobile);
    JPanel firmDeailsPanel=new JPanel();
    firmDetailsPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
    firmDetailsPanel.setLayout(new GridLayout(5,1));
    firmDetailsPanel.add(firmDetailsLabel);
    firmDetailsPanel.add(firmNameLabel);
    firmDetailsPanel.add(addressLabel);
    firmDetailsPanel.add(cityLabel);
    firmDetailsPanel.add(mobileLabel);
    //firmDetailsPanel.setBackground(new Color(230,240,250));
    //setForeground(new Color(230,240,250));
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(MainFrame.this,blException.getMessage());
    }


    //image icon  center code 
    ImageIcon logoIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/PATHOSYNC.png")).getImage().getScaledInstance(120,120,Image.SCALE_SMOOTH));
    JLabel labelIcon=new JLabel(logoIcon);
    logoPanel.add(labelIcon);
    logoPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

    //company details
    JLabel softwareDevelopByHeadingLabel=new JLabel("Software Developed By:  ");
    JLabel companyNameLabel=new JLabel("Sufiyan Nagori ");
    JLabel supportNOLabel=new JLabel("Support No : +91-9425418078  ");
    JLabel emailLabel=new JLabel("Email : sufiyann904@gmail.com  ");
    JLabel websiteNameLabel=new JLabel("Website : www.XYZ.com   ");

    softwareDevelopByHeadingLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    companyNameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    supportNOLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    emailLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    websiteNameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    companyNameLabel.setForeground(Color.RED);
    companyNameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    companyNameLabel.setFont(new Font("Verdana",Font.BOLD,14));
    softwareDeveloperDetailsPanel.setLayout(new GridLayout(5,1));
    softwareDeveloperDetailsPanel.add(softwareDevelopByHeadingLabel);
    softwareDeveloperDetailsPanel.add(companyNameLabel);
    softwareDeveloperDetailsPanel.add(supportNOLabel);
    softwareDeveloperDetailsPanel.add(emailLabel);
    softwareDeveloperDetailsPanel.add(websiteNameLabel);
    softwareDeveloperDetailsPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
    //--------------------------------------------------------
    setBorder(BorderFactory.createLineBorder(Color.GRAY));
    setLayout(new GridLayout(1,3));
    add(firmDetailsPanel);
    add(logoPanel);
    add(softwareDeveloperDetailsPanel,BorderLayout.EAST);
    //footerPanel.setBounds(lm+0,tm+(d.height-225),d.width-200,225);
    Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
    setLocation(0,d.height-270);
    }
    public void addListener()
    {
    }
    }
    } 