package com.thinking.machines.hr.pl.model;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import javax.swing.table.*;
import javax.swing.*;
import java.io.*;
import java.util.*;
public class TestGroupModel extends AbstractTableModel
 {
    private java.util.List<TestGroup> testGroupList=null;
    private TestGroupManager testGroupManager=null;
    private String[] columnNames;
    public TestGroupModel() throws BLException
    {
    columnNames=new String[3];
    columnNames[0]="S.No";
    columnNames[1]="Group Name";
    columnNames[2]="Category";
 fetchData();
}
public java.util.List<TestGroup> getTestGroupList()
 {
    return this.testGroupList;
 }
public void fetchData() throws BLException
{
    testGroupManager=TestGroupManagerImpl.getTestGroupManager();
    testGroupList=testGroupManager.DSGetAll();

    Collections.sort(this.testGroupList,new Comparator<TestGroup>(){
public int compare(TestGroup left, TestGroup right)
{
    return left.getGroupName().toUpperCase().compareTo(right.getGroupName().toUpperCase());
}
});

}
public int getRowCount()
{
 return  this.testGroupList.size();
}
public int getColumnCount()
{
    return this.columnNames.length;
}
public String getColumnName(int columnIndex)
{
    return this.columnNames[columnIndex];
}
public Object getValueAt(int rowIndex,int columnIndex)
{
    if(columnIndex==0) return rowIndex+1;
    if(columnIndex==1) return this.testGroupList.get(rowIndex).getGroupName();
    if(columnIndex==2) return this.testGroupList.get(rowIndex).getCategory();
    return null;
}
public Class getColumnClass(int columnIndex)
 {
    if(columnIndex==0) return Integer.class;
    return String.class;
 }
 public boolean isCellEditable(int rowIndex,int columnIndex)
 {
    return false;
 }

 //application specific methods
 public void add(TestGroup testGroup) throws BLException
 {
    testGroupManager.addTestGroup(testGroup);
  this.testGroupList.add(testGroup);
    Collections.sort(this.testGroupList,new Comparator<TestGroup>()
    {
public int compare(TestGroup left,TestGroup right)
{
    return left.getGroupName().toUpperCase().compareTo(right.getGroupName().toUpperCase());
}   
});
fireTableDataChanged();
 }
 public int indexOfTestGroup(TestGroup testGroup) throws BLException
 {
    Iterator<TestGroup> iterator=testGroupList.iterator();
    TestGroup t;
    int index=0;
    while(iterator.hasNext())
    { 
        t=iterator.next();
        if(t.equals(testGroup)) return index;
        index++;
    }
  BLException blException=new BLException();
  blException.setGenericException("Invalid TestGroup :"+testGroup.getGroupName());
  throw blException;
 }
 public int indexOfGroupName(String groupName,boolean partialLeftSearch) throws BLException
 {
    Iterator<TestGroup> iterator=testGroupList.iterator();
    int index=0;
    TestGroup t;
    while(iterator.hasNext())
    {
        t=iterator.next();
        if(t.getGroupName().toUpperCase().startsWith(groupName.toUpperCase())) return index;
        index++;
    }

  BLException blException=new BLException();
  blException.setGenericException("Invalid group Name "+groupName);
  throw blException;
 }
 public void update(TestGroup testGroup) throws BLException
 {}
 public void delete(int index) throws BLException
 {
if(index<0 || index>=this.testGroupList.size())
{
    BLException blException=new BLException();
    blException.setGenericException("Invalid index "+index);
    throw blException;
}
TestGroup testGroup=getTestGroupAt(index);
 this.testGroupManager.deleteTestGroup(testGroup.getGroupId());
 this.testGroupList.remove(index);
 fireTableDataChanged();
 }
 public TestGroup getTestGroupAt(int index) throws BLException
 {
if(index<0 || index>=this.testGroupList.size())
{
    BLException blException=new BLException();
    blException.setGenericException("Invalid index "+index);
    throw blException;
}
return this.testGroupList.get(index);
}

}