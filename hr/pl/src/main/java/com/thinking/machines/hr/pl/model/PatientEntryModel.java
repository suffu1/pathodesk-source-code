package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;
import com.thinking.machines.hr.pl.helper.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.enums.*;
import java.io.*;
public class PatientEntryModel //extends AbstractTableModel
{
    private PatientEntryManager patientEntryManager=null;
    private int lastLabNo=0;
    private java.util.List<PatientEntry> patientEntryList;
    private PatientEntryTestToPerformModel patientEntryTestToPerformModel;
    java.util.List<PatientTestDetails> patientTestDetailsList;
    private PatientEntry patientEntry;
    private java.util.List<Object> printReceiptDataList=new ArrayList<>();
  public PatientEntryModel(PatientEntryTestToPerformModel patientEntryTestToPerformModel) throws BLException
  {
    this.patientEntryTestToPerformModel=patientEntryTestToPerformModel;
   this.patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
    this.patientEntryList=patientEntryManager.DSGetAll();
    patientTestDetailsList=new ArrayList<>();
  }
  public PatientEntryModel() throws BLException
  {
   this.patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
    this.patientEntryList=patientEntryManager.DSGetAll();
    patientTestDetailsList=new ArrayList<>();  
  }
  public int getLastLabNo()
  {
    this.lastLabNo=patientEntryManager.getLastLabNo();
    return this.lastLabNo;
  }
  //applications specific methods
  public java.util.List<Object> getPrintReceiptData()
  {
    printReceiptDataList.clear();
    printReceiptDataList.add(patientEntry);
    printReceiptDataList.add(patientTestDetailsList);
    return printReceiptDataList;
  }
  public void add(PatientEntry patientEntry,java.util.List<TestNameItem> testNameItemList,java.util.List<TestParameters> testToPerformList) throws BLException
  {
    BLException blException=new BLException();
    this.patientEntry=patientEntry;
PatientTestDetails patientTestDetails=null;
     patientTestDetailsList=new ArrayList<>();
    boolean parameterFound=false; 
    for(TestNameItem testNameItem:testNameItemList)
    {
      if(testNameItem.getIsPackage()==false)
      {
        parameterFound=testToPerformList.stream().anyMatch(test->test.getTestId()==testNameItem.getId());
      if(parameterFound==false)
      {
        blException.setGenericException("Please choose any test from "+testNameItem.getName());
        throw blException;
      }
      }
      patientTestDetails=new PatientTestDetailsImpl();
      patientTestDetails.setTestId(testNameItem.getId());
      if(testNameItem.getIsPackage())patientTestDetails.setTestType(TEST_TYPE.PACKAGE);
       else patientTestDetails.setTestType(TEST_TYPE.SINGLE_TEST);
       patientTestDetails.setRate(testNameItem.getRate());
       patientTestDetailsList.add(patientTestDetails);
    }


    PatientTestResults patientTestResults=null;
    java.util.List<PatientTestResults> patientTestResultsList=new ArrayList<>();
    for(TestParameters testParameters:testToPerformList)
    {
      patientTestResults=new PatientTestResultsImpl();
      patientTestResults.setParamId(testParameters.getParamId());
      patientTestResults.setTestId(testParameters.getTestId());
      patientTestResultsList.add(patientTestResults);
    }
    
   this.patientEntryManager.addPatientEntry(patientEntry,patientTestDetailsList,patientTestResultsList);
}

