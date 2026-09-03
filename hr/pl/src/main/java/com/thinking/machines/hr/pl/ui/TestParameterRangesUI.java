package com.thinking.machines.hr.pl.ui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
// Yeh 3 lines add karni hain
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.pl.model.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;

public class TestParameterRangesUI extends JDialog {

    // --- Left Panel Components (Inputs) ---
    private JComboBox<String> genderComboBox;
    private JTextField minAgeField;
    private JTextField maxAgeField;
    private JComboBox<String> ageTypeComboBox;
    private JTextField normalRangeTextField;
    private JTextField minRangeField;
    private JTextField maxRangeField;
    private JButton addToListButton;
    private JButton clearFieldsButton;
    
    // --- Model aur Table ---
    private TestParameterRangesModel testParameterRangesModel =TestParameterRangesModel.getTestParameterRangesModel();
    private JTable rangesTable;
    private JButton removeSelectedButton;
    private JButton closeAndSaveButton;
    private TestMasterModel testMasterModel;
    public TestParameterRangesUI(JFrame parentFrame, String parameterName,TestMasterModel testMasterModel) {
        super(parentFrame, "Manage Ranges - " + parameterName, true); // Modal Dialog
        this.testMasterModel=testMasterModel;
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setBackground(new Color(230, 240, 250));
        setSize(1200, 500);
        setLocationRelativeTo(parentFrame);
        setLayout(new BorderLayout(10, 10)); // Gap between panels

        initComponents();
        addListeners();
        resetFieldsToDefault();
    }

