package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;
import com.thinking.machines.hr.pl.helper.*;
import com.thinking.machines.hr.bl.interfaces.notifications.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
import java.awt.*;
import java.math.*;
public class PrintOptionsModel extends AbstractTableModel
{
    private String columnNames[]=new String[2];
    private java.util.List<PrintTestName> printTestNameList=new ArrayList<>();
    private java.util.List<TestMaster> testMasterList=new ArrayList<>();
    private java.util.List<PatientTestDetails> patientTestDetailsList=new ArrayList<>();
    private PatientTestDetailsManager patientTestDetailsManager;
    private TestMasterManager testMasterManager;
    private int labNo;
public PrintOptionsModel(int labNo)throws BLException
{
    this.labNo=labNo;
    columnNames[0]="Print";
    columnNames[1]="Test Names";
}
public java.util.List<PatientTestDetails> getPatientTestDetailsList()
{
    return this.patientTestDetailsList;
}
public void fetchData() throws BLException
{
patientTestDetailsManager=PatientTestDetailsManagerImpl.getPatientTestDetailsManager();
TestPackageDetailsManager testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
    testMasterManager=TestMasterManagerImpl.getTestMasterManager();
    patientTestDetailsList.clear();
    java.util.List<TestPackageDetails> testPackageDetailsList=null;
    patientTestDetailsList=patientTestDetailsManager.DSGetByLabNo(labNo);
    TestMaster testMaster=null;
    printTestNameList.clear();
    java.util.List<PatientTestResults> patientTestResultsList=null;
    for(PatientTestDetails patientTestDetails : patientTestDetailsList)
    {
        if(patientTestDetails.getTestType().getDbValue().equalsIgnoreCase("Package"))
        {
         testPackageDetailsList=testPackageDetailsManager.DSGetByPackageCode(patientTestDetails.getTestId());
         for(TestPackageDetails testPackageDetails:testPackageDetailsList){

            // patientTestResultsList=PatientTestResultsList.
            testMaster=testMasterManager.DSGetByTestId(testPackageDetails.getTestMasterId()); 
        printTestNameList.add(new PrintTestName(true,testMaster,true));   
         }
        }
         else 
        {
             testMaster=testMasterManager.DSGetByTestId(patientTestDetails.getTestId());
         printTestNameList.add(new PrintTestName(true,testMaster,false));

         }
        }
    
}
public int getRowCount()
{
return this.printTestNameList.size();
}

public int getColumnCount()
{
    return columnNames.length;
}
public String getColumnName(int columnIndex){
    return this.columnNames[columnIndex];
}
public Class getColumnClass(int columnIndex)
{
if(columnIndex==0) return Boolean.class;
 return String.class;
}
public Object getValueAt(int rowIndex,int columnIndex)
{
    if(columnIndex==0) return printTestNameList.get(rowIndex).getIsPrint();
     return printTestNameList.get(rowIndex).toString();
 }
 public void setValueAt(Object value,int rowIndex,int columnIndex)
 {
    if(columnIndex==0)
    {
        boolean isPrint=(boolean)value;
        printTestNameList.get(rowIndex).setIsPrint(isPrint);
        // fireTableDataChanged();
    }
 }
 public java.util.List<PrintTestName> getTestNameList()
 {
    return this.printTestNameList;
 }
// public void setValueAt(int rowIndex,int columnIndex)
// {
// }
public boolean isCellEditable(int rowIndex,int columnIndex)
{
    return columnIndex==0;
}
}