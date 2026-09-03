package com.thinking.machines.hr.bl.manager;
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
public class TestParametersManagerImpl implements TestParametersManager
{
    private Map<Integer,TestParameters> paramIdWiseTestParametersMap=null;
    private Map<Integer,List<TestParameters>> testIdWiseTestParametersMap=null;
    private Map<String,TestParameters> paramNameWiseTestParametersMap=null;
    private Set<TestParameters> testParametersSet=null;
    private static TestParametersManager testParametersManager=null;

private TestParametersManagerImpl() throws BLException
{
    populateDataStructures();
}
public void populateDataStructures() throws BLException
{
        paramIdWiseTestParametersMap=new HashMap<>();
    testIdWiseTestParametersMap=new HashMap<>();
    paramNameWiseTestParametersMap=new HashMap<>();
    testParametersSet=new TreeSet<>();


    List<ParameterNormalRanges> normalRangesList=null;
         List<ParameterNormalRangesDTO> normalRangesDTOList=null;
TestParametersDAO testParametersDAO=new TestParametersDAOImpl();
java.util.List<TestParametersDTO> testParametersDTOList=testParametersDAO.getAll();
for(TestParametersDTO  testParametersDTO : testParametersDTOList)
{
java.util.List<TestParameters> testParametersList=null;
    TestParameters testParameters=new TestParametersImpl();
    testParameters.setParamId(testParametersDTO.getParamId());
    testParameters.setTestId(testParametersDTO.getTestId());
    testParameters.setParamName(testParametersDTO.getParamName());
    testParameters.setUnit(testParametersDTO.getUnit());
    testParameters.setDefaultValue(testParametersDTO.getDefaultValue());
    testParameters.setTestMethod(testParametersDTO.getTestMethod());
    testParameters.setTestNotes(testParametersDTO.getTestNotes());
    testParameters.setMachinesKeyword(testParametersDTO.getMachinesKeyword());
    testParameters.setIsWidal(testParametersDTO.getIsWidal());
    testParameters.setIsTitleBold(testParametersDTO.getIsTitleBold());
    testParameters.setIsUnderline(testParametersDTO.getIsUnderline());
    testParameters.setIsDlcFormula(testParametersDTO.getIsDlcFormula()); 
    testParameters.setDisplayOrder(testParametersDTO.getDisplayOrder());

normalRangesList=new ArrayList<>();
normalRangesDTOList=testParametersDTO.getParameterNormalRangesDTOList();
if(normalRangesDTOList==null) normalRangesDTOList=new ArrayList<>();
for(ParameterNormalRangesDTO parameterNormalRangesDTO : normalRangesDTOList)
{
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
    parameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
    parameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
    parameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
    parameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
    parameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
    parameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
    parameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
    normalRangesList.add(parameterNormalRanges);
}
testParameters.setParameterNormalRangesList(normalRangesList);

  if(testIdWiseTestParametersMap.containsKey(testParameters.getTestId())==false)
  {
 testParametersList=new ArrayList<>();
testParametersList.add(testParameters);
testIdWiseTestParametersMap.put(testParameters.getTestId(),testParametersList);
  }else
  {
    testParametersList=testIdWiseTestParametersMap.get(testParameters.getTestId());
    testParametersList.add(testParameters);
    testIdWiseTestParametersMap.put(testParameters.getTestId(),testParametersList);
  }
    
paramIdWiseTestParametersMap.put(testParameters.getParamId(),testParameters);
    paramNameWiseTestParametersMap.put(testParameters.getParamName(),testParameters);
    testParametersSet.add(testParameters);
}
}

public static TestParametersManager getTestParametersManager() throws BLException
{
    if(testParametersManager==null) testParametersManager=new TestParametersManagerImpl();
    return testParametersManager;
}

public void addTestParameters(TestParameters testParameters) throws BLException
{
    BLException blException=new BLException();
     if(testParameters==null) 
     {
        blException.setGenericException("test Parameters is null");
        throw blException;
     }   
     int paramId=testParameters.getParamId();
     int testId=testParameters.getTestId();
     String paramName= testParameters.getParamName();
     String unit=testParameters.getUnit();
     String defaultValue=testParameters.getDefaultValue();
    String testMethod=testParameters.getTestMethod();  
    String testNotes=testParameters.getTestNotes();
    String machinesKeyword=testParameters.getMachinesKeyword();
    boolean isWidal=testParameters.getIsWidal();
    boolean isTitleBold=testParameters.getIsTitleBold();
    boolean isUnderline=testParameters.getIsUnderline();
    boolean isDlcFormula = testParameters.getIsDlcFormula();
    int displayOrder=testParameters.getDisplayOrder();
    if(paramId<=0) blException.addException("paramId","Param Id is required");
    if(testId<=0) blException.addException("testId","test Id required");
    if(paramName==null) blException.addException("paramName","Param name is null");
    paramName=paramName.trim();
    if(paramName.length()==0) blException.addException("paramName","param Name required");
    if(unit!=null)
    {
        unit=unit.trim();
    }
    if(defaultValue!=null) defaultValue=defaultValue.trim();
    if(testMethod!=null) testMethod=testMethod.trim();
    if(testNotes!=null) testNotes=testNotes.trim();
    if(machinesKeyword!=null) machinesKeyword=machinesKeyword.trim();
if(blException.hasExceptions()) throw blException;

    try
    {

TestParameters dsTestParameters=new TestParametersImpl();
dsTestParameters.setParamId(paramId);
dsTestParameters.setTestId(testId);
dsTestParameters.setParamName(paramName);
dsTestParameters.setUnit(unit);
dsTestParameters.setDefaultValue(defaultValue);
dsTestParameters.setTestMethod(testMethod);
dsTestParameters.setTestNotes(testNotes);
dsTestParameters.setMachinesKeyword(machinesKeyword);
dsTestParameters.setIsWidal(isWidal);
dsTestParameters.setIsTitleBold(isTitleBold);
dsTestParameters.setIsUnderline(isUnderline);
dsTestParameters.setIsDlcFormula(isDlcFormula);
dsTestParameters.setDisplayOrder(displayOrder);




List<ParameterNormalRanges> normalRangesList=testParameters.getParameterNormalRangesList();
if(normalRangesList==null) normalRangesList=new ArrayList<>();
List<ParameterNormalRanges> dsNormalRangesList=new ArrayList<>();
for(ParameterNormalRanges parameterNormalRangesDTO : normalRangesList)    //note ye parameterNormalRangesDTO mene likha he na, wo dto ka object nahi he
{                                                                           // mene differentate krne ke liye likha he dto bs 
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
    parameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
    parameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
    parameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
    parameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
    parameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
    parameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
    parameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
    dsNormalRangesList.add(parameterNormalRanges);
}
dsTestParameters.setParameterNormalRangesList(dsNormalRangesList);



java.util.List<TestParameters> testParametersList=null;
if(testIdWiseTestParametersMap.containsKey(dsTestParameters.getTestId())==false)
  {
 testParametersList=new ArrayList<>();
testParametersList.add(dsTestParameters);
testIdWiseTestParametersMap.put(dsTestParameters.getTestId(),testParametersList);  
  }else
  {
    testParametersList=testIdWiseTestParametersMap.get(dsTestParameters.getTestId());
    testParametersList.add(dsTestParameters);
  }
paramIdWiseTestParametersMap.put(dsTestParameters.getParamId(),dsTestParameters);
paramNameWiseTestParametersMap.put(dsTestParameters.getParamName(),dsTestParameters);
testParametersSet.add(dsTestParameters);

java.util.List<ParameterNormalRanges> parameterNormalRangesList=testParameters.getParameterNormalRangesList();
ParameterNormalRangesManager parameterNormalRangesManager=ParameterNormalRangesManagerImpl.getParameterNormalRangesManager();

for(ParameterNormalRanges parameterNormalRanges :  parameterNormalRangesList)
{
parameterNormalRangesManager.addParameterNormalRanges(parameterNormalRanges);
}

}catch(DAOException daoException)
{   
    daoException.printStackTrace();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}
    public void updateTestParameters(TestParameters testParameters) throws BLException
    {
        BLException blException=new BLException();
     if(testParameters==null) 
     {
        blException.setGenericException("test Parameters is null");
        throw blException;
     }   
     int paramId=testParameters.getParamId();
     int testId=testParameters.getTestId();
     String paramName= testParameters.getParamName();
     String unit=testParameters.getUnit();
     String defaultValue=testParameters.getDefaultValue();
    String testMethod=testParameters.getTestMethod();  
    String testNotes=testParameters.getTestNotes();
    String machinesKeyword=testParameters.getMachinesKeyword();
    boolean isWidal=testParameters.getIsWidal();
    boolean isTitleBold=testParameters.getIsTitleBold();
    boolean isUnderline=testParameters.getIsUnderline();
    boolean isDlcFormula = testParameters.getIsDlcFormula();
    int displayOrder=testParameters.getDisplayOrder(); 
    if(paramId<=0) blException.addException("paramId","Param Id required");
    if(testId<=0) blException.addException("testId","test Id required");
    if(paramName==null) blException.addException("paramName","Param name is null");
    paramName=paramName.trim();
    if(paramName.length()==0) blException.addException("paramName","param Name required");
    if(unit!=null)
    {
        unit=unit.trim();
    }
    if(defaultValue!=null) defaultValue=defaultValue.trim();
    if(testMethod!=null) testMethod=testMethod.trim();
    if(testNotes!=null) testNotes=testNotes.trim();
    if(machinesKeyword!=null) machinesKeyword=machinesKeyword.trim();
if(blException.hasExceptions()) throw blException;

    try
    {

TestParameters dsTestParameters=new TestParametersImpl();
dsTestParameters.setParamId(paramId);
dsTestParameters.setTestId(testId);
dsTestParameters.setParamName(paramName);
dsTestParameters.setUnit(unit);
dsTestParameters.setDefaultValue(defaultValue);
dsTestParameters.setTestMethod(testMethod);
dsTestParameters.setTestNotes(testNotes);
dsTestParameters.setMachinesKeyword(machinesKeyword);
dsTestParameters.setIsWidal(isWidal);
dsTestParameters.setIsTitleBold(isTitleBold);
dsTestParameters.setIsUnderline(isUnderline);
dsTestParameters.setIsDlcFormula(isDlcFormula);
dsTestParameters.setDisplayOrder(displayOrder);




List<ParameterNormalRanges> normalRangesList=testParameters.getParameterNormalRangesList();
if(normalRangesList==null) normalRangesList=new ArrayList<>();
List<ParameterNormalRanges> dsNormalRangesList=new ArrayList<>();
for(ParameterNormalRanges parameterNormalRangesDTO : normalRangesList)    //note ye parameterNormalRangesDTO mene likha he na, wo dto ka object nahi he
{                                                                           // mene differentate krne ke liye likha he dto bs 
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
    parameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
    parameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
    parameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
    parameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
    parameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
    parameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
    parameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());
    dsNormalRangesList.add(parameterNormalRanges);
}
dsTestParameters.setParameterNormalRangesList(dsNormalRangesList);




TestParameters testParametersToRemove=paramIdWiseTestParametersMap.get(paramId);
java.util.List<TestParameters> testParametersList=null;
if(testIdWiseTestParametersMap.containsKey(dsTestParameters.getTestId())==false)
  {
 testParametersList=new ArrayList<>();
testParametersList.add(dsTestParameters);
testIdWiseTestParametersMap.put(dsTestParameters.getTestId(),testParametersList);
}
else
  {
    testParametersList=testIdWiseTestParametersMap.get(dsTestParameters.getTestId());
    testParametersList.remove(testParametersToRemove);
    testParametersList.add(dsTestParameters);
  }
    paramIdWiseTestParametersMap.remove(testParametersToRemove.getParamId());
    paramNameWiseTestParametersMap.remove(testParametersToRemove.getParamName());
    testParametersSet.remove(testParametersToRemove);

paramIdWiseTestParametersMap.put(dsTestParameters.getParamId(),dsTestParameters);
paramNameWiseTestParametersMap.put(dsTestParameters.getParamName(),dsTestParameters);
testParametersSet.add(dsTestParameters);

}catch(DAOException daoException)
{
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }
public void deleteTestParameters(int paramId,int testId) throws BLException
{
        BLException blException=new BLException();
 if(paramId<=0) blException.addException("paramId","Param Id required");
    if(testId<=0) blException.addException("testId","Test Id required");
if(blException.hasExceptions()) throw blException;
    try
    {
TestParameters testParametersToRemove=paramIdWiseTestParametersMap.get(paramId);
if(testIdWiseTestParametersMap.containsKey(testId))
  {
    java.util.List<TestParameters> testParametersList=testParametersList=testIdWiseTestParametersMap.get(testId);
        testParametersList.remove(testParametersToRemove);
    }
    paramIdWiseTestParametersMap.remove(testParametersToRemove.getParamId());
    paramNameWiseTestParametersMap.remove(testParametersToRemove.getParamName());
    testParametersSet.remove(testParametersToRemove);
}catch(DAOException daoException)
{
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}

    public void deleteTestParametersByTestId(int testId) throws BLException
    {

        BLException blException=new BLException();
    if(testId<=0) blException.addException("testId","Test Id required");
if(blException.hasExceptions()) throw blException;

try
    {
java.util.List<TestParameters> testParametersListToRemove=null;
// TestParameters testParametersToRemove=paramIdWiseTestParametersMap.get(paramId);
if(testIdWiseTestParametersMap.containsKey(testId))
  {
    testParametersListToRemove=testIdWiseTestParametersMap.get(testId);
        testIdWiseTestParametersMap.remove(testId);
    
    for(TestParameters testParameters:testParametersListToRemove)
    {
    paramIdWiseTestParametersMap.remove(testParameters.getParamId());
    paramNameWiseTestParametersMap.remove(testParameters.getParamName());
    testParametersSet.remove(testParameters);
    }
  }
}catch(DAOException daoException)
{
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }

   public TestParameters getByParamId(int paramId) throws BLException
   {
    BLException blException=new BLException();
    if(paramId<=0) 
    {
        blException.setGenericException("Invalid param Id "+paramId);
        throw blException;
    }
         if(!paramIdWiseTestParametersMap.containsKey(paramId)) 
         {
         blException.setGenericException("Parameter Id cannot exists "+paramId);
         throw blException;
         }
TestParameters testParameters=paramIdWiseTestParametersMap.get(paramId);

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
     





List<ParameterNormalRanges> normalRangesList=new ArrayList<>();
List<ParameterNormalRanges> dsNormalRangesList=testParameters.getParameterNormalRangesList();
for(ParameterNormalRanges dsParameterNormalRanges : dsNormalRangesList)
{
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(dsParameterNormalRanges.getRangeId());
    parameterNormalRanges.setParamId(dsParameterNormalRanges.getParamId());
    parameterNormalRanges.setGender(dsParameterNormalRanges.getGender());
    parameterNormalRanges.setMinAge(dsParameterNormalRanges.getMinAge());
    parameterNormalRanges.setMaxAge(dsParameterNormalRanges.getMaxAge());
    parameterNormalRanges.setNormalRange(dsParameterNormalRanges.getNormalRange());
    parameterNormalRanges.setMinRange(dsParameterNormalRanges.getMinRange());
    parameterNormalRanges.setMaxRange(dsParameterNormalRanges.getMaxRange());
    normalRangesList.add(dsParameterNormalRanges);
}
dsTestParameters.setParameterNormalRangesList(normalRangesList);




         return dsTestParameters;
    }
    public TestParameters getByParamName(String paramName) throws BLException
    {
        BLException blException=new  BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }
   public List<TestParameters> DSGetAll() throws BLException
   {
java.util.List<TestParameters> testParametersList=new ArrayList<>();
java.util.List<ParameterNormalRanges> normalRangesList=null;
java.util.List<ParameterNormalRanges> dsNormalRangesList=null;
    for(TestParameters  dsTestParameters : testParametersSet )
   {
    TestParameters testParameters=new TestParametersImpl();
    testParameters.setParamId(dsTestParameters.getParamId());
    testParameters.setTestId(dsTestParameters.getTestId());
    testParameters.setParamName(dsTestParameters.getParamName());
    testParameters.setUnit(dsTestParameters.getUnit());
    testParameters.setDefaultValue(dsTestParameters.getDefaultValue());
    testParameters.setTestMethod(dsTestParameters.getTestMethod());
    testParameters.setTestNotes(dsTestParameters.getTestNotes());
    testParameters.setMachinesKeyword(dsTestParameters.getMachinesKeyword());
    testParameters.setIsWidal(dsTestParameters.getIsWidal());
    testParameters.setIsTitleBold(dsTestParameters.getIsTitleBold());
    testParameters.setIsUnderline(dsTestParameters.getIsUnderline());
    testParameters.setIsDlcFormula(dsTestParameters.getIsDlcFormula()); 
    testParameters.setDisplayOrder(dsTestParameters.getDisplayOrder());

normalRangesList=new ArrayList<>();
dsNormalRangesList=dsTestParameters.getParameterNormalRangesList();
for(ParameterNormalRanges dsParameterNormalRanges : dsNormalRangesList)
{
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(dsParameterNormalRanges.getRangeId());
    parameterNormalRanges.setParamId(dsParameterNormalRanges.getParamId());
    parameterNormalRanges.setGender(dsParameterNormalRanges.getGender());
    parameterNormalRanges.setMinAge(dsParameterNormalRanges.getMinAge());
    parameterNormalRanges.setMaxAge(dsParameterNormalRanges.getMaxAge());
    parameterNormalRanges.setNormalRange(dsParameterNormalRanges.getNormalRange());
    parameterNormalRanges.setMinRange(dsParameterNormalRanges.getMinRange());
    parameterNormalRanges.setMaxRange(dsParameterNormalRanges.getMaxRange());
    normalRangesList.add(dsParameterNormalRanges);
}
testParameters.setParameterNormalRangesList(normalRangesList);
testParametersList.add(testParameters);
    }

return testParametersList;
    }
     public List<TestParameters> DSGetByTestId(int testId) throws BLException
   {
java.util.List<TestParameters> testParametersList=new ArrayList<>();
java.util.List<ParameterNormalRanges> normalRangesList=null;
java.util.List<ParameterNormalRanges> dsNormalRangesList=null;
java.util.List<TestParameters> dsTestParametersList=testIdWiseTestParametersMap.get(testId);
    for(TestParameters  dsTestParameters : dsTestParametersList)
   {
    TestParameters testParameters=new TestParametersImpl();
    testParameters.setParamId(dsTestParameters.getParamId());
    testParameters.setTestId(dsTestParameters.getTestId());
    testParameters.setParamName(dsTestParameters.getParamName());
    testParameters.setUnit(dsTestParameters.getUnit());
    testParameters.setDefaultValue(dsTestParameters.getDefaultValue());
    testParameters.setTestMethod(dsTestParameters.getTestMethod());
    testParameters.setTestNotes(dsTestParameters.getTestNotes());
    testParameters.setMachinesKeyword(dsTestParameters.getMachinesKeyword());
    testParameters.setIsWidal(dsTestParameters.getIsWidal());
    testParameters.setIsTitleBold(dsTestParameters.getIsTitleBold());
    testParameters.setIsUnderline(dsTestParameters.getIsUnderline());
    testParameters.setIsDlcFormula(dsTestParameters.getIsDlcFormula()); 
    testParameters.setDisplayOrder(dsTestParameters.getDisplayOrder());

normalRangesList=new ArrayList<>();
dsNormalRangesList=dsTestParameters.getParameterNormalRangesList();
for(ParameterNormalRanges dsParameterNormalRanges : dsNormalRangesList)
{
    ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
    parameterNormalRanges.setRangeId(dsParameterNormalRanges.getRangeId());
    parameterNormalRanges.setParamId(dsParameterNormalRanges.getParamId());
    parameterNormalRanges.setGender(dsParameterNormalRanges.getGender());
    parameterNormalRanges.setMinAge(dsParameterNormalRanges.getMinAge());
    parameterNormalRanges.setMaxAge(dsParameterNormalRanges.getMaxAge());
    parameterNormalRanges.setNormalRange(dsParameterNormalRanges.getNormalRange());
    parameterNormalRanges.setMinRange(dsParameterNormalRanges.getMinRange());
    parameterNormalRanges.setMaxRange(dsParameterNormalRanges.getMaxRange());
    normalRangesList.add(dsParameterNormalRanges);
}
testParameters.setParameterNormalRangesList(normalRangesList);
testParametersList.add(testParameters);
    }

return testParametersList;
    }
    
       public boolean DSParamIdExists(int paramId) throws BLException
    {
        BLException blException=new  BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }

       public boolean DSParamNameExists(String paramName) throws BLException
{
        BLException blException=new  BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }
    public boolean DSTestIdExists(int testId) throws BLException
{
        BLException blException=new  BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }
    }