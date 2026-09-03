package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

import com.thinking.machines.hr.bl.interfaces.notifications.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
import java.awt.*;
import java.math.*;
public class PatientEntryChooseTestModel extends AbstractTableModel
{    
    private java.util.List<TestParameters> testParametersList=new ArrayList<>();
    private String columnNames[];
    private TestMasterManager testMasterManager;
    private TestParametersManager testParametersManager;
    private PatientEntryTestToPerformModel patientEntryTestToPerformModel;
    private static char patientGender;
    private static int patientAge;
    private static String ageType;
    public PatientEntryChooseTestModel(PatientEntryTestToPerformModel patientEntryTestToPerformModel,String gender,String age,String ageType) throws BLException
    {
        columnNames=new String[4];
        columnNames[0]="";
        columnNames[1]="Parameter Name";
        columnNames[2]="Normal Range";
        columnNames[3]="Test Name";
        testMasterManager=TestMasterManagerImpl.getTestMasterManager();
        testParametersManager=TestParametersManagerImpl.getTestParametersManager();
        this.patientEntryTestToPerformModel=patientEntryTestToPerformModel;
        this.patientGender=gender.charAt(0);
        if(age==null || age.trim().length()==0) this.patientAge=0;
        else this.patientAge=Integer.parseInt(age.trim());
        if(ageType==null || ageType.trim().length()==0) ageType="";
         else this.ageType=ageType.trim();
    }
    public void setModuleGender(String gender,int age)
    {
        if(age<=18) this.patientGender='c';
 else this.patientGender=gender.charAt(0);
    fireTableDataChanged();
    patientEntryTestToPerformModel.fireTableDataChanged();
    }
    public void setModuleAge(String age)
    {
    if(age==null || age.trim().length()==0) this.patientAge=0;
        else this.patientAge=Integer.parseInt(age.trim());
        fireTableDataChanged();
            patientEntryTestToPerformModel.fireTableDataChanged();
       }
       public void setModuleAgeType(String ageType)
       {
          if(ageType==null || ageType.trim().length()==0) ageType="";
         else this.ageType=ageType.trim();
         fireTableDataChanged();
             patientEntryTestToPerformModel.fireTableDataChanged();
    }
    public int getRowCount()
    {
        return testParametersList.size();
    }
    public int getColumnCount()
    {
        return columnNames.length;
    }
    public String getColumnName(int columnIndex)
    {
        return this.columnNames[columnIndex];
    }
    public Object getValueAt(int rowIndex,int columnIndex)
    {
        if(columnIndex==0) return patientEntryTestToPerformModel.getTestToPerformList().contains(testParametersList.get(rowIndex));
        if(columnIndex==1) return testParametersList.get(rowIndex).getParamName();
        if(columnIndex==2) 
       {
        return  getRangesByTestParameters(testParametersList.get(rowIndex));
        }
         try
        {
          return testMasterManager.DSGetByTestId(testParametersList.get(rowIndex).getTestId()).getTestName();
        }catch(BLException blException)
        {
            return null;
        }
        }
        public static String getRangesByTestParameters(TestParameters testParameters)
        {
            java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();
            Iterator<ParameterNormalRanges> iterator  =   parameterNormalRangesList.iterator();
            ParameterNormalRanges range=null;
            String normalRange="N/A";
            int CHILD_MAX_AGE=18;
            while(iterator.hasNext())
            {
              range=iterator.next();
              if(patientGender=='O') return "N/A";
              if(patientAge>=range.getMinAge() && patientAge<=range.getMaxAge())
              {
                char rGender=range.getGender();
                if(rGender==patientGender || ((rGender=='C' && patientAge<=CHILD_MAX_AGE) || ageType.equalsIgnoreCase("days") || ageType.equalsIgnoreCase("months")) || rGender=='A'){
                    normalRange=range.getNormalRange();
                    break;
                }
              }
            }
            return normalRange;
        }
    public Class getColumnClass(int columnIndex)
    {
        if(columnIndex==0) return Boolean.class;
            return String.class;
    }
    public boolean isCellEditable(int rowIndex,int columnIndex)
    {
         return columnIndex==0;
    }
    public void fetchParameters(int testId)throws BLException
    {
 testParametersList=testParametersManager.DSGetByTestId(testId); 
 Collections.sort(this.testParametersList,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
        return left.getParamName().toUpperCase().compareTo(right.getParamName().toUpperCase());
    }
 });
 fireTableDataChanged();
  }
  public void clearFetchedParameters()
  {
    testParametersList.clear();
    fireTableDataChanged();
  }

  public void setValueAt(Object aValue,int rowIndex,int columnIndex)
  {
    if(columnIndex==0)
    {
        Boolean isRowTicked=(Boolean) aValue;
        TestParameters clickedParameter=testParametersList.get(rowIndex);
        if(isRowTicked)
        {
            patientEntryTestToPerformModel.addTestParameter(clickedParameter);
        }
        else
        {
            patientEntryTestToPerformModel.deleteTestParameter(clickedParameter);
        }
        fireTableCellUpdated(rowIndex,columnIndex);
    }
  }
}