package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.notifications.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.math.*;

    public class TestMasterManagerImpl implements TestMasterManager
    {
        private Map<Integer,TestMaster> testIdWiseTestMasterMap=null;
        private Map<String,TestMaster> testNameWiseTestMasterMap=null;
        private Set<TestMaster> testMasterSet=null;
private java.util.List<TestMasterAddListener> listeners;
        private static TestMasterManager testMasterManager=null;
        private TestMasterManagerImpl()throws BLException
    {
        populateDataStructures();
    }
    public static TestMasterManager getTestMasterManager() throws BLException
    {
        if(testMasterManager==null) testMasterManager=new TestMasterManagerImpl();
        return testMasterManager;
    }
    public void populateDataStructures() throws BLException
    {
        listeners=new ArrayList<>();
testIdWiseTestMasterMap=new HashMap<>();
testNameWiseTestMasterMap=new HashMap<>();
testMasterSet=new TreeSet<>();
try
{
TestMasterDAO testMasterDAO=new TestMasterDAOImpl();
java.util.List<TestMasterDTO> testMasterDTOList=testMasterDAO.getAll();
testMasterDTOList.forEach((testMasterDTO)->{
    TestMaster testMaster=new TestMasterImpl();
    testMaster.setTestId(testMasterDTO.getTestId());
    testMaster.setGroupId(testMasterDTO.getGroupId());
    testMaster.setTestName(testMasterDTO.getTestName());
    testMaster.setPrintHeadingName(testMasterDTO.getPrintHeadingName());
    testMaster.setShortName(testMasterDTO.getShortName());
    testMaster.setMRP(testMasterDTO.getMRP());
    testMaster.setCost(testMasterDTO.getCost());
    testMaster.setMethod(testMasterDTO.getMethod());
    testMaster.setComments(testMasterDTO.getComments());

testIdWiseTestMasterMap.put(testMaster.getTestId(),testMaster);
testNameWiseTestMasterMap.put(testMaster.getTestName(),testMaster);
testMasterSet.add(testMaster);
});
   }catch(DAOException daoException)
   {
    BLException blException = new BLException();
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
      }
      
    public void setTestMasterAddListener(TestMasterAddListener listener)
    {
        this.listeners.add(listener);
    }
        public void addTestMaster(TestMaster testMaster,List<TestParameters> testParametersList) throws BLException
        {
            BLException blException=new BLException();
            if(testMaster==null) 
            {
                blException.setGenericException("testMaster is null");
                throw blException;
            }
             if(testParametersList.size()==0) 
        {
            blException.setGenericException("TestParametersList is empty");
            throw blException;
        }
           
            int testId=testMaster.getTestId();
            int groupId=testMaster.getGroupId();
            String testName=testMaster.getTestName();
            String printHeadingName=testMaster.getPrintHeadingName();
            String shortName=testMaster.getShortName();
                                         
            BigDecimal mrp=testMaster.getMRP();
            BigDecimal cost=testMaster.getCost();
            String method=testMaster.getMethod();
            String comments=testMaster.getComments();
            if(testId!=0) blException.addException("testId","testId should be zero");
            if(groupId<=0) blException.addException("groupId","group id should not be negative or zero");
            if(testName==null) blException.addException("testName","testName is null");
            testName=testName.trim();
            if(testName.length()==0) blException.addException("testName","test Name required");
            if(printHeadingName==null)blException.addException("printHeadingName","print Heading name is null");
            printHeadingName=printHeadingName.trim();
            if(printHeadingName.length()==0) blException.addException("printHeadingName","Print heading name required");
            if(shortName!=null) shortName=shortName.trim();
            if(blException.hasExceptions()) throw  blException;

try
{
   TestMasterDTO testMasterDTO=new TestMasterDTOImpl();
   testMasterDTO.setGroupId(groupId);
   testMasterDTO.setTestId(testId);
   testMasterDTO.setTestName(testName);
   testMasterDTO.setPrintHeadingName(printHeadingName);
   testMasterDTO.setShortName(shortName);
   testMasterDTO.setMRP(mrp);
   testMasterDTO.setCost(cost);
   testMasterDTO.setMethod(method);
   testMasterDTO.setComments(comments);
   TestMasterDAO testMasterDAO=new TestMasterDAOImpl();
java.util.List<TestParametersDTO> testParametersDTOList =new ArrayList<>();
for(TestParameters testParameters:testParametersList)
{       
    TestParametersDTO testParametersDTO=new TestParametersDTOImpl();
    testParametersDTO.setParamId(testParameters.getParamId());
    testParametersDTO.setTestId(testParameters.getTestId());
    testParametersDTO.setParamName(testParameters.getParamName());
    testParametersDTO.setUnit(testParameters.getUnit());
    testParametersDTO.setDefaultValue(testParameters.getDefaultValue());
    testParametersDTO.setTestMethod(testParameters.getTestMethod());
    testParametersDTO.setTestNotes(testParameters.getTestNotes());
    testParametersDTO.setMachinesKeyword(testParameters.getMachinesKeyword());
    testParametersDTO.setIsWidal(testParameters.getIsWidal());
    testParametersDTO.setIsTitleBold(testParameters.getIsTitleBold());
    testParametersDTO.setIsUnderline(testParameters.getIsUnderline());
    testParametersDTO.setIsDlcFormula(testParameters.getIsDlcFormula());
    testParametersDTO.setDisplayOrder(testParameters.getDisplayOrder());
 
 java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=new ArrayList<>();
java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();

for(ParameterNormalRanges parameterNormalRanges : parameterNormalRangesList)
{
    ParameterNormalRangesDTO parameterNormalRangesDTO = new ParameterNormalRangesDTOImpl();
    parameterNormalRangesDTO.setRangeId(parameterNormalRanges.getRangeId());
    parameterNormalRangesDTO.setParamId(parameterNormalRanges.getParamId());
    parameterNormalRangesDTO.setGender(parameterNormalRanges.getGender());
    parameterNormalRangesDTO.setMinAge(parameterNormalRanges.getMinAge());
    parameterNormalRangesDTO.setMaxAge(parameterNormalRanges.getMaxAge());
    parameterNormalRangesDTO.setAgeType(parameterNormalRanges.getAgeType());
    parameterNormalRangesDTO.setNormalRange(parameterNormalRanges.getNormalRange());
    parameterNormalRangesDTO.setMinRange(parameterNormalRanges.getMinRange());
    parameterNormalRangesDTO.setMaxRange(parameterNormalRanges.getMaxRange());
          parameterNormalRangesDTOList.add(parameterNormalRangesDTO);
}
testParametersDTO.setParameterNormalRangesDTOList(parameterNormalRangesDTOList);
testParametersDTOList.add(testParametersDTO);
}
   testMasterDAO.addAll(testMasterDTO,testParametersDTOList);  //yaha pr ye aayega null ki jagah, testParametersDTOList   
    testId=testMasterDTO.getTestId();   
    java.util.List<TestParameters> testParametersDSList = new ArrayList<>();

for(TestParametersDTO testParametersDTO : testParametersDTOList)
{
TestParameters dstestParameters=new TestParametersImpl();
    dstestParameters.setParamId(testParametersDTO.getParamId());
    dstestParameters.setTestId(testParametersDTO.getTestId());
    dstestParameters.setParamName(testParametersDTO.getParamName());
    dstestParameters.setUnit(testParametersDTO.getUnit());
    dstestParameters.setDefaultValue(testParametersDTO.getDefaultValue());
    dstestParameters.setTestMethod(testParametersDTO.getTestMethod());
    dstestParameters.setTestNotes(testParametersDTO.getTestNotes());
    dstestParameters.setMachinesKeyword(testParametersDTO.getMachinesKeyword());
    dstestParameters.setIsWidal(testParametersDTO.getIsWidal());
    dstestParameters.setIsTitleBold(testParametersDTO.getIsTitleBold());
    dstestParameters.setIsUnderline(testParametersDTO.getIsUnderline());
   dstestParameters.setIsDlcFormula(testParametersDTO.getIsDlcFormula());
    dstestParameters.setDisplayOrder(testParametersDTO.getDisplayOrder());

java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=testParametersDTO.getParameterNormalRangesDTOList();
java.util.List<ParameterNormalRanges> dsParameterNormalRangesList=new ArrayList<>();
for(ParameterNormalRangesDTO parameterNormalRangesDTO:parameterNormalRangesDTOList)
{
    
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
parameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
parameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
parameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
parameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
parameterNormalRanges.setAgeType(parameterNormalRangesDTO.getAgeType());
parameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
parameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
parameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
dsParameterNormalRangesList.add(parameterNormalRanges);
}
dstestParameters.setParameterNormalRangesList(dsParameterNormalRangesList);
testParametersDSList.add(dstestParameters);
}

addTestParametersList(testParametersDSList,testId);
TestMasterManager testMasterManager=new TestMasterManagerImpl();

TestMaster dstestMaster=new TestMasterImpl();
dstestMaster.setTestId(testId);
   dstestMaster.setGroupId(groupId);
   dstestMaster.setTestName(testName);
   dstestMaster.setPrintHeadingName(printHeadingName);
   dstestMaster.setShortName(shortName);
   dstestMaster.setMRP(mrp);
   dstestMaster.setCost(cost);
   dstestMaster.setMethod(method);
   dstestMaster.setComments(comments);

testIdWiseTestMasterMap.put(dstestMaster.getTestId(),dstestMaster);
testNameWiseTestMasterMap.put(dstestMaster.getTestName(),dstestMaster);
testMasterSet.add(dstestMaster);
listeners.forEach((listener)->{
    listener.onTestMasterAdded();
});
}catch(DAOException daoException)
        {
            daoException.printStackTrace();
            blException.setGenericException(daoException.getMessage());
            throw blException;
        }
        }
        
        public void updateTestMaster(TestMaster testMaster,List<TestParameters> testParametersListToAdd,List<TestParameters> testParametersList,List<TestParameters> testParametersListToDelete) throws BLException
        {
            BLException blException=new BLException();
            if(testMaster==null) 
            {
                blException.setGenericException("testMaster is null");
                throw blException;
            }
            int testId=testMaster.getTestId();
            int groupId=testMaster.getGroupId();
            String testName=testMaster.getTestName();
            String printHeadingName=testMaster.getPrintHeadingName();
            String shortName=testMaster.getShortName();
                                         
            BigDecimal mrp=testMaster.getMRP();
            BigDecimal cost=testMaster.getCost();
            String method=testMaster.getMethod();
            String comments=testMaster.getComments();

            if(testId<=0) blException.addException("testId","testId Required");
            if(groupId<=0) blException.addException("groupId","group id should not be negative or zero");
            if(testName==null) blException.addException("testName","testName is null");
            testName=testName.trim();
            if(testName.length()==0) blException.addException("testName","test Name required");
            if(printHeadingName==null)blException.addException("printHeadingName","print Heading name is null");
            printHeadingName=printHeadingName.trim();
            if(printHeadingName.length()==0) blException.addException("printHeadingName","Print heading name required");
            if(shortName!=null) shortName=shortName.trim();
            if(blException.hasExceptions()) throw  blException;
try
{
   TestMasterDTO testMasterDTO=new TestMasterDTOImpl();
   testMasterDTO.setTestId(testId);
   testMasterDTO.setGroupId(groupId);
   testMasterDTO.setTestName(testName);
   testMasterDTO.setPrintHeadingName(printHeadingName);
   testMasterDTO.setShortName(shortName);
   testMasterDTO.setMRP(mrp);
   testMasterDTO.setCost(cost);
   testMasterDTO.setMethod(method);
   testMasterDTO.setComments(comments);
   TestMasterDAO testMasterDAO=new TestMasterDAOImpl();
   java.util.List<TestParametersDTO> testParametersDTOList=new ArrayList<>();

   testParametersList.forEach((testParameters)->{
   TestParametersDTO testParametersDTO=new TestParametersDTOImpl();
    testParametersDTO.setParamId(testParameters.getParamId());
    testParametersDTO.setTestId(testParameters.getTestId());
    testParametersDTO.setParamName(testParameters.getParamName());
    testParametersDTO.setUnit(testParameters.getUnit());
    testParametersDTO.setDefaultValue(testParameters.getDefaultValue());
    testParametersDTO.setTestMethod(testParameters.getTestMethod());
    testParametersDTO.setTestNotes(testParameters.getTestNotes());
    testParametersDTO.setMachinesKeyword(testParameters.getMachinesKeyword());
    testParametersDTO.setIsWidal(testParameters.getIsWidal());
    testParametersDTO.setIsTitleBold(testParameters.getIsTitleBold());
    testParametersDTO.setIsUnderline(testParameters.getIsUnderline());
    testParametersDTO.setIsDlcFormula(testParameters.getIsDlcFormula());
    testParametersDTO.setDisplayOrder(testParameters.getDisplayOrder());
    
    

java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOListToUpdate=new ArrayList<>();
java.util.List<ParameterNormalRanges> parameterNormalRangesListToUpdate=testParameters.getParameterNormalRangesList();

for(ParameterNormalRanges parameterNormalRanges : parameterNormalRangesListToUpdate)
{
    ParameterNormalRangesDTO parameterNormalRangesDTO = new ParameterNormalRangesDTOImpl();
    parameterNormalRangesDTO.setRangeId(parameterNormalRanges.getRangeId());
    parameterNormalRangesDTO.setParamId(parameterNormalRanges.getParamId());
    parameterNormalRangesDTO.setGender(parameterNormalRanges.getGender());
    parameterNormalRangesDTO.setMinAge(parameterNormalRanges.getMinAge());
    parameterNormalRangesDTO.setMaxAge(parameterNormalRanges.getMaxAge());
    parameterNormalRangesDTO.setAgeType(parameterNormalRanges.getAgeType());
    parameterNormalRangesDTO.setNormalRange(parameterNormalRanges.getNormalRange());
    parameterNormalRangesDTO.setMinRange(parameterNormalRanges.getMinRange());
    parameterNormalRangesDTO.setMaxRange(parameterNormalRanges.getMaxRange());
          parameterNormalRangesDTOListToUpdate.add(parameterNormalRangesDTO);
}
testParametersDTO.setParameterNormalRangesDTOList(parameterNormalRangesDTOListToUpdate);    
    
    testParametersDTOList.add(testParametersDTO);
   });


java.util.List<TestParametersDTO> testParametersDTOListToDelete=new ArrayList<>();
   testParametersListToDelete.forEach((testParameters)->{
 TestParametersDTO testParametersDTO=new TestParametersDTOImpl();
    testParametersDTO.setParamId(testParameters.getParamId());
    testParametersDTO.setTestId(testParameters.getTestId());
    testParametersDTO.setParamName(testParameters.getParamName());
    testParametersDTO.setUnit(testParameters.getUnit());
    testParametersDTO.setDefaultValue(testParameters.getDefaultValue());
    testParametersDTO.setTestMethod(testParameters.getTestMethod());
    testParametersDTO.setTestNotes(testParameters.getTestNotes());
    testParametersDTO.setMachinesKeyword(testParameters.getMachinesKeyword());
    testParametersDTO.setIsWidal(testParameters.getIsWidal());
    testParametersDTO.setIsTitleBold(testParameters.getIsTitleBold());
    testParametersDTO.setIsUnderline(testParameters.getIsUnderline());
    testParametersDTO.setIsDlcFormula(testParameters.getIsDlcFormula());
    testParametersDTO.setDisplayOrder(testParameters.getDisplayOrder());





java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=new ArrayList<>();
java.util.List<ParameterNormalRanges> parameterNormalRangesListToDelete=testParameters.getParameterNormalRangesList();

for(ParameterNormalRanges parameterNormalRanges : parameterNormalRangesListToDelete)
{
    ParameterNormalRangesDTO parameterNormalRangesDTO = new ParameterNormalRangesDTOImpl();
    parameterNormalRangesDTO.setRangeId(parameterNormalRanges.getRangeId());
    parameterNormalRangesDTO.setParamId(parameterNormalRanges.getParamId());
    parameterNormalRangesDTO.setGender(parameterNormalRanges.getGender());
    parameterNormalRangesDTO.setMinAge(parameterNormalRanges.getMinAge());
    parameterNormalRangesDTO.setMaxAge(parameterNormalRanges.getMaxAge());
    parameterNormalRangesDTO.setAgeType(parameterNormalRanges.getAgeType());
    parameterNormalRangesDTO.setNormalRange(parameterNormalRanges.getNormalRange());
    parameterNormalRangesDTO.setMinRange(parameterNormalRanges.getMinRange());
    parameterNormalRangesDTO.setMaxRange(parameterNormalRanges.getMaxRange());
          parameterNormalRangesDTOList.add(parameterNormalRangesDTO);
}
testParametersDTO.setParameterNormalRangesDTOList(parameterNormalRangesDTOList);
  testParametersDTOListToDelete.add(testParametersDTO);

   });




java.util.List<TestParametersDTO> testParametersDTOListToAdd=new ArrayList<>();
   testParametersListToAdd.forEach((testParameters)->{
 TestParametersDTO testParametersDTO=new TestParametersDTOImpl();
    testParametersDTO.setParamId(testParameters.getParamId());
    testParametersDTO.setTestId(testParameters.getTestId());
    testParametersDTO.setParamName(testParameters.getParamName());
    testParametersDTO.setUnit(testParameters.getUnit());
    testParametersDTO.setDefaultValue(testParameters.getDefaultValue());
    testParametersDTO.setTestMethod(testParameters.getTestMethod());
    testParametersDTO.setTestNotes(testParameters.getTestNotes());
    testParametersDTO.setMachinesKeyword(testParameters.getMachinesKeyword());
    testParametersDTO.setIsWidal(testParameters.getIsWidal());
    testParametersDTO.setIsTitleBold(testParameters.getIsTitleBold());
    testParametersDTO.setIsUnderline(testParameters.getIsUnderline());
    testParametersDTO.setIsDlcFormula(testParameters.getIsDlcFormula());
    testParametersDTO.setDisplayOrder(testParameters.getDisplayOrder());

java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=new ArrayList<>();
java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();

for(ParameterNormalRanges parameterNormalRanges : parameterNormalRangesList)
{
    ParameterNormalRangesDTO parameterNormalRangesDTO = new ParameterNormalRangesDTOImpl();
    parameterNormalRangesDTO.setRangeId(parameterNormalRanges.getRangeId());
    parameterNormalRangesDTO.setParamId(parameterNormalRanges.getParamId());
    parameterNormalRangesDTO.setGender(parameterNormalRanges.getGender());
    parameterNormalRangesDTO.setMinAge(parameterNormalRanges.getMinAge());
    parameterNormalRangesDTO.setMaxAge(parameterNormalRanges.getMaxAge());
    parameterNormalRangesDTO.setAgeType(parameterNormalRanges.getAgeType());
    parameterNormalRangesDTO.setNormalRange(parameterNormalRanges.getNormalRange());
    parameterNormalRangesDTO.setMinRange(parameterNormalRanges.getMinRange());
    parameterNormalRangesDTO.setMaxRange(parameterNormalRanges.getMaxRange());
          parameterNormalRangesDTOList.add(parameterNormalRangesDTO);
}
testParametersDTO.setParameterNormalRangesDTOList(parameterNormalRangesDTOList);
testParametersDTOListToAdd.add(testParametersDTO);
});



testMasterDAO.updateAll(testMasterDTO,testParametersDTOListToAdd,testParametersDTOList,testParametersDTOListToDelete);






java.util.List<TestParameters> testParametersDSList=new ArrayList<>();
   testParametersDTOList.forEach((testParameters)->{
 TestParameters dsTestParameters=new TestParametersImpl();
    dsTestParameters.setParamId(testParameters.getParamId());
    dsTestParameters.setTestId(testParameters.getTestId());
    dsTestParameters.setParamName(testParameters.getParamName());
    dsTestParameters.setUnit(testParameters.getUnit());
    dsTestParameters.setDefaultValue(testParameters.getDefaultValue());
    dsTestParameters.setTestMethod(testParameters.getTestMethod());
    dsTestParameters.setTestNotes(testParameters.getTestNotes());
    dsTestParameters.setMachinesKeyword(testParameters.getMachinesKeyword());
    dsTestParameters.setIsWidal(testParameters.getIsWidal());
    dsTestParameters.setIsTitleBold(testParameters.getIsTitleBold());
    dsTestParameters.setIsUnderline(testParameters.getIsUnderline());
    dsTestParameters.setIsDlcFormula(testParameters.getIsDlcFormula());
    dsTestParameters.setDisplayOrder(testParameters.getDisplayOrder());
 
 


java.util.List<ParameterNormalRanges> dsParameterNormalRangesList=new ArrayList<>();
java.util.List<ParameterNormalRangesDTO> dsParameterNormalRangesDTOList=testParameters.getParameterNormalRangesDTOList();

for(ParameterNormalRangesDTO parameterNormalRangesDTO : dsParameterNormalRangesDTOList)
{
    ParameterNormalRanges dsParameterNormalRanges = new ParameterNormalRangesImpl();
    dsParameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
    dsParameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
    dsParameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
    dsParameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
    dsParameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
    dsParameterNormalRanges.setAgeType(parameterNormalRangesDTO.getAgeType());
    dsParameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
    dsParameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
    dsParameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
          dsParameterNormalRangesList.add(dsParameterNormalRanges);
}
dsTestParameters.setParameterNormalRangesList(dsParameterNormalRangesList);

    testParametersDSList.add(dsTestParameters);
 
 
 
   });


java.util.List<TestParameters> testParametersDSListToDelete=new ArrayList<>();
   testParametersDTOListToDelete.forEach((testParameters)->{
 TestParameters dsTestParameters=new TestParametersImpl();
    dsTestParameters.setParamId(testParameters.getParamId());
    dsTestParameters.setTestId(testParameters.getTestId());
    dsTestParameters.setParamName(testParameters.getParamName());
    dsTestParameters.setUnit(testParameters.getUnit());
    dsTestParameters.setDefaultValue(testParameters.getDefaultValue());
    dsTestParameters.setTestMethod(testParameters.getTestMethod());
    dsTestParameters.setTestNotes(testParameters.getTestNotes());
    dsTestParameters.setMachinesKeyword(testParameters.getMachinesKeyword());
    dsTestParameters.setIsWidal(testParameters.getIsWidal());
    dsTestParameters.setIsTitleBold(testParameters.getIsTitleBold());
    dsTestParameters.setIsUnderline(testParameters.getIsUnderline());
    dsTestParameters.setIsDlcFormula(testParameters.getIsDlcFormula());
    dsTestParameters.setDisplayOrder(testParameters.getDisplayOrder());
    


java.util.List<ParameterNormalRanges> dsParameterNormalRangesListToDelete=new ArrayList<>();
java.util.List<ParameterNormalRangesDTO> dsParameterNormalRangesDTOListToDelete=testParameters.getParameterNormalRangesDTOList();

for(ParameterNormalRangesDTO parameterNormalRangesDTO : dsParameterNormalRangesDTOListToDelete)
{
    ParameterNormalRanges dsParameterNormalRanges = new ParameterNormalRangesImpl();
    dsParameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
    dsParameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
    dsParameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
    dsParameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
    dsParameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
    dsParameterNormalRanges.setAgeType(parameterNormalRangesDTO.getAgeType());
    dsParameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
    dsParameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
    dsParameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
          dsParameterNormalRangesListToDelete.add(dsParameterNormalRanges);
}
dsTestParameters.setParameterNormalRangesList(dsParameterNormalRangesListToDelete);

 

    testParametersDSListToDelete.add(dsTestParameters);
   });




java.util.List<TestParameters> testParametersDSListToAdd=new ArrayList<>();
   testParametersDTOListToAdd.forEach((testParameters)->{
 TestParameters dsTestParameters=new TestParametersImpl();
    dsTestParameters.setParamId(testParameters.getParamId());
    dsTestParameters.setTestId(testParameters.getTestId());
    dsTestParameters.setParamName(testParameters.getParamName());
    dsTestParameters.setUnit(testParameters.getUnit());
    dsTestParameters.setDefaultValue(testParameters.getDefaultValue());
    dsTestParameters.setTestMethod(testParameters.getTestMethod());
    dsTestParameters.setTestNotes(testParameters.getTestNotes());
    dsTestParameters.setMachinesKeyword(testParameters.getMachinesKeyword());
    dsTestParameters.setIsWidal(testParameters.getIsWidal());
    dsTestParameters.setIsTitleBold(testParameters.getIsTitleBold());
    dsTestParameters.setIsUnderline(testParameters.getIsUnderline());
    dsTestParameters.setIsDlcFormula(testParameters.getIsDlcFormula());
    dsTestParameters.setDisplayOrder(testParameters.getDisplayOrder());
 
 java.util.List<ParameterNormalRanges> dsParameterNormalRangesListToAdd=new ArrayList<>();
java.util.List<ParameterNormalRangesDTO> dsParameterNormalRangesDTOListToAdd=testParameters.getParameterNormalRangesDTOList();

for(ParameterNormalRangesDTO parameterNormalRangesDTO : dsParameterNormalRangesDTOListToAdd)
{
    ParameterNormalRanges dsParameterNormalRanges = new ParameterNormalRangesImpl();
    dsParameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
    dsParameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
    dsParameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
    dsParameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
    dsParameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
    dsParameterNormalRanges.setAgeType(parameterNormalRangesDTO.getAgeType());
    dsParameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
    dsParameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
    dsParameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
          dsParameterNormalRangesListToAdd.add(dsParameterNormalRanges);
}
dsTestParameters.setParameterNormalRangesList(dsParameterNormalRangesListToAdd);

    testParametersDSListToAdd.add(dsTestParameters);

   });



testId=testMasterDTO.getTestId();
updateTestParametersList(testParametersDSList);
deleteTestParametersList(testParametersDSListToDelete,testId);
addTestParametersList(testParametersDSListToAdd);

TestMaster dstestMaster=new TestMasterImpl();
dstestMaster.setTestId(testId);
   dstestMaster.setGroupId(groupId);
   dstestMaster.setTestName(testName);
   dstestMaster.setPrintHeadingName(printHeadingName);
   dstestMaster.setShortName(shortName);
   dstestMaster.setMRP(mrp);
   dstestMaster.setCost(cost);
   dstestMaster.setMethod(method);
   dstestMaster.setComments(comments);

TestMaster testMasterToRemove=testIdWiseTestMasterMap.get(dstestMaster.getTestId());
testIdWiseTestMasterMap.remove(testMasterToRemove.getTestId());
testNameWiseTestMasterMap.remove(testMasterToRemove.getTestName());
testMasterSet.remove(testMasterToRemove);

testIdWiseTestMasterMap.put(dstestMaster.getTestId(),dstestMaster);
testNameWiseTestMasterMap.put(dstestMaster.getTestName(),dstestMaster);
testMasterSet.add(dstestMaster);

listeners.forEach((listener)->{
    listener.onTestMasterAdded();
});
}catch(DAOException daoException)
        {
            blException.setGenericException(daoException.getMessage());
            throw blException;
        }
        }

        public void deleteTestMaster(int testId) throws BLException
{           
            BLException blException=new BLException();
            if(testId<=0)
            {
            blException.setGenericException("testId Required");
            throw blException;
            }
try
{

    TestMasterDAO testMasterDAO=new TestMasterDAOImpl();
testMasterDAO.delete(testId);
TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
testParametersManager.deleteTestParametersByTestId(testId);
TestMaster testMasterToRemove=testIdWiseTestMasterMap.get(testId);
testIdWiseTestMasterMap.remove(testId);
testNameWiseTestMasterMap.remove(testMasterToRemove.getTestName());
testMasterSet.remove(testMasterToRemove);
listeners.forEach((listener)->{
    listener.onTestMasterAdded();
}); 
}catch(DAOException daoException)
        {
            blException.setGenericException(daoException.getMessage());
            throw blException;
        }
      }
        public TestMaster DSGetByTestId(int testId) throws BLException
        {
            BLException blException=new BLException();
            if(testId<=0)
            {
                blException.setGenericException("Invalid test Id :"+testId);
            throw blException;
            }
            try
            {
            if(this.testIdWiseTestMasterMap.containsKey(testId)==false)
            {
                blException.setGenericException("Test Id "+testId+" cannot exists");
                throw blException;
            }

    TestMaster dsTestMaster  = this.testIdWiseTestMasterMap.get(testId);
            TestMaster testMaster=new TestMasterImpl();
            testMaster.setTestId(dsTestMaster.getTestId());
            testMaster.setGroupId(dsTestMaster.getGroupId());
            testMaster.setTestName(dsTestMaster.getTestName());
            testMaster.setPrintHeadingName(dsTestMaster.getPrintHeadingName());
            testMaster.setShortName(dsTestMaster.getShortName());
            testMaster.setMRP(dsTestMaster.getMRP());
            testMaster.setCost(dsTestMaster.getCost());
            testMaster.setMethod(dsTestMaster.getMethod());
            testMaster.setComments(dsTestMaster.getComments());
    return testMaster;


            }catch(DAOException daoException)
            {
                blException.setGenericException(daoException.getMessage());
                throw blException;
            }
        }

        public List<TestMaster> DSGetAll() throws BLException
        {
        java.util.List<TestMaster> testMasterList=new ArrayList<>();
        TestMaster testMaster=null;
        for(TestMaster dsTestMaster:testMasterSet)
        {
            testMaster=new TestMasterImpl();
            testMaster.setTestId(dsTestMaster.getTestId());
            testMaster.setGroupId(dsTestMaster.getGroupId());
            testMaster.setTestName(dsTestMaster.getTestName());
            testMaster.setPrintHeadingName(dsTestMaster.getPrintHeadingName());
            testMaster.setShortName(dsTestMaster.getShortName());
            testMaster.setMRP(dsTestMaster.getMRP());
            testMaster.setCost(dsTestMaster.getCost());
            testMaster.setMethod(dsTestMaster.getMethod());
            testMaster.setComments(dsTestMaster.getComments());
            testMasterList.add(dsTestMaster);
        }
        return testMasterList;
        }

        public TestMaster  DSGetByTestName(String testName) throws BLException
        {
            TestMaster testMaster=new TestMasterImpl();
            if(!this.testNameWiseTestMasterMap.containsKey(testName))
            {
                BLException blException=new BLException();
                blException.setGenericException("Invalid test Name "+testName);
                throw blException;
            }
            TestMaster dsTestMaster=this.testNameWiseTestMasterMap.get(testName);
            testMaster.setTestId(dsTestMaster.getTestId());
            testMaster.setGroupId(dsTestMaster.getGroupId());
            testMaster.setTestName(dsTestMaster.getTestName());
            testMaster.setPrintHeadingName(dsTestMaster.getPrintHeadingName());
            testMaster.setShortName(dsTestMaster.getShortName());
            testMaster.setMRP(dsTestMaster.getMRP());
            testMaster.setCost(dsTestMaster.getCost());
            testMaster.setMethod(dsTestMaster.getMethod());
            testMaster.setComments(dsTestMaster.getComments());
         return testMaster;
         }
        public boolean DSTestNameExists(String testName) throws BLException
        {
            BLException blException=new BLException();
            blException.setGenericException("not yet implemented");
            throw blException;
        }
    public boolean DSTestIdExists(int testId) throws BLException
    {
            BLException blException=new BLException();
            blException.setGenericException("not yet implemented");
            throw blException;
        }
        private void deleteTestParametersList(List<TestParameters> testParametersList,int testId) throws BLException
        {
            for(TestParameters testParameters:testParametersList)
            {
                 TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
    testParametersManager.deleteTestParameters(testParameters.getParamId(),testId);
            }
        }
//helper methods for perform testParametersManager related operation
private void addTestParametersList(List<TestParameters> testParametersList,int testId) throws BLException
        {
            ParameterNormalRangesManager parameterNormalRangesManager=ParameterNormalRangesManagerImpl.getParameterNormalRangesManager();
               TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
            int index=0;
            for(TestParameters testParameters:testParametersList)
            {
                testParameters.setTestId(testId);
    testParameters.setDisplayOrder(++index);
 
    testParametersManager.addTestParameters(testParameters);


java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();
    for(ParameterNormalRanges parameterNormalRanges: parameterNormalRangesList)
{    
    parameterNormalRangesManager.addParameterNormalRanges(parameterNormalRanges);
      }
            }
        
    }
    private void deleteTestParametersList(List<TestParameters> testParametersListToDelete) throws BLException
    {
    for(TestParameters testParameters:testParametersListToDelete)
{
     TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
     testParametersManager.deleteTestParameters(testParameters.getParamId(),testParameters.getTestId());
        }
    }
    public void addTestParametersList(List<TestParameters> testParametersList) throws BLException
    {
        {
for(TestParameters testParameters:testParametersList)
{
     TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
     testParametersManager.addTestParameters(testParameters);


java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();
    for(ParameterNormalRanges parameterNormalRanges: parameterNormalRangesList)
{
    ParameterNormalRangesManager parameterNormalRangesManager=ParameterNormalRangesManagerImpl.getParameterNormalRangesManager();
    parameterNormalRangesManager.addParameterNormalRanges(parameterNormalRanges);
      }

        }
    }
    }

private void updateTestParametersList(List<TestParameters> testParametersList) throws BLException
        {
for(TestParameters testParameters:testParametersList)
{
     TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
     testParametersManager.updateTestParameters(testParameters);

        }
    }
    }