    public void update(PatientEntry patientEntry,java.util.List<TestNameItem> testNameItemListToAdd,java.util.List<TestNameItem> testNameItemListToDelete,java.util.List<TestParameters> testToPerformListToAdd,java.util.List<TestParameters> testToPerformListToDelete) throws BLException
  {
    BLException blException=new BLException();
    this.patientEntry=patientEntry;
   PatientTestDetails patientTestDetails=null;
     patientTestDetailsList=new ArrayList<>();
    boolean parameterFound=false;
    for(TestNameItem testNameItem:testNameItemListToAdd)
    {
      if(testNameItem.getIsPackage()==false)
      {
        parameterFound=testToPerformListToAdd.stream().anyMatch(test->test.getTestId()==testNameItem.getId());
      if(parameterFound==false)
      {
        blException.setGenericException("Please choose any test from "+testNameItem.getName());
        throw blException;
      }
      }
      patientTestDetails=new PatientTestDetailsImpl();
      patientTestDetails.setTestId(testNameItem.getId());
      if(testNameItem.getIsPackage())patientTestDetails.setTestType(TEST_TYPE.PACKAGE);
       else patientTestDetails.setTestType(TEST_TYPE.SINGLE_TEST);
       patientTestDetails.setRate(testNameItem.getRate());
       patientTestDetailsList.add(patientTestDetails);
    }


    PatientTestResults patientTestResults=null;
    java.util.List<PatientTestResults> patientTestResultsList=new ArrayList<>();
    for(TestParameters testParameters:testToPerformListToAdd)
    {
      patientTestResults=new PatientTestResultsImpl();
      patientTestResults.setParamId(testParameters.getParamId());
      patientTestResults.setTestId(testParameters.getTestId());
      patientTestResultsList.add(patientTestResults);
    }
    










java.util.Map<Integer,java.util.List<TestParameters>> testParametersMapToDelete=new HashMap<>();
java.util.List<TestParameters> testParametersListToCheck=null;
for(TestParameters testParameters:testToPerformListToDelete)
    {
      if(testParametersMapToDelete.containsKey(testParameters.getTestId()))
      {
        testParametersListToCheck=testParametersMapToDelete.get(testParameters.getTestId());
        testParametersListToCheck.add(testParameters);
      }
      else
      {
        testParametersListToCheck=new ArrayList<>();
        testParametersListToCheck.add(testParameters);
        testParametersMapToDelete.put(testParameters.getTestId(),testParametersListToCheck);
      }
    }



java.util.List<PatientTestDetails> patientTestDetailsListToDelete=new ArrayList<>();
PatientTestDetails patientTestDetailsToDelete=null;

for(TestNameItem testNameItem:testNameItemListToDelete)
    {
      patientTestDetailsToDelete=new PatientTestDetailsImpl();
      patientTestDetailsToDelete.setTestId(testNameItem.getId());
      if(testNameItem.getIsPackage())patientTestDetailsToDelete.setTestType(TEST_TYPE.PACKAGE);
       else
       {
        if(testParametersMapToDelete.containsKey(testNameItem.getId())) testParametersMapToDelete.remove(testNameItem.getId()); 
        patientTestDetailsToDelete.setTestType(TEST_TYPE.SINGLE_TEST);
       }
       patientTestDetailsToDelete.setRate(testNameItem.getRate());  
       patientTestDetailsListToDelete.add(patientTestDetailsToDelete);
    }

    
testToPerformListToDelete.clear();
for(Map.Entry<Integer,java.util.List<TestParameters>> entry:testParametersMapToDelete.entrySet())
{
  for(TestParameters testParameters : entry.getValue())  testToPerformListToDelete.add(testParameters);
}
    PatientTestResults patientTestResultsToDelete=null;
    java.util.List<PatientTestResults> patientTestResultsListToDelete=new ArrayList<>();
    for(TestParameters testParameters:testToPerformListToDelete)
    {
      patientTestResultsToDelete=new PatientTestResultsImpl();
      patientTestResultsToDelete.setParamId(testParameters.getParamId());
      patientTestResultsToDelete.setTestId(testParameters.getTestId());
      patientTestResultsListToDelete.add(patientTestResultsToDelete);
    }
   this.patientEntryManager.updatePatientEntry(patientEntry,patientTestDetailsList,patientTestResultsList,patientTestDetailsListToDelete,patientTestResultsListToDelete);
}

}