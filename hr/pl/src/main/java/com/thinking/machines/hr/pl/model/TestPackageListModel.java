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

public class TestPackageListModel extends AbstractTableModel
{
    private java.util.List<TestPackage> testPackageList;
    private TestPackageManager testPackageManager;
    private TestMasterManager testMasterManager;
    private String[] columnNames;
    private ImageIcon activeSymbol=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/greenSymbol.png")).getImage().getScaledInstance(14,14,Image.SCALE_SMOOTH));
    private ImageIcon inActiveSymbol=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/redSymbol.png")).getImage().getScaledInstance(14,14,Image.SCALE_SMOOTH));
public TestPackageListModel() throws BLException
{
    columnNames=new String[3];
    columnNames[0]="S.No";
    columnNames[1]="Package Name";
    columnNames[2]="Status";
    testMasterManager=TestMasterManagerImpl.getTestMasterManager();
    testPackageManager=TestPackageManagerImpl.getTestPackageManager();


testPackageList=new ArrayList<>();  // ye hatana hoga, jb apan niche wala kam kr dengte jb inshallah    
    //important                    important                   important
    testPackageList=testPackageManager.DSGetAll(); 
    


    
    testMasterManager=TestMasterManagerImpl.getTestMasterManager();
}
public int getRowCount()
{
return testPackageList.size();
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
    if(columnIndex==1)return String.class;
    return Icon.class;
 }
 public Object getValueAt(int rowIndex,int columnIndex)
 {
  if(columnIndex==0) return rowIndex+1;
  if(columnIndex==1) return  this.testPackageList.get(rowIndex).getTitle();
  if(columnIndex==2) 
  {
   if(this.testPackageList.get(rowIndex).getIsActive()) return activeSymbol;
   return inActiveSymbol;
  }
  return null;
  }
 public void setFireTableDataChanged() throws BLException
 {
    testPackageList.clear();
 testPackageList=testPackageManager.DSGetAll();   
    fireTableDataChanged();
 }
 
 public void deleteTestPackage(String packageName) throws BLException
 {
TestPackage testPackage=getTestPackageByPackageName(packageName);
testPackageManager.deletePackage(testPackage.getCode());
testPackageList.remove(testPackage);
fireTableDataChanged();
 }
 public void setFireDataTableChanged()
 {
fireTableDataChanged();
 }
 public void updateTestPackageList(TestPackage testPackage)
 {
System.out.println("Not yet implemented");
 }
 public int indexOfPackageName(String packageName) throws BLException
 {
    Iterator<TestPackage> iterator=testPackageList.iterator();
  TestPackage t=null;
  int index=0;
  while(iterator.hasNext())
  {
    t=iterator.next();
    if(t.getTitle().toUpperCase().startsWith(packageName.toUpperCase())) return index;
    index++;
  }
  BLException blException=new BLException();
  blException.setGenericException("Invalid packageName :"+packageName);
  throw blException;
 }
 public TestPackage getTestPackageByPackageName(String packageName) throws BLException
 {
    Iterator<TestPackage> iterator=testPackageList.iterator();
    TestPackage t;
    while(iterator.hasNext())
    {
        t=iterator.next();
        if(t.getTitle().equalsIgnoreCase(packageName)) return t;
    }
    BLException blException=new BLException();
    blException.setGenericException("Invalid package Name "+packageName);
    throw blException;
 }
    public TestPackage getTestPackageAt(int rowIndex) throws BLException
    {
        Iterator<TestPackage> iterator=testPackageList.iterator();
        int index=0;
        TestPackage t;
        while(iterator.hasNext())
        {
            t=iterator.next();
            if(index==rowIndex) return t;
            index++;
        }
        BLException blException=new BLException();
        blException.setGenericException("Invalid Index "+rowIndex);
        throw blException;
    }
}