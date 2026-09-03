package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.*;
import com.thinking.machines.hr.pl.ui.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;

import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
public class TestMasterModel extends AbstractTableModel
{
 private java.util.List<TestGroup> testGroupList=null;
 private TestGroupModel testGroupModel;
 private TestMasterManager testMasterManager;
 private TestParametersManager testParametersManager;
 private java.util.List<TestParameters> testParametersList;
 private String[] columnNames;
 private final ImageIcon editIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/edit.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));;
 private final ImageIcon deleteIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));
  private java.util.List<TestParameters> testParametersListToDelete;
  private java.util.List<TestParameters> testParametersListToUpdate;
  private java.util.List<TestParameters> testParametersListToAdd;
  private java.util.List<ParameterNormalRanges> modelParameterNormalRangesList=new ArrayList<>();
  private java.util.List<ParameterNormalRanges> parameterNormalRangesList=new ArrayList<>();
 public TestMasterModel() throws BLException
{
   columnNames=new String[8];
   columnNames[0]="Parameter Name";
   columnNames[1]="Unit";
   columnNames[2]="Default";
   columnNames[3]="Normal Range";
   columnNames[4]="Min Range";
   columnNames[5]="Max Range";
   columnNames[6]="";
   columnNames[7]="";

 testParametersList=new ArrayList<>();
 testParametersListToDelete=new ArrayList<>();
 testParametersListToUpdate=new ArrayList<>();
 testParametersListToAdd=new ArrayList<>();
   testParametersManager=TestParametersManagerImpl.getTestParametersManager();
   testMasterManager=TestMasterManagerImpl.getTestMasterManager();
    testGroupModel=new TestGroupModel();
    testGroupList=testGroupModel.getTestGroupList();
 }
 public java.util.List<TestGroup> getTestGroupList()
 {
    return testGroupList;
 }
public int getRowCount()
{
    return this.testParametersList.size();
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
   java.util.List<ParameterNormalRanges> parameterNormalRangesList=new ArrayList<>();
   if(columnIndex==0) return this.testParametersList.get(rowIndex).getParamName();
   if(columnIndex==1) return this.testParametersList.get(rowIndex).getUnit();
   if(columnIndex==2) return this.testParametersList.get(rowIndex).getDefaultValue();
   
    if(columnIndex==3) 
    {parameterNormalRangesList=this.testParametersList.get(rowIndex).getParameterNormalRangesList();
String normalRange="";
String rangeMale="";
String rangeFemale="";
String rangeAll="";
String rangeChild="";

for(ParameterNormalRanges range :parameterNormalRangesList)
{
   if(range.getGender()=='m' || range.getGender()=='M')
   {
      
    rangeMale+="M:";
    rangeMale+=String.valueOf(range.getNormalRange());
    rangeMale+=" | ";
   }else if(range.getGender()=='f' || range.getGender()=='F')
   {
      
       rangeFemale+="F:";
       rangeFemale+=String.valueOf(range.getNormalRange());
       rangeFemale+=" | ";
   }
   else if(range.getGender()=='c' || range.getGender()=='C') 
   {
   rangeChild+="C:";
   rangeChild+=String.valueOf(range.getNormalRange());
   rangeChild+=" | ";
   }else if(range.getGender()=='A' || range.getGender()=='a') 
   {
   rangeAll=String.valueOf(range.getNormalRange());
   return rangeAll;
   }
   }
   
normalRange+=rangeMale+rangeFemale+rangeChild;
return normalRange;
   
    }

    if(columnIndex==4)
    {

parameterNormalRangesList=this.testParametersList.get(rowIndex).getParameterNormalRangesList();
String minRange="";
String rangeMale="";
String rangeFemale="";
String rangeAll="";
String rangeChild="";
for(ParameterNormalRanges range :parameterNormalRangesList)
{
   if(range.getGender()=='m' || range.getGender()=='M')
   {
    rangeMale+="M:";
    rangeMale+=String.valueOf(range.getMinRange());
    rangeMale+=" | ";
   }else if(range.getGender()=='f' || range.getGender()=='F')
   {
       rangeFemale+="F:";
       rangeFemale+=String.valueOf(range.getMinRange());
       rangeFemale+=" | ";
   }
   else if(range.getGender()=='c' || range.getGender()=='C') 
   {
   rangeChild+="C:";
   rangeChild+=String.valueOf(range.getMinRange());
   rangeChild+=" | ";
   }else if(range.getGender()=='A' || range.getGender()=='a') 
   {
   rangeAll+="All:";
   rangeAll=String.valueOf(range.getMinRange());
   return rangeAll;
   }
}
minRange+=rangeMale+rangeFemale+rangeChild;
return minRange;

    }
    if(columnIndex==5)
    { 
parameterNormalRangesList=this.testParametersList.get(rowIndex).getParameterNormalRangesList();
String maxRange="";
String rangeMale="";
String rangeFemale="";
String rangeAll="";
String rangeChild="";

for(ParameterNormalRanges range :parameterNormalRangesList)
{
   if(range.getGender()=='m' || range.getGender()=='M')
   {
    rangeMale+="M:";
    rangeMale+=String.valueOf(range.getMaxRange());
    rangeMale+=" | ";
   }else if(range.getGender()=='f' || range.getGender()=='F')
   {
       rangeFemale+="F:";
       rangeFemale+=String.valueOf(range.getMaxRange());
       rangeFemale+=" | ";
   }
   else if(range.getGender()=='c' || range.getGender()=='C') 
   {
   rangeChild+="C:";
   rangeChild+=String.valueOf(range.getMaxRange());
   rangeChild+=" | ";
   }else if(range.getGender()=='A' || range.getGender()=='a') 
   {
   rangeAll+="All:";
   rangeAll=String.valueOf(range.getMaxRange());
   return rangeAll;
   }
   }
   
maxRange+=rangeMale+rangeFemale+rangeChild;
return maxRange;
   }

if(columnIndex==6) return editIcon;
if(columnIndex==7) return deleteIcon;
return null;
// if(columnIndex==7) return this.testParametersList.get(


}
public Class getColumnClass(int columnIndex)
{
   if(columnIndex==0 || columnIndex==1 || columnIndex==2  || columnIndex==3) return String.class;
   if(columnIndex==4 || columnIndex==5) return String.class;
   if(columnIndex==6 || columnIndex==7) return Icon.class;
   return Object.class;
}
public boolean isCellEditable(int rowIndex,int columnIndex)
{
return false;
}

public boolean moveRowUp(int rowIndex) throws BLException
{
   BLException blExeption=new BLException();
   if(rowIndex==-1) 
{
   return false;
}
if(rowIndex==0){
   return false;
}
TestParameters testParameters=getTestParametersAt(rowIndex);
TestParameters upperTestParameters=getTestParametersAt(rowIndex-1);
int tmpDisplayOrder=0;
tmpDisplayOrder=testParameters.getDisplayOrder();
testParameters.setDisplayOrder(upperTestParameters.getDisplayOrder());
upperTestParameters.setDisplayOrder(tmpDisplayOrder);
if(testParametersListToUpdate.contains(testParameters)==false)
{
   
  testParametersListToUpdate.add(testParameters);
}
if(testParametersListToUpdate.contains(upperTestParameters)==false)
{
  testParametersListToUpdate.add(upperTestParameters);
}

Collections.sort(testParametersList,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
      return left.getDisplayOrder()-right.getDisplayOrder();
    }
   });


Collections.sort(testParametersListToAdd,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
      return left.getDisplayOrder()-right.getDisplayOrder();
    }
   });

   fireTableDataChanged();
   return true;
}





public boolean moveRowDown(int rowIndex) throws BLException
{
   BLException blExeption=new BLException();
   if(rowIndex==-1) 
{
   return false;
}
if(rowIndex==testParametersList.size()-1)
{
   return false;
}
if(rowIndex==testParametersList.size())
{
   return false;
}
TestParameters testParameters=getTestParametersAt(rowIndex);
TestParameters lowerTestParameters=getTestParametersAt(rowIndex+1);
int tmpDisplayOrder=0;
tmpDisplayOrder=testParameters.getDisplayOrder();
testParameters.setDisplayOrder(lowerTestParameters.getDisplayOrder());
lowerTestParameters.setDisplayOrder(tmpDisplayOrder);



if(testParametersListToUpdate.contains(testParameters)==false)
{
  testParametersListToUpdate.add(testParameters);
}
if(testParametersListToUpdate.contains(lowerTestParameters)==false)
{
  testParametersListToUpdate.add(lowerTestParameters);
}

Collections.sort(testParametersList,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
      return left.getDisplayOrder()-right.getDisplayOrder();
    }
   });
   
   
Collections.sort(testParametersListToAdd,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
      return left.getDisplayOrder()-right.getDisplayOrder();
    }
   });
   
   fireTableDataChanged();
   return true;
}
public void addRanges(java.util.List<ParameterNormalRanges> parameterNormalRangesList1)
{
   this.parameterNormalRangesList=parameterNormalRangesList1;

   for(ParameterNormalRanges parameterNormalRanges : parameterNormalRangesList)
   {
      ParameterNormalRanges modelParameterNormalRanges=new  ParameterNormalRangesImpl();
      modelParameterNormalRanges.setRangeId(parameterNormalRanges.getRangeId());
      modelParameterNormalRanges.setGender(parameterNormalRanges.getGender());
      modelParameterNormalRanges.setParamId(parameterNormalRanges.getParamId());
      modelParameterNormalRanges.setMinAge(parameterNormalRanges.getMinAge());
      modelParameterNormalRanges.setMaxAge(parameterNormalRanges.getMaxAge());
      modelParameterNormalRanges.setAgeType(parameterNormalRanges.getAgeType());
      modelParameterNormalRanges.setNormalRange(parameterNormalRanges.getNormalRange());
      modelParameterNormalRanges.setMinRange(parameterNormalRanges.getMinRange());
      modelParameterNormalRanges.setMaxRange(parameterNormalRanges.getMaxRange());
     
      this.modelParameterNormalRangesList.add(modelParameterNormalRanges);
   }
   parameterNormalRangesList.clear();
parameterNormalRangesList1.clear();
}
public void removeParameter(TestParameters testParameter)
{
   this.testParametersList.remove(testParameter);
   if(testParametersListToAdd.contains(testParameter)) this.testParametersListToAdd.remove(testParameter);
   fireTableDataChanged();
}
public void addParameter(TestParameters testParameter) throws BLException
{
   boolean paramNameExists=testParametersList.stream().anyMatch(details->details.getParamName().equalsIgnoreCase(testParameter.getParamName()));
   
if(paramNameExists)
{
   BLException blException=new BLException();
   blException.setGenericException("Parameter name "+testParameter.getParamName()+" already exists");
   throw blException;
}

java.util.List<ParameterNormalRanges> parameterNormalRangesListToAdd=new ArrayList<>();
   for(ParameterNormalRanges modelParameterNormalRanges : modelParameterNormalRangesList)
   {
      ParameterNormalRanges parameterNormalRanges=new  ParameterNormalRangesImpl();
      parameterNormalRanges.setRangeId(modelParameterNormalRanges.getRangeId());
      parameterNormalRanges.setGender(modelParameterNormalRanges.getGender());
      parameterNormalRanges.setParamId(modelParameterNormalRanges.getParamId());
      parameterNormalRanges.setMinAge(modelParameterNormalRanges.getMinAge());
      parameterNormalRanges.setMaxAge(modelParameterNormalRanges.getMaxAge());
      parameterNormalRanges.setAgeType(modelParameterNormalRanges.getAgeType());
      parameterNormalRanges.setNormalRange(modelParameterNormalRanges.getNormalRange());
      parameterNormalRanges.setMinRange(modelParameterNormalRanges.getMinRange());
      parameterNormalRanges.setMaxRange(modelParameterNormalRanges.getMaxRange());
      parameterNormalRangesListToAdd.add(parameterNormalRanges);
   }

modelParameterNormalRangesList.clear();
   testParameter.setParameterNormalRangesList(parameterNormalRangesListToAdd); 
testParameter.setDisplayOrder(testParametersList.size());

parameterNormalRangesList.clear();
   this.testParametersListToAdd.add(testParameter);

   this.testParametersList.add(testParameter);
   Collections.sort(testParametersList,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
      return left.getDisplayOrder()-right.getDisplayOrder();
    }
   });
fireTableRowsInserted(testParametersList.size()-1,testParametersList.size()-1);
}
public void clearParametersList()
{
   this.testParametersList.clear();
   fireTableDataChanged();
}
 //aplication specific methods
 public void add(TestMaster testMaster) throws BLException
 {

     if(this.testParametersList.size()==0 || testParametersList==null)
{
BLException blException=new BLException();
blException.setGenericException("Please add a parameter before add Test master");
throw blException;
}
testMasterManager.addTestMaster(testMaster,testParametersListToAdd);
 }
public void update(TestMaster testMaster) throws BLException
{
 testMasterManager.updateTestMaster(testMaster,testParametersListToAdd,testParametersListToUpdate,testParametersListToDelete);
  fireTableDataChanged();
}
public TestParameters getTestParametersAt(int rowIndex) throws BLException
{
   Iterator<TestParameters> iterator=this.testParametersList.iterator();
 int   index=0;
   TestParameters t;
   while(iterator.hasNext())
   {
      t=iterator.next();
      if(rowIndex==index) return t;
      index++;
   }
   BLException blException=new BLException();
   blException.setGenericException("Row Index is not available "+rowIndex);
   throw blException;
}
public int getIndexOf(TestParameters testParameters) throws BLException
{
   int index=0;
   Iterator<TestParameters> iterator=this.testParametersList.iterator();
   TestParameters t;
   while(iterator.hasNext())
   {
      t=iterator.next();
      if(t.getParamId()==testParameters.getParamId())return index;
   index++;
   }
      BLException blException=new BLException();
   blException.setGenericException("Row Index is not available");
   throw blException;
}




public int getIndexOfParamName(String paramName) throws BLException
{
   int index=0;
   Iterator<TestParameters> iterator=this.testParametersList.iterator();
   TestParameters t;
   while(iterator.hasNext())
   {
      t=iterator.next();
      if(t.getParamName().trim().equalsIgnoreCase(paramName.trim()))return index;
   index++;
   }
      BLException blException=new BLException();
   blException.setGenericException("Row Index is not available");
   throw blException;
}

public int getParamIdAt(int rowIndex) throws BLException
 {
   Iterator<TestParameters> iterator=this.testParametersList.iterator();
   int index=0;
   TestParameters t;
   if(iterator.hasNext())
   {
      t=iterator.next();
      if(index==rowIndex)  return t.getParamId();
      index++;
   }
   BLException blException=new BLException();
   blException.setGenericException("Row Index is not available "+rowIndex);
   throw blException;
 }
 public void setFireTableDataChanged()
 {
    fireTableDataChanged();   
 }
 public void showParametersByTestId(int testId)throws BLException
 {
this.testParametersList = testParametersManager.DSGetByTestId(testId);

Collections.sort(testParametersList,new Comparator<TestParameters>(){
    public int compare(TestParameters left,TestParameters right)
    {
      return left.getDisplayOrder()-right.getDisplayOrder();
    }
   });

this.testParametersListToAdd.clear();
this.testParametersListToUpdate.clear();
this.testParametersListToDelete.clear();


// for(TestParametersList testParameters: testParametersList)
// {
//    java.util.List<parameterNormalRanges> rangesList=testParametersList.getParameterNormalRangesList();
   
// }
fireTableDataChanged();
 }
 public TestMaster getTestMasterByTestId(int testId) throws BLException
 {
   TestMaster testMaster=testMasterManager.DSGetByTestId(testId);
   return testMaster;
 }
 public void testParameterToUpdate(TestParameters testParameter,TestParameters testParameterToEdit)  throws BLException
 {
   boolean paramNameExists=false;
   paramNameExists=testParametersListToUpdate.stream().anyMatch(details->details.getParamName().equalsIgnoreCase(testParameter.getParamName()) && details.getParamId()!=testParameter.getParamId());
   paramNameExists= testParametersList.stream().anyMatch(details->details!=testParameterToEdit   && details.getParamName().equalsIgnoreCase(testParameter.getParamName())  && details.getParamId()!=testParameter.getParamId());
   
if(paramNameExists)
{
   BLException blException=new BLException();
   blException.setGenericException("Parameter Name :"+testParameter.getParamName()+" already exists");
   throw blException;
}


java.util.List<ParameterNormalRanges> parameterNormalRangesListToUpdate=new ArrayList<>();
   for(ParameterNormalRanges modelParameterNormalRanges : modelParameterNormalRangesList)
   {
      ParameterNormalRanges parameterNormalRanges=new  ParameterNormalRangesImpl();
      parameterNormalRanges.setRangeId(modelParameterNormalRanges.getRangeId());
      parameterNormalRanges.setGender(modelParameterNormalRanges.getGender());
      parameterNormalRanges.setParamId(modelParameterNormalRanges.getParamId());
      parameterNormalRanges.setMinAge(modelParameterNormalRanges.getMinAge());
      parameterNormalRanges.setMaxAge(modelParameterNormalRanges.getMaxAge());
      parameterNormalRanges.setAgeType(modelParameterNormalRanges.getAgeType());
      parameterNormalRanges.setNormalRange(modelParameterNormalRanges.getNormalRange());
      parameterNormalRanges.setMinRange(modelParameterNormalRanges.getMinRange());
      parameterNormalRanges.setMaxRange(modelParameterNormalRanges.getMaxRange());
      parameterNormalRangesListToUpdate.add(parameterNormalRanges);
   }

modelParameterNormalRangesList.clear();
   testParameter.setParameterNormalRangesList(parameterNormalRangesListToUpdate); 

   if(testParameter.getParamId()!=0) testParametersListToUpdate.add(testParameter);
   testParametersList.remove(getIndexOfParamName(testParameterToEdit.getParamName()));
   testParametersList.add(testParameter);
   fireTableDataChanged();
 }
 public void testParameterToDelete(int rowIndex) throws BLException
 {
   TestParameters testParameters=getTestParametersAt(rowIndex);
   testParametersList.remove(testParameters);
   if(testParametersListToAdd.contains(testParameters))   testParametersListToAdd.remove(testParameters);
     else testParametersListToDelete.add(testParameters);
 }
public void setFireTableRowsDeleted(int row1,int row2)
{
fireTableRowsDeleted(row1,row2);
}
//  public void updateParameters(TestParameters testParameters) throws BLException
//  {
// testParametersManager.updateTestParameters(testParameters);
// TestParameters modelTestParameters=this.testParametersManager.getByParamId(testParameters.getParamId());
//  int rowIndex=getIndexOf(testParameters);
//   this.testParametersList.remove(rowIndex);
//    testParameters.setDisplayOrder(rowIndex);
//   this.testParametersList.add(rowIndex,modelTestParameters);
//   fireTableDataChanged();
// //   fireTableRowsInserted(testParameters.getDisplayOrder()-1,testParameters.getDisplayOrder()-1);
//  }
}