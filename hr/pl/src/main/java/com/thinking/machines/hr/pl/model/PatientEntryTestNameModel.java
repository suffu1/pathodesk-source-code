package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

import com.thinking.machines.hr.bl.interfaces.notifications.*;
import com.thinking.machines.hr.pl.helper.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
import java.awt.*;
import java.math.*;
public class PatientEntryTestNameModel extends AbstractTableModel implements TestMasterAddListener
{
    private java.util.List<TestMaster> testMasterList=new ArrayList<>();
    private TestMasterManager testMasterManager;
    private String[] columnNames;
    private TestMasterListModel testMasterListModel;
    private ImageIcon deleteIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));
    private java.util.List<TestNameItem> selectedTestMasterList=new ArrayList<>();
    private java.util.List<TestNameItem> selectedTestMasterListToAdd=new ArrayList<>();
    private java.util.List<TestNameItem> selectedTestMasterListToDelete=new ArrayList<>();

    private TestPackageDetailsManager testPackageDetailsManager;
    private TestParametersManager testParametersManager;
    private PatientEntryTestToPerformModel patientEntryTestToPerformModel;
    public PatientEntryTestNameModel(PatientEntryTestToPerformModel patientEntryTestToPerformModel) throws BLException
    {
        this.patientEntryTestToPerformModel=patientEntryTestToPerformModel;
        testParametersManager=TestParametersManagerImpl.getTestParametersManager();
        testMasterManager=TestMasterManagerImpl.getTestMasterManager();
               testMasterList=testMasterManager.DSGetAll();
               testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
 
 columnNames=new String[4];
 columnNames[0]="";
 columnNames[1]="Test Name";
 columnNames[2]="Cost (₹)";
 columnNames[3]="Delete";
 testMasterManager.setTestMasterAddListener(this);
    }
    public void populateSelectedTestMasterList(int labNo) throws BLException
    {
           TestNameItem testNameItem=null;
         TestMaster tm=null;
        
         PatientTestDetailsManager patientTestDetailsManager=PatientTestDetailsManagerImpl.getPatientTestDetailsManager();
         TestPackageManager testPackageManager=TestPackageManagerImpl.getTestPackageManager();
         java.util.List<PatientTestDetails> patientTestDetailsList=patientTestDetailsManager.DSGetByLabNo(labNo);
         selectedTestMasterList.clear();
         for(PatientTestDetails patientTestDetails: patientTestDetailsList)
         {
         int testId=patientTestDetails.getTestId();
         if(patientTestDetails.getTestType().getDbValue().equalsIgnoreCase("Package"))
         {
            TestPackage testPackage= testPackageManager.DSGetByCode(testId);
               testNameItem=new TestNameItem(testId,testPackage.getTitle(),testPackage.getPackageRate(),true);
               selectedTestMasterList.add(testNameItem);
        }
         else
         {
            tm=testMasterManager.DSGetByTestId(testId);
         selectedTestMasterList.add(new TestNameItem(testId,tm.getTestName(),tm.getCost(),false));
         }
         }
         fireTableDataChanged();
         }
         public void clearAllList()
{
 selectedTestMasterList.clear();
selectedTestMasterListToAdd.clear();
 selectedTestMasterListToDelete.clear();
}
       public void onTestMasterAdded()
    {
        try
        {
       testMasterList=testMasterManager.DSGetAll();
        }catch(BLException blException){
        }

    } 
    public int getRowCount()
    {
        return selectedTestMasterList.size();
    }
    public int getColumnCount()
    {
        return columnNames.length;
    }
    public String getColumnName(int columnIndex)
    {
        return columnNames[columnIndex];
    }
    public Object getValueAt(int rowIndex,int columnIndex)
    {
        if(columnIndex==0) return "";
        if(columnIndex==1) return selectedTestMasterList.get(rowIndex).getName();
        if(columnIndex==2) return selectedTestMasterList.get(rowIndex).getRate();
        return deleteIcon;
    }
    public Class getColumnClass(int columnIndex)
    {
        if(columnIndex==0 || columnIndex==1) return String.class;
        if(columnIndex==2) return BigDecimal.class;
         return Icon.class;
    }
    public boolean isCellEditable()
    {
        return false;
    }
    public void putTestPackageAndTestToPerform(TestNameItem testNameItem) throws BLException
    {
    if(selectedTestMasterList.contains(testNameItem))
    {
        BLException blException=new BLException();
        blException.setGenericException("Test Name Exists, please choose another");
        throw blException;
    }

    selectedTestMasterList.add(testNameItem);
    selectedTestMasterListToAdd.add(testNameItem);
    
       java.util.List<TestPackageDetails> testPackageDetailsList=testPackageDetailsManager.DSGetByPackageCode(testNameItem.getId());
       java.util.List<TestParameters> testParametersList=null;
       for(TestPackageDetails testPackageDetails: testPackageDetailsList){
        
        testParametersList=testParametersManager.DSGetByTestId(testPackageDetails.getTestMasterId());
    testParametersList.sort(Comparator.comparing(s->s.getDisplayOrder()));   
  testParametersList.forEach((testParameters)->{
    patientEntryTestToPerformModel.addTestParameter(testParameters);
  });
}
    fireTableDataChanged();
    }

public java.util.List<TestNameItem> getSelectedTestMasterList()
{
    return this.selectedTestMasterList;
}

    public java.util.List<TestNameItem> getSelectedTestMasterListToAdd()
{
    return this.selectedTestMasterListToAdd;
}
    public java.util.List<TestNameItem> getSelectedTestMasterListToDelete()
{
    return this.selectedTestMasterListToDelete;
}

    public void putTestNameAndParameter(TestNameItem testNameItem) throws BLException
    {
    if(selectedTestMasterList.contains(testNameItem))
    {
        BLException blException=new BLException();
        blException.setGenericException("Test Name Exists, please choose another");
        throw blException;
    }
    selectedTestMasterList.add(testNameItem);
    selectedTestMasterListToAdd.add(testNameItem);
    fireTableDataChanged();
    }
    public void clearSelectedTestName()
    {
        this.selectedTestMasterList.clear();
        fireTableDataChanged();
    }
    public TestNameItem getTestNameItemAt(int rowIndex) throws BLException
    {
        Iterator<TestNameItem> iterator=selectedTestMasterList.iterator();
        TestNameItem t;
        int index=0;
        while(iterator.hasNext())
        {
            t=iterator.next();
            if(index==rowIndex)return t;
            index++;
        }
        BLException blException=new BLException();
        blException.setGenericException("Invalid Index "+rowIndex);
        throw blException;
    }
public void deleteSelectedTestMaster(TestNameItem testNameItem)
{
selectedTestMasterList.remove(testNameItem);
if(selectedTestMasterListToAdd.contains(testNameItem)) selectedTestMasterListToAdd.remove(testNameItem);
else selectedTestMasterListToDelete.add(testNameItem);
java.util.List<TestParameters> testToPerformListToDelete=patientEntryTestToPerformModel.getTestToPerformListToDelete();

fireTableDataChanged();
}
public java.util.List<TestMaster> getTestNameBySearchName(String testName) throws BLException
    {
        java.util.List<TestMaster> searchTestNameList=new ArrayList<>();
        
        testMasterList.forEach((testMaster)->{    
        
            if(testMaster.getTestName().toUpperCase().startsWith(testName.toUpperCase()))
            {
            searchTestNameList.add(testMaster);
            }
        });

            return searchTestNameList;
}
}