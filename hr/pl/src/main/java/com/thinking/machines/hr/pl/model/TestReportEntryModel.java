package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.image.*;
import java.awt.image.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
import java.math.*;
import java.text.*;

public class TestReportEntryModel extends AbstractTableModel
{   private java.util.List<TestMaster> testMasterList=new ArrayList<>();
    private java.util.List<TestParameters> testParametersList=new ArrayList<>();
    private String [] columnNames=new String[7];
    private ImageIcon deleteIcon=new  ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(18,18,Image.SCALE_SMOOTH));
    private int rowSize;
    private PatientTestResultsManager patientTestResultsManager;
    private java.util.Map<Integer,PatientTestResults> patientTestResultsMap=new LinkedHashMap<>();
    private TestParametersManager testParametersManager;
    private TestMasterManager testMasterManager;
    private PatientEntryManager patientEntryManager;
    private int labNo;
    private PatientTestResults patientTestResults; 
    private int testParametersListLength=-1;
    private int testNameRowIndex=0;
    private int testParametersListRow=0;
    private int testParametersListSetRow=0;
    private String testName="";
    
    private static char patientGender;
    private static int patientAge;
    private static String ageType;
    
  java.util.List<Integer> testMasterIdListToDelete=new ArrayList<>();
   java.util.List<TestParameters> modelTestParametersListToDelete=new ArrayList<>();
   private java.util.Map<Integer,java.util.List<TestParameters>> testIdMap= new LinkedHashMap<>();
   private java.util.List<Object> displayRows=new ArrayList<>();
   private java.util.List<TestMaster> testMasterListToDelete=new ArrayList<>();
public TestReportEntryModel(int labNo,String gender,String age,String ageType) throws BLException
{
    patientTestResultsManager = PatientTestResultsManagerImpl.getPatientTestResultsManager();
    testParametersManager = TestParametersManagerImpl.getTestParametersManager();
    testMasterManager = TestMasterManagerImpl.getTestMasterManager();
    patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
    this.labNo = labNo;
    
    calculateRowSize();
    columnNames[0]="S.No.";
    columnNames[1]="Test Name";
    columnNames[2]="Result";
    columnNames[3]="Units";
    columnNames[4]="Normal Range";
    columnNames[5]="Notes";
    columnNames[6]="Delete";
  
   this.patientGender=gender.charAt(0);
        if(age==null || age.trim().length()==0) this.patientAge=0;
        else this.patientAge=Integer.parseInt(age.trim());
        if(ageType==null || ageType.trim().length()==0) ageType="";
         else this.ageType=ageType.trim();    
}
public void deleteParameterByRow()
{

}

    public void setModuleGender(String gender)
    {
    this.patientGender=gender.charAt(0);
    fireTableDataChanged();
    // patientEntryTestToPerformModel.fireTableDataChanged();
    }

    public void setModuleAge(String age)
    {
    if(age==null || age.trim().length()==0) this.patientAge=0;
        else this.patientAge=Integer.parseInt(age.trim());
        fireTableDataChanged();
            // patientEntryTestToPerformgModel.fireTableDataChanged();
       }

       public void setModuleAgeType(String ageType)
       {
          if(ageType==null || ageType.trim().length()==0) ageType="";
         else this.ageType=ageType.trim();
         fireTableDataChanged();
    //    patientEntryTestToPerformModel.fireTableDataChanged();
       }

        public static String getRangesByTestParameters(TestParameters testParameters)
        {
            java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();
            Iterator<ParameterNormalRanges> iterator  =   parameterNormalRangesList.iterator();
            
            ParameterNormalRanges range=null;
            String normalRange="N/A";
            int CHILD_MAX_AGE=18;
            char rGender=' ';
            int i=0;
            while(iterator.hasNext())
            {
              range=iterator.next();
              

              
              if(patientGender=='O') return "N/A";
              if(patientAge>=range.getMinAge() && patientAge<=range.getMaxAge())
              {
                if(range.getMaxAge()<=18) rGender='C';
                else rGender=range.getGender();     
                
                
                if((rGender=='C' && patientAge<=CHILD_MAX_AGE) || (ageType.equalsIgnoreCase("days") || ageType.equalsIgnoreCase("months")))
                {
                    normalRange=range.getNormalRange();
                    break;
                }
                else if(rGender=='A' || rGender==patientGender)
                {
                    normalRange=range.getNormalRange();
                    break;
                }
              }
            }
            return normalRange;
        }