    private void initComponents() {
        // --- 1. Left Panel (Input Form) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridBagLayout());
        leftPanel.setBorder(BorderFactory.createCompoundBorder(
                new TitledBorder("Add Specific Range"),
                new EmptyBorder(10, 10, 10, 10)));
        leftPanel.setPreferredSize(new Dimension(300, 0)); // Fixed width for form
        leftPanel.setBackground(new Color(230, 240, 250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5); // Spacing
        gbc.anchor = GridBagConstraints.WEST;

        // Gender
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        leftPanel.add(new JLabel("Gender:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 1;
        genderComboBox = new JComboBox<>(new String[]{"All", "Male", "Female", "Child"});
        leftPanel.add(genderComboBox, gbc);

        // Min Age & Max Age
        gbc.gridx = 0; gbc.gridy = 1;
        leftPanel.add(new JLabel("Age Limit:"), gbc);
        
        JPanel agePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        agePanel.setBackground(new Color(230, 240, 250));
        minAgeField = new JTextField(5);
        maxAgeField = new JTextField(5);
        agePanel.add(minAgeField);
        agePanel.add(new JLabel(" to "));
        agePanel.add(maxAgeField);
        
        gbc.gridx = 1; gbc.gridy = 1;
        leftPanel.add(agePanel, gbc);

        // Age Type
        gbc.gridx = 0; gbc.gridy = 2;
        leftPanel.add(new JLabel("Age Type:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        ageTypeComboBox = new JComboBox<>(new String[]{"Years", "Months", "Days"});
        leftPanel.add(ageTypeComboBox, gbc);

        // Normal Range Text
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        leftPanel.add(new JLabel("Normal Range Text:"), gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        normalRangeTextField = new JTextField();
        leftPanel.add(normalRangeTextField, gbc);

        // Min Range & Max Range (Numerical)
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        leftPanel.add(new JLabel("Min Value:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 5;
        minRangeField = new JTextField(8);
        leftPanel.add(minRangeField, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        leftPanel.add(new JLabel("Max Value:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 6;
        maxRangeField = new JTextField(8);
        leftPanel.add(maxRangeField, gbc);

        // Buttons Panel (Add / Clear)
        JPanel formButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        formButtonPanel.setBackground(new Color(230, 240, 250));
        clearFieldsButton = new JButton("Clear");
        clearFieldsButton.setForeground(Color.WHITE);
        clearFieldsButton.setBackground(Color.GRAY);
        addToListButton = new JButton("Add To List ->");
        addToListButton.setForeground(Color.WHITE);
        addToListButton.setBackground(new Color(22, 163, 74));
        
        formButtonPanel.add(clearFieldsButton);
        formButtonPanel.add(addToListButton);
        
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5); 
        leftPanel.add(formButtonPanel, gbc);


        // --- 2. Right Panel (Table / Verification Zone) ---
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
                new TitledBorder("Current Ranges List"),
                new EmptyBorder(10, 10, 10, 10)));
        rightPanel.setBackground(new Color(230, 240, 250));

        // Table Setup using your Custom Model
        rangesTable = new JTable(testParameterRangesModel);
        rangesTable.setRowHeight(40);
        rangesTable.setFont(new Font("Sans-serif", Font.PLAIN, 20));

        JTableHeader tableHeader = rangesTable.getTableHeader();
        tableHeader.setFont(new Font("Sans-serif", Font.BOLD, 16));
        tableHeader.setResizingAllowed(false);
        tableHeader.setReorderingAllowed(false);
        
        // Center alignment
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for(int i = 0; i < rangesTable.getColumnCount(); i++) {
            rangesTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(rangesTable);
        scrollPane.getViewport().setBackground(new Color(250, 248, 230));
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        // Table Buttons (Remove selected)
        JPanel tableButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tableButtonPanel.setBackground(new Color(230, 240, 250));
        removeSelectedButton = new JButton("Remove Selected Row");
        removeSelectedButton.setBackground(Color.RED);
        removeSelectedButton.setForeground(Color.WHITE);
        tableButtonPanel.add(removeSelectedButton);
        rightPanel.add(tableButtonPanel, BorderLayout.SOUTH);

        // --- 3. Bottom Panel (Main Close/Save Button) ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBorder(new EmptyBorder(5, 10, 10, 10));
        bottomPanel.setBackground(new Color(230, 240, 250));
        closeAndSaveButton = new JButton("Close & Save Ranges");
        closeAndSaveButton.setFont(new Font("Arial", Font.BOLD, 12));
        closeAndSaveButton.setBackground(new Color(30, 80, 150));
        closeAndSaveButton.setForeground(Color.WHITE);
        bottomPanel.add(closeAndSaveButton);

        // --- Add everything to Dialog ---
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setupListeners();
    }

public void addListeners()
{

    genderComboBox.addKeyListener(new KeyAdapter(){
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
minAgeField.requestFocus();
}
}
}
});

minAgeField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        maxAgeField.requestFocus();
    }
});
maxAgeField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev){
        ageTypeComboBox.requestFocus();
    }
});

ageTypeComboBox.addKeyListener(new KeyAdapter(){
    public void keyPressed(KeyEvent ev)
    {
        if(ev.getKeyCode()==KeyEvent.VK_ENTER)
        {
            if(ageTypeComboBox.isPopupVisible()) ageTypeComboBox.setPopupVisible(false);
            else normalRangeTextField.requestFocus(); 
        }
    }
});
normalRangeTextField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
{
    minRangeField.requestFocus();
}
});

minRangeField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
{
    maxRangeField.requestFocus();
}
});
maxRangeField.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
{
    addToListButton.doClick();
}
});


}
    private void setupListeners() {
        // 'Add To List' Button Action
        addToListButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String selectedGender = genderComboBox.getSelectedItem().toString();
                String normalText = normalRangeTextField.getText().trim();
                
                // --- POJO BANAO AUR DATA BHARO (Data Binding) ---
                ParameterNormalRanges rangePOJO = new ParameterNormalRangesImpl();
                
                // Gender Mapping
                if (selectedGender.equals("Male")) rangePOJO.setGender('M');
                else if (selectedGender.equals("Female")) rangePOJO.setGender('F');
                else if (selectedGender.equals("Child")) rangePOJO.setGender('C');
                else rangePOJO.setGender('A'); // All

                // Parsing Strings to Integer Safely
                try {
                    rangePOJO.setMinAge(Integer.parseInt(minAgeField.getText().trim()));
                    rangePOJO.setMaxAge(Integer.parseInt(maxAgeField.getText().trim()));
                } catch (NumberFormatException ex) {
                    rangePOJO.setMinAge(0);
                    rangePOJO.setMaxAge(150);
                }
                
                rangePOJO.setAgeType(ageTypeComboBox.getSelectedItem().toString());
                rangePOJO.setNormalRange(normalText);
                
                // Parsing Strings to BigDecimal Safely
                try {
                    rangePOJO.setMinRange(new BigDecimal(minRangeField.getText().trim()));
                    rangePOJO.setMaxRange(new BigDecimal(maxRangeField.getText().trim()));
                } catch (Exception ex) {
                    rangePOJO.setMinRange(new BigDecimal("0.00"));
                    rangePOJO.setMaxRange(new BigDecimal("0.00"));
                }

                // Simple validation
                if(normalText.isEmpty() && rangePOJO.getMinRange().compareTo(BigDecimal.ZERO) == 0 && rangePOJO.getMaxRange().compareTo(BigDecimal.ZERO) == 0){
                    JOptionPane.showMessageDialog(TestParameterRangesUI.this, "Please enter some range values!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // --- BUSINESS LOGIC (Conflict Check using TestParameterRangesModel) ---
                boolean hasAll = false;
                boolean hasSpecific = false;
                int existingRowIndex = -1; 

                for (int i = 0; i < testParameterRangesModel.getRowCount(); i++) {
                    String rowGender = testParameterRangesModel.getValueAt(i, 0).toString();
                    
                    if (rowGender.equals("All")) hasAll = true;
                    if (rowGender.equals("Male") || rowGender.equals("Female") || rowGender.equals("Child")) hasSpecific = true;
                    
                    if (rowGender.equals(selectedGender)) {
                        existingRowIndex = i; 
                    }
                }

                // Conflicts Check
                if (selectedGender.equals("All") && hasSpecific) {
                    JOptionPane.showMessageDialog(TestParameterRangesUI.this, 
                        "You already inserted specific ranges (Male/Female/Child).\nDelete them first to add 'All'.", 
                        "Logical Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!selectedGender.equals("All") && hasAll) {
                    JOptionPane.showMessageDialog(TestParameterRangesUI.this, 
                        "You already inserted the 'All' range.\nDelete it first to add specific ones.", 
                        "Logical Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Update or Add in Custom Model
                if (existingRowIndex != -1) {
                    testParameterRangesModel.updateRange(existingRowIndex, rangePOJO);
                    JOptionPane.showMessageDialog(TestParameterRangesUI.this, selectedGender + " range is updated.", "Updated", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    testParameterRangesModel.addRange(rangePOJO);
                }
                resetFieldsToDefault();
                 
                 genderComboBox.requestFocus();
            }
        });

        // 'Clear' Button Action
        clearFieldsButton.addActionListener(e -> resetFieldsToDefault());

        // 'Remove Selected' Button Action
        removeSelectedButton.addActionListener(e -> {
            int selectedRow = rangesTable.getSelectedRow();
            if (selectedRow != -1) {
                testParameterRangesModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to remove.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // 'Close & Save' Button Action
        closeAndSaveButton.addActionListener(e -> {
          TestParameterRangesUI.this.testParameterRangesModel.addRangeToParameter(TestParameterRangesUI.this.testMasterModel);
            dispose(); 
            });
    }

    private void resetFieldsToDefault() {
        genderComboBox.setSelectedItem("All");
        minAgeField.setText("0");
        maxAgeField.setText("150");
        ageTypeComboBox.setSelectedItem("Years");
        normalRangeTextField.setText("");
        minRangeField.setText("0.00");
        maxRangeField.setText("0.00");
    }

    // For testing the UI standalone
    
}