package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
public class TestMasterListModel extends AbstractTableModel
{
    private java.util.List<TestMaster> testMasterList;
    private TestMasterManager testMasterManager;
    private String columnNames[];
    private ImageIcon showIcon=new ImageIcon(this.getClass().getResource("/icons/view.png"));
    private ImageIcon deleteIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(25,25,Image.SCALE_SMOOTH));
    private TestGroupManager testGroupManager;
public TestMasterListModel() throws BLException
{
columnNames=new String[8];
columnNames[0]="S.No";
columnNames[1]="Test Group";
columnNames[2]="Test Name";
columnNames[3]="Heading Name";
columnNames[4]="Cost";
columnNames[5]="MRP";
columnNames[6]="Show";
columnNames[7]="Delete";

testMasterManager=TestMasterManagerImpl.getTestMasterManager();

testMasterList=testMasterManager.DSGetAll();


testGroupManager=TestGroupManagerImpl.getTestGroupManager();
}
public java.util.List<TestMaster> getTestMasterList()
{
    return this.testMasterList;
}
public int getRowCount()
{
    return testMasterList.size();
}
public int getColumnCount()
{
    return columnNames.length;
}
public String getColumnName(int columnIndex)
{
    return columnNames[columnIndex];
}
public Class getColumnClass(int columnIndex)
{
    if(columnIndex==0) return Integer.class;
    if(columnIndex==1 || columnIndex==2 || columnIndex==3) return String.class;
    if(columnIndex==4 || columnIndex==5) return java.math.BigDecimal.class;
    return Icon.class;
}
public Object getValueAt(int rowIndex,int columnIndex) 
{
    if(columnIndex==0) return rowIndex+1;
    try
    {
    if(columnIndex==1) return testGroupManager.getByGroupId(this.testMasterList.get(rowIndex).getGroupId()).getGroupName();
    }catch(BLException blException)
    {
      //do nothing
    }
    if(columnIndex==2) return this.testMasterList.get(rowIndex).getTestName();
    if(columnIndex==3) return this.testMasterList.get(rowIndex).getPrintHeadingName();
    if(columnIndex==4) return this.testMasterList.get(rowIndex).getCost();
    if(columnIndex==5) return this.testMasterList.get(rowIndex).getMRP();
    if(columnIndex==6) return showIcon;
    if(columnIndex==7) return deleteIcon;
    return null;
}
public void setFireTableRowsDeleted(int row1,int row2)
{
    fireTableRowsDeleted(row1,row2);
}
public int getIndexOfTestName(String testName) throws BLException
{
    Iterator<TestMaster> iterator=testMasterList.iterator();
   int  index=0;
    while(iterator.hasNext())
    {
        if(iterator.next().getTestName().toUpperCase().startsWith(testName.toUpperCase())) return index; 
        index++;
    }
    BLException blException=new BLException();
    blException.setGenericException("Invalid test Name :"+testName);
    throw blException;
}
public int getTestIdOf(int row) throws BLException
{
    Iterator<TestMaster> iterator=testMasterList.iterator();
    int testId=0;
    int index=0;
    TestMaster t=null;
    while(iterator.hasNext())
    {
        testId=iterator.next().getTestId();
        if(row==index) return testId;
        index++;   
    }
    BLException blException = new BLException();
    blException.setGenericException("Invalid Index "+row);
    throw blException;
}
public TestMaster getTestMasterAt(int row) throws BLException
{
    Iterator<TestMaster> iterator=this.testMasterList.iterator();
    TestMaster t=null;
    int index=0;
    while(iterator.hasNext())
    {
        t=iterator.next();
        if(row==index) return t;
        index++;
    }
    BLException blException=new BLException();
    blException.setGenericException("Invalid index "+row);
    throw blException;
}
public void delete(int row) throws BLException
{
int testId=getTestIdOf(row);
testMasterManager.deleteTestMaster(testId);
this.testMasterList.remove(row);
}
}