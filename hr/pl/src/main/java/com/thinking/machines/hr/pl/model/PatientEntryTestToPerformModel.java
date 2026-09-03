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
public class PatientEntryTestToPerformModel extends AbstractTableModel
{
    private java.util.List<TestParameters> testToPerformList=new ArrayList<>();
    private java.util.List<TestParameters> testToPerformListToAdd=new ArrayList<>();
    private java.util.List<TestParameters> testToPerformListToDelete=new ArrayList<>();
    private java.util.Map<Integer,TestParameters> testToPerformMap=new HashMap<>();
    private ImageIcon deleteIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));

    private String columnNames[];
    private TestMasterManager testMasterManager;
    private static PatientEntryTestToPerformModel patientEntryTestToPerformModel;
    
    private PatientEntryTestToPerformModel()  throws BLException
    {
        columnNames=new String[6];
        columnNames[0]="S.NO";
        columnNames[1]="Parameter Name";
        columnNames[2]="Test Name";
        columnNames[3]="Normal Range";
        columnNames[4]="Units";
        columnNames[5]="Delete";
        testMasterManager=TestMasterManagerImpl.getTestMasterManager();
    }
    public  void populateTestToPerformByLabNo(int labNo) throws BLException
    {
        testToPerformList.clear();
    testToPerformListToAdd.clear();
    testToPerformListToDelete.clear();
        PatientTestResultsManager patientTestResultsManager=PatientTestResultsManagerImpl.getPatientTestResultsManager();
        TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
        java.util.List<PatientTestResults> patientTestResultsList=patientTestResultsManager.DSGetByLabNo(labNo);
for(PatientTestResults patientTestResults : patientTestResultsList)
{
    TestParameters tp=testParametersManager.getByParamId(patientTestResults.getParamId());
testToPerformList.add(tp);
}

fireTableDataChanged();
    }
    public static PatientEntryTestToPerformModel getPatientEntryTestToPerformModel() throws BLException
    {
if(patientEntryTestToPerformModel==null) patientEntryTestToPerformModel=new PatientEntryTestToPerformModel();
return patientEntryTestToPerformModel;
    }
    public int getRowCount()
    {
        return testToPerformList.size();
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
        if(columnIndex==0) return rowIndex+1;
        if(columnIndex==1) return testToPerformList.get(rowIndex).getParamName();
        if(columnIndex==2)
        {
      try
        {
          return testMasterManager.DSGetByTestId(testToPerformList.get(rowIndex).getTestId()).getTestName();
        }catch(BLException blException)
        {
            return null;
        }
    }
       if(columnIndex==3) return PatientEntryChooseTestModel.getRangesByTestParameters(testToPerformList.get(rowIndex));
         if(columnIndex==4) return testToPerformList.get(rowIndex).getUnit();
        return deleteIcon;
        }

    public Class getColumnClass(int columnIndex)
    {
        if(columnIndex<=4) return String.class;
        return Icon.class;
    }

    //Application specific methods

public TestParameters getTestParametersAt(int rowIndex) throws BLException
{
Iterator<TestParameters> iterator=testToPerformList.iterator();
TestParameters t;
int index=0;
while(iterator.hasNext())
{
    t=iterator.next();
    if(index==rowIndex) return t;
    index++;
}
BLException blException=new BLException();
blException.setGenericException("Invalid Index :"+rowIndex);
throw blException;
}    
    public void clearTestToPerformList()
{
    testToPerformList.clear();
    fireTableDataChanged();
}
public void clearAllList()
{
    this.testToPerformList.clear();
    this.testToPerformListToDelete.clear();
    this.testToPerformListToAdd.clear();
}

 public java.util.List<TestParameters> getTestToPerformList()
 {
     return this.testToPerformList;
}

 public java.util.List<TestParameters> getTestToPerformListToAdd()
 {
     return this.testToPerformListToAdd;
}
public java.util.List<TestParameters> getTestToPerformListToDelete()
{
    return this.testToPerformListToDelete;
}
    public void addTestParameter(TestParameters testParameter)
    {
        if(!testToPerformList.contains(testParameter))
      {
        testToPerformList.add(testParameter);   
        if(testToPerformListToAdd.contains(testParameter)==false) testToPerformListToAdd.add(testParameter);
        if(testToPerformListToDelete.contains(testParameter)) testToPerformListToDelete.remove(testParameter);
        fireTableDataChanged();
   }  
 }
 public void deleteTestParametersByTestId(int testId)
 {
    TestParameters testParameters=null;
    for(int x=0;x<testToPerformList.size();x++)
    {
      testParameters=testToPerformList.get(x);
      if(testParameters.getTestId()==testId) 
      {
      testToPerformList.remove(testParameters);
      if(testToPerformListToAdd.contains(testParameters)) testToPerformListToAdd.remove(testParameters);
      else testToPerformListToDelete.add(testParameters);
      x--;
      }
      }
fireTableDataChanged();
 }
 public void deleteTestParameter(TestParameters testParameter)
 {
    testToPerformList.remove(testParameter);
      if(testToPerformListToAdd.contains(testParameter)) testToPerformListToAdd.remove(testParameter);
      else testToPerformListToDelete.add(testParameter);
          testToPerformListToDelete.forEach((t)->{
    
    });

    fireTableDataChanged();
 }
}