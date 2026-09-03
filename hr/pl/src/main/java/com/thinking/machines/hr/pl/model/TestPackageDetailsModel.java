package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;

public class TestPackageDetailsModel extends AbstractTableModel
{
    private java.util.List<TestPackageDetails> testPackageDetailsList;
    private TestPackageDetailsManager testPackageDetailsManager;
    private TestMasterManager testMasterManager;
    private TestPackageManager testPackageManager;
    private TestPackageListModel testPackageListModel;
    private String[] columnNames;
    private ImageIcon deleteIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));
    private java.util.List<TestPackageDetails> testPackageDetailsListToAdd;
    private java.util.List<TestPackageDetails> testPackageDetailsListToDelete;
public TestPackageDetailsModel() throws BLException
{
    columnNames=new String[3];
    columnNames[0]="";
    columnNames[1]="Test Name";
    columnNames[2]="Delete";
    testMasterManager=TestMasterManagerImpl.getTestMasterManager();
    testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
    
    // testPackageDetailsList=testPackageDetailsManager.DSGetAll();
    
    testPackageDetailsList=new ArrayList<>();
    testMasterManager=TestMasterManagerImpl.getTestMasterManager();
    testPackageManager=TestPackageManagerImpl.getTestPackageManager();
    testPackageDetailsListToDelete=new ArrayList<>();
    testPackageDetailsListToAdd=new ArrayList<>();
    
    testPackageListModel=new TestPackageListModel();
}
public int getRowCount()
{
return testPackageDetailsList.size();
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
    if(columnIndex==0 || columnIndex==1) return String.class;
    return Icon.class;
 }
 public Object getValueAt(int rowIndex,int columnIndex)
 {
    if(columnIndex==0) return "";
    try
    {
     if(columnIndex==1) return testMasterManager.DSGetByTestId(testPackageDetailsList.get(rowIndex).getTestMasterId()).getTestName();
    }catch(BLException blException)
    {
        //kuch krna he
    }
    return deleteIcon;    
 }
public void  fetchTestPackageDetailsListByTestPackage(int packageCode) throws BLException
{
    this.testPackageDetailsList.clear();
    this.testPackageDetailsList=testPackageDetailsManager.DSGetByPackageCode(packageCode);
}
public void removeTestName(int testMasterId,int rowIndex) throws BLException
{
    TestPackageDetails  testPackageDetails=getTestPackageDetailsAt(rowIndex);    

if(this.testPackageDetailsList.contains(testPackageDetails))
{
 
     this.testPackageDetailsListToDelete.add(testPackageDetails);
     testPackageDetailsList.remove(testPackageDetails);
     fireTableDataChanged();
}else 
{
int index=getIndexOfTestPackageDetailsToAddByTestMasterId(testMasterId);
testPackageDetails=testPackageDetailsListToAdd.get(index);
testPackageDetailsListToAdd.remove(index);
index=getIndexOfTestPackageDetailsListByTestMasterId(testMasterId);
testPackageDetailsList.remove(index);
fireTableDataChanged();
}
}
public void moveUp(int rowIndex)
{
// if(rowIndex>0)
// {
//     Collections.swap(testPackageDetailsList,rowIndex,rowIndex-1);
//     testPackageDetailsListToUpdate
//     fireTableDataChanged();
// }
}
public void moveDown(int rowIndex) 
{
    if(rowIndex>=0 && rowIndex<testPackageDetailsList.size()-1)
    {
Collections.swap(testPackageDetailsList,rowIndex,rowIndex+1);
fireTableDataChanged();
    }
}
public int getIndexOfTestPackageDetailsListByTestMasterId(int testMasterId) throws BLException
{
    Iterator<TestPackageDetails> iterator=testPackageDetailsList.iterator();
    int index=0;
    while(iterator.hasNext())
    {
        if(iterator.next().getTestMasterId()==testMasterId) return index;
        index++;
    }
    BLException blException=new BLException();
    blException.setGenericException("Invalid testMaster Id "+testMasterId);
    throw blException;
}
public int getIndexOfTestPackageDetailsListToAddByTestPackage(TestPackageDetails testPackageDetails) 
{
    Iterator<TestPackageDetails> iterator=this.testPackageDetailsListToAdd.iterator();
    int index=0;
    while(iterator.hasNext())
    {
        if(iterator.next()==testPackageDetails) return index;
        index++;
    }
    return -1;
}
 public void  clearTestPackageDetailsList()
 {
  testPackageDetailsList.clear();
  testPackageDetailsListToAdd.clear();
  fireTableDataChanged();
 }
 public void updateTestPackage(TestPackage testPackage) throws BLException
 {
  testPackageManager.updatePackage(testPackage,testPackageDetailsListToAdd,testPackageDetailsListToDelete);
  
  testPackageDetailsListToAdd.clear();
  testPackageDetailsListToDelete.clear();
 }
 public TestPackageDetails getTestPackageDetailsAt(int rowIndex) throws BLException
 {
    Iterator<TestPackageDetails> iterator=this.testPackageDetailsList.iterator();
    int index=0;
    TestPackageDetails t;
    while(iterator.hasNext())
    {
        t=iterator.next();
        if(index==rowIndex) return t;
        index++;
    }
    BLException blException = new BLException();
    blException.setGenericException("Invalid Index :"+rowIndex);
    throw blException;
 }
 public int getIndexOfTestPackageDetailsToAddByTestMasterId(int testMasterId) throws BLException
 {
Iterator<TestPackageDetails> iterator=testPackageDetailsListToAdd.iterator();
int index=0;
TestPackageDetails t;
while(iterator.hasNext())
{
    t=iterator.next();
    if(t.getTestMasterId()==testMasterId)return  index;
    index++;
}
BLException blException =new BLException();
blException.setGenericException("Invalid  Row");
throw blException;
 }
 public void addTestPackage(TestPackage testPackage) throws BLException
 {
  testPackageManager.addPackage(testPackage,testPackageDetailsListToAdd);

  }
 public void addTestName(String testName) throws BLException
 {
 TestMaster testMaster=testMasterManager.DSGetByTestName(testName);   
 int testId=testMaster.getTestId();
 boolean testNameExists=testPackageDetailsList.stream().anyMatch(details->details.getTestMasterId()==testId);
if(testNameExists) 
{
    BLException blException=new BLException();
    blException.setGenericException("Test Name "+testName+" already exists");
    throw blException;
}
 TestPackageDetails testPackageDetails=new TestPackageDetailsImpl();
testPackageDetails.setTestMasterId(testId);
testPackageDetailsList.add(testPackageDetails);
testPackageDetailsListToAdd.add(testPackageDetails);
fireTableDataChanged();
 }
}