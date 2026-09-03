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
public class TestReportTestMasterModel extends AbstractTableModel 
{
    private TestMasterManager testMasterManager;
    private String[] columnNames;
    private TestMasterListModel testMasterListModel;
    private ImageIcon deleteIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));
    private java.util.List<PrintTestName> selectedTestMasterList=new ArrayList<>();
    private TestPackageDetailsManager testPackageDetailsManager;
    private TestParametersManager testParametersManager;
    private PatientTestDetailsManager patientTestDetailsManager;

    private TestReportEntryModel testReportEntryModel;
    private java.util.List<PatientTestResults> patientTestResultsList=new ArrayList<>();
    private java.util.List<TestMaster> testMasterListToDelete=new ArrayList<>();
    private PatientTestResultsManager patientTestResultsManager;
    private java.util.List<PatientTestDetails> patientTestDetailsList; 
    public TestReportTestMasterModel(int labNo,TestReportEntryModel testReportEntryModel) throws BLException
    {
        this.testReportEntryModel=testReportEntryModel;
        patientTestDetailsManager=PatientTestDetailsManagerImpl.getPatientTestDetailsManager();
        testMasterManager=TestMasterManagerImpl.getTestMasterManager();
        patientTestResultsManager=PatientTestResultsManagerImpl.getPatientTestResultsManager();
     patientTestDetailsList=patientTestDetailsManager.DSGetByLabNo(labNo);



        testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
populateData();
 columnNames=new String[4];
 columnNames[0]="";
 columnNames[1]="Test Name";
 columnNames[2]="Cost (₹)";
 columnNames[3]="Delete";
 }
 private void populateData() throws BLException
 {
    TestMaster tm=null;
    java.util.List<TestPackageDetails> testPackageDetailsList=null;
    for(PatientTestDetails patientTestDetails:patientTestDetailsList)
    {
        if(patientTestDetails.getTestType().getDbValue().equalsIgnoreCase("Package")) 
        {
testPackageDetailsList=testPackageDetailsManager.DSGetByPackageCode(patientTestDetails.getTestId());
for(TestPackageDetails testPackageDetails: testPackageDetailsList){
                tm=testMasterManager.DSGetByTestId(testPackageDetails.getTestMasterId());
     selectedTestMasterList.add(new PrintTestName(true,tm,true));
}
          }
            else 
           {
                 tm=testMasterManager.DSGetByTestId(patientTestDetails.getTestId());
           selectedTestMasterList.add(new PrintTestName(true,tm,false));
           }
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
        if(columnIndex==1) return selectedTestMasterList.get(rowIndex).toString();
        if(columnIndex==2) return selectedTestMasterList.get(rowIndex).getTestMaster().getCost();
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
    //Application specific methods


    public TestMaster getTestMasterAt(int rowIndex) throws BLException
{
    Iterator<PrintTestName> iterator=selectedTestMasterList.iterator();
    TestMaster tm=null;
    int index=0;
    while(iterator.hasNext())
    {
        tm=iterator.next().getTestMaster();
        if(index==rowIndex) return tm;
        index++;
    }
    BLException blException=new BLException();
    blException.setGenericException("Invalid row Index "+rowIndex);
    throw blException;
}


public int getIndexOf(PrintTestName printTestName) throws BLException
{
    Iterator<PrintTestName> iterator=selectedTestMasterList.iterator();
    TestMaster tm=null;
    int index=0;
    while(iterator.hasNext())
    {
        tm=iterator.next().getTestMaster();
        if(tm.getTestId()==printTestName.getTestMaster().getTestId()) return index;
        index++;
    }
    BLException blException=new BLException();
    blException.setGenericException("Invalid row test name"+printTestName.getTestMaster().getTestName());
    throw blException;
}

public boolean checkIsPackage(TestMaster testMaster)
{
Iterator<PrintTestName> iterator=selectedTestMasterList.iterator();
    TestMaster tm=null;
    int index=0;

    while(iterator.hasNext())
    {
      if(   iterator.next().getIsPackagePart()) return true;
    }
    return false;
}
    public void  deleteRow(int rowIndex) throws BLException
    {
  TestMaster testMaster=getTestMasterAt(rowIndex);
  if(checkIsPackage(testMaster))
  {
    BLException blException=new BLException();
    blException.setGenericException("You cannot delete this test, because it is a part of package");
    throw blException;
  }
testMasterListToDelete.add(testMaster);
selectedTestMasterList.remove(rowIndex);
testReportEntryModel.deleteTestMaster(testMaster);
fireTableDataChanged();
    }
    }