public void calculateRowSize() throws BLException
{
  java.util.List<PatientTestResults> patientTestResultsListInitial=patientTestResultsManager.DSGetByLabNo(labNo);
  displayRows.clear(); 
testIdMap.clear();
patientTestResultsMap.clear();
 int serialCounter=1;
 java.util.List<TestParameters> parametersListForMap=null;
  for(PatientTestResults patientTestResults: patientTestResultsListInitial)
  {
    patientTestResultsMap.put(patientTestResults.getParamId(),patientTestResults);
//     TestMaster tm=testMasterManager.DSGetByTestId(patientTestResults.getTestId());
//  patientTestResultsMap.put(patientTestResults.getParamId(),patientTestResults);
//  if(displayRows.contains(tm)) continue;
TestParameters param=testParametersManager.getByParamId(patientTestResults.getParamId());
if(testIdMap.containsKey(patientTestResults.getTestId())==false) 
{
 parametersListForMap=new ArrayList<>();
 parametersListForMap.add(param);


Collections.sort(parametersListForMap,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
        return left.getParamId()-right.getParamId();
    }
});
testIdMap.put(patientTestResults.getTestId(),parametersListForMap);  
 }else
 {
 parametersListForMap=testIdMap.get(patientTestResults.getTestId());
 parametersListForMap.add(param);
Collections.sort(parametersListForMap,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
        return left.getParamId()-right.getParamId();
    }
});
 

 }


}

  for(Map.Entry<Integer,java.util.List<TestParameters>> entry:testIdMap.entrySet())
  {
     serialCounter=1;
     TestMaster tm=null;
      tm=testMasterManager.DSGetByTestId(entry.getKey());
     
     displayRows.add(tm);
    parametersListForMap=testIdMap.get(entry.getKey());
   for(TestParameters testParameters:parametersListForMap)
    {     
            displayRows.add(new ParametersRowData(serialCounter,testParameters));
serialCounter++;   
  }
  }

  this.rowSize=displayRows.size();

}
public int getRowCount()
{
    return this.rowSize;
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
    if(columnIndex==2) return String.class; 
    if(columnIndex==3 || columnIndex==4 || columnIndex==5) return String.class;
    return Icon.class;
}
public Object getValueAt(int rowIndex, int columnIndex) {
    Object rowData = displayRows.get(rowIndex); // Seedha row ka data nikala
    
    // Agar yeh row TestMaster (Heading) ki hai:
    if (rowData instanceof TestMaster) {
        TestMaster tm = (TestMaster) rowData;
        if (columnIndex == 0) 
          return ""; 

        if (columnIndex == 1) return tm.getTestName().trim(); // Heading print
        if (columnIndex == 2) return ""; 
        if (columnIndex == 3) return ""; 
        if (columnIndex == 4) return ""; 
        if (columnIndex == 5) return ""; 
        if (columnIndex == 6) return null; // Heading par delete button nahi dikhana
    } 
    // Agar yeh row TestParameters ki hai:
    else if (rowData instanceof ParametersRowData) {
        ParametersRowData parameterRowData = (ParametersRowData) rowData;
        TestParameters param=parameterRowData.testParameters;
        if (columnIndex == 0)   return parameterRowData.sno; // S.No
        
        if (columnIndex == 1) return param.getParamName();
        if (columnIndex == 2) return patientTestResultsMap.get(param.getParamId()).getObservedValue(); // "Result input area"
        if (columnIndex == 3) return param.getUnit();   
        if (columnIndex == 4) return getRangesByTestParameters(param);  
        if (columnIndex == 5) return param.getTestNotes();
        if (columnIndex == 6) return deleteIcon;
    }
    return "";
}

public void setValueAt(Object aValue,int rowIndex,int columnIndex)
{
if(columnIndex==2)
{
    ParametersRowData rowData=(ParametersRowData)displayRows.get(rowIndex);
    TestParameters testParameters= rowData.testParameters;
  PatientTestResults patientTestResults=patientTestResultsMap.get(testParameters.getParamId());
  patientTestResults.setObservedValue(String.valueOf(aValue));
fireTableCellUpdated(rowIndex, columnIndex);
}
}// Is method ko apne purane setAbnormalValue se replace karein
public void setAbnormalValue(int rowIndex, int columnIndex) {
    if (columnIndex == 2) {
        ParametersRowData rowData = (ParametersRowData) displayRows.get(rowIndex);
        TestParameters testParameters = rowData.testParameters;
        PatientTestResults patientTestResults = patientTestResultsMap.get(testParameters.getParamId());
        
        // true ko false, aur false ko true banayega
        patientTestResults.setIsAbnormal(!patientTestResults.getIsAbnormal());
        
        // Table UI ko refresh karne ke liye
        fireTableCellUpdated(rowIndex, columnIndex); 
    }
}

// Ye naya helper method add karein jo UI Renderer me kaam aayega
public boolean isRowAbnormal(int rowIndex) {
    Object rowObj = displayRows.get(rowIndex);
    if (rowObj instanceof ParametersRowData) {
        ParametersRowData rowData = (ParametersRowData) rowObj;
        PatientTestResults results = patientTestResultsMap.get(rowData.testParameters.getParamId());
        if (results != null) {
            return results.getIsAbnormal();
        }
    }
    return false;
}
@Override
public boolean isCellEditable(int rowIndex, int columnIndex) {
    // Sirf Result wala column (index 2) editable ho sakta hai
    if(columnIndex == 2) {
        Object rowObj = displayRows.get(rowIndex);
        // Check karein ki yeh Main Heading (TestMaster) toh nahi hai
        if (!(rowObj instanceof TestMaster) && !(rowObj instanceof com.thinking.machines.hr.bl.pojo.TestMasterImpl)) {
            ParametersRowData rowData = (ParametersRowData) rowObj;
            // Agar Title Bold NAHI hai, tabhi Edit karne do
            if (rowData.testParameters.getIsTitleBold() == false) {
                return true; 
            }
        }
    }
    return false; // Title Bold aur Headings automatic lock ho jayengi!
}

public Object getRowObject(int rowIndex) {
    if(rowIndex >= 0 && rowIndex < displayRows.size()) {
        return displayRows.get(rowIndex);
    }
    return null;
}
public TestParameters getParameterByRow(int rowIndex)
{
 Object obj=getRowObject(rowIndex);
 if(obj==null) return null;

if(obj instanceof ParametersRowData)
{
    ParametersRowData parametersRowData=(ParametersRowData)obj;
    return parametersRowData.testParameters; 
}
return null;
}


public class ParametersRowData
{
    public int sno;
    public TestParameters testParameters;
    public ParametersRowData(int sno,TestParameters testParameters)
    {
        this.sno=sno;
        this.testParameters=testParameters;
    }
    
}

public void deleteByParameter(TestParameters testParameters,int rowIndex,int labNo) throws BLException
{
     patientTestResultsManager.deleteByLabNoAndParamId(labNo,testParameters.getParamId());
     fireTableDataChanged();
   calculateRowSize();

}
//Application specific methods
public void deleteFromDisplayRow(java.util.List<TestParameters> testParametersListToDelete,TestMaster testMaster)
{
    Iterator<Object> iterator=displayRows.iterator();
    TestParameters testParameters=null;
    Object object=null;
    java.util.List<Object> displayRowsToDelete=new ArrayList<>();
    while(iterator.hasNext())
    {
        object=iterator.next();
        if(object instanceof ParametersRowData)
        {
            ParametersRowData parametersRowData=(ParametersRowData) object;
            if(testParametersListToDelete.contains(parametersRowData.testParameters))
            {
                patientTestResultsMap.remove(parametersRowData.testParameters.getParamId());
               displayRowsToDelete.add(object);
            }

        }else if(object instanceof TestMaster)
        {
            TestMaster tm=(TestMaster) object;
            if(tm.getTestId()==testMaster.getTestId())  displayRowsToDelete.add(object);
        }
        }

for(Object ob : displayRowsToDelete)
{
    displayRows.remove(ob);
}
this.rowSize=displayRows.size();
    fireTableDataChanged();
}
public void update(PatientEntry patientEntry) throws BLException
{
patientEntryManager.updatePatientEntry(patientEntry,patientTestResultsMap,testMasterIdListToDelete);
}
public void deleteTestMaster(TestMaster testMaster) throws BLException
{
    java.util.List<TestParameters> testParametersListToDelete=testIdMap.get(testMaster.getTestId());
    modelTestParametersListToDelete=testIdMap.get(testMaster.getTestId());
     testMasterIdListToDelete.add(testMaster.getTestId());
    deleteFromDisplayRow(testParametersListToDelete,testMaster);
}
}