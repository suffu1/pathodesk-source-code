package com.thinking.machines.hr.pl.ui; 
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.pl.model.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.toedter.calendar.*;
import java.awt.*;
import java.text.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
class TestGroupUI extends JDialog
{
private HeaderPanel headerPanel;
private CenterPanel centerPanel;
private Container container;
private TestGroupModel testGroupModel;

TestGroupUI(Frame parentFrame)
{
super(parentFrame,"Test Group",true);
initComponent();
setAppearence();
addListeners();
setInitialMode();
}
public void initComponent() 
{
    try
    {
testGroupModel=new TestGroupModel();
centerPanel=new CenterPanel();
container=getContentPane();
headerPanel=new HeaderPanel();
    }catch(BLException blException)
    {
        JOptionPane.showMessageDialog(TestGroupUI.this,blException.getMessage());
    }
    }    public void setInitialMode()
    {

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
{

}
class HeaderPanel extends JPanel
{
private JLabel testGroupLabel;
HeaderPanel()
{
setBackground(new Color(30,30,70));
setLayout(null);
testGroupLabel=new JLabel("TEST GROUP");
testGroupLabel.setForeground(Color.WHITE);
testGroupLabel.setFont(new Font("Verdana",Font.BOLD,20));
testGroupLabel.setBounds(15,10+4,200,20);
add(testGroupLabel);
}
}
class CenterPanel extends JPanel
{
private JLabel testGroupLabel,snoLabel;
private JButton saveButton;
private JTextField testGroupTextField,snoTextField;
private JTable testGroupTable;
private JScrollPane scrollPane;

private JLabel categoryLabel;
private JTextField categoryTextField;
private JButton deleteButton;
CenterPanel()
{
setBorder(BorderFactory.createLineBorder(Color.BLACK));
initComponent();
setAppearence();
addListeners();
setInitialMode();
}
public void setInitialMode()
{
testGroupTextField.setText("");
categoryTextField.setText("");
testGroupTextField.requestFocus();
}
public void initComponent()
{
categoryLabel=new JLabel("Category");
categoryTextField=new JTextField();
deleteButton=new JButton("Delete");
deleteButton.setBackground(Color.RED);
testGroupLabel=new JLabel("Test Group");
snoLabel=new JLabel("S.No");
saveButton=new JButton("Save");
testGroupTextField=new JTextField();
snoTextField=new JTextField();
testGroupTable=new JTable(TestGroupUI.this.testGroupModel);// yaha test group ka data store krne ke liye table object aayega
testGroupTable.getTableHeader().setResizingAllowed(false);
testGroupTable.getTableHeader().setReorderingAllowed(false);
testGroupTable.getTableHeader().setFont(new Font("Verdana",Font.BOLD,15));
testGroupTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
testGroupTable.setFont(new Font("Verdana",Font.PLAIN,14));
testGroupTable.setRowHeight(30);


TableColumnModel columnModel=testGroupTable.getColumnModel();
columnModel.getColumn(0).setPreferredWidth(50);
columnModel.getColumn(0).setMaxWidth(60);
columnModel.getColumn(0).setMinWidth(40);

columnModel.getColumn(1).setPreferredWidth(250);
columnModel.getColumn(1).setMaxWidth(270);
columnModel.getColumn(1).setMinWidth(230);

columnModel.getColumn(2).setPreferredWidth(150);
columnModel.getColumn(2).setMaxWidth(170);
columnModel.getColumn(2).setMinWidth(130);

scrollPane=new JScrollPane(testGroupTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
}
public void setAppearence()
{
setBackground(new Color(230,240,250));
setLayout(null);
testGroupLabel.setBounds(10,20+2,100,20);
testGroupLabel.setFont(new Font("Verdana",Font.PLAIN,12));
testGroupTextField.setBounds(70+10,20+2,200+100+20-10,24);
saveButton.setBounds(10+200+100+80+2,20+2,80,24);
saveButton.setBackground(new Color(30,30,70));
saveButton.setForeground(Color.WHITE);
scrollPane.setBounds(10,50,460,400);
categoryLabel.setBounds(10,460+1,60,20);
categoryLabel.setFont(new Font("Verdana",Font.PLAIN,12));
categoryTextField.setBounds(10+60,460-2,260+20+20+7+4,24);
deleteButton.setBounds(10+100+260+1+10+5+2,460-2,80,24);
deleteButton.setForeground(Color.WHITE);
scrollPane.getViewport().setBackground(new Color(250, 248, 230));
add(testGroupLabel);
add(snoLabel);
add(testGroupTextField);
add(snoTextField);
add(saveButton);
add(scrollPane);
add(categoryLabel);
add(categoryTextField);
add(deleteButton);
}
public boolean deleteTestGroup(int rowIndex)
{
 try
 {
TestGroupUI.this.testGroupModel.delete(rowIndex);
return true;
 }catch(BLException blException)
{
    if(blException.hasGenericException())JOptionPane.showMessageDialog(TestGroupUI.this,blException.getGenericException());
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{JOptionPane.showMessageDialog(TestGroupUI.this,blException.getException(property));});    
    return false;
}
}
public boolean addTestGroup()
{
    try
{
    String groupName=testGroupTextField.getText().trim();
    groupName=StringConverter.toTitleCase(groupName);
    String category=categoryTextField.getText().trim();
    category=StringConverter.toTitleCase(category);
    TestGroup testGroup=new TestGroupImpl();
    testGroup.setGroupName(groupName);
    testGroup.setCategory(category);
    TestGroupUI.this.testGroupModel.add(testGroup);
    return true;
}catch(BLException blException)
{
    if(blException.hasGenericException())JOptionPane.showMessageDialog(TestGroupUI.this,blException.getGenericException());
    java.util.List<String> properties=blException.getExceptions();
    properties.forEach((property)->{JOptionPane.showMessageDialog(TestGroupUI.this,blException.getException(property));});    
return false;
}
}
public void addListeners()
{
    deleteButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent ev)
        {
            int selectedRow=testGroupTable.getSelectedRow();
            if(deleteTestGroup(selectedRow))
            {
                JOptionPane.showMessageDialog(TestGroupUI.this,"Test group is deleted");
            }
            setInitialMode();
        }
    });
saveButton.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
        if(addTestGroup())
        {
            JOptionPane.showMessageDialog(TestGroupUI.this,"Test group is added");

        }
        setInitialMode();

    }
});
}
}
}