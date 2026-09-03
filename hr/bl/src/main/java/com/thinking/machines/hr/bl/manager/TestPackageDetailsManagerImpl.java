package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import java.util.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
public class TestPackageDetailsManagerImpl implements TestPackageDetailsManager
{
    private Map<Integer,TestPackageDetails> codeWiseTestPackageDetailsMap=null;
    private Map<Integer,java.util.List<TestPackageDetails>> packageCodeWiseTestPackageDetailsMap=null;
    private Map<Integer,TestPackageDetails> testMasterIdWiseTestPackageDetailsMap=null;
    private Set<TestPackageDetails> testPackageDetailsSet=null;
    private static TestPackageDetailsManager testPackageDetailsManager=null;
    private TestPackageDetailsManagerImpl() throws BLException
    {
        codeWiseTestPackageDetailsMap=new HashMap<>();
        packageCodeWiseTestPackageDetailsMap=new HashMap<>();
        testPackageDetailsSet=new TreeSet<>();
        testMasterIdWiseTestPackageDetailsMap=new HashMap<>();
        java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOList=new TestPackageDetailsDAOImpl().getAll();
        testPackageDetailsDTOList.forEach((testPackageDetailsDTO)->{
            TestPackageDetails testPackageDetails=new TestPackageDetailsImpl();
            testPackageDetails.setCode(testPackageDetailsDTO.getCode());
            testPackageDetails.setPackageCode(testPackageDetailsDTO.getPackageCode());
            testPackageDetails.setTestMasterId(testPackageDetailsDTO.getTestMasterId());
            java.util.List<TestPackageDetails> testPackageDetailsList=null;
            if(packageCodeWiseTestPackageDetailsMap.containsKey(testPackageDetails.getPackageCode()))
            {
                testPackageDetailsList=packageCodeWiseTestPackageDetailsMap.get(testPackageDetails.getPackageCode());
                testPackageDetailsList.add(testPackageDetails);
            }
            else
            {
                testPackageDetailsList=new ArrayList<>();
                testPackageDetailsList.add(testPackageDetails);
                packageCodeWiseTestPackageDetailsMap.put(testPackageDetails.getPackageCode(),testPackageDetailsList);
            }
            codeWiseTestPackageDetailsMap.put(testPackageDetails.getCode(),testPackageDetails);
            testPackageDetailsSet.add(testPackageDetails);
            testMasterIdWiseTestPackageDetailsMap.put(testPackageDetails.getTestMasterId(),testPackageDetails);
        });

    }
    public static TestPackageDetailsManager getTestPackageDetailsManager() throws BLException
    {
        if(testPackageDetailsManager==null) testPackageDetailsManager=new TestPackageDetailsManagerImpl();
        return testPackageDetailsManager;
    }
    public void addTestPackageDetails(TestPackageDetails testPackageDetails) throws BLException
    {
        BLException blException=new BLException();
        if(testPackageDetails==null)
        {
            blException.setGenericException("testPackageDetails is null");
            throw blException;
        }
       int code=testPackageDetails.getCode();
       int packageCode=testPackageDetails.getPackageCode();
       int testMasterId=testPackageDetails.getTestMasterId();
       if(code<=0) blException.addException("code","code is required");
       if(packageCode<=0) blException.addException("packageCode","package code is required");
       if(testMasterId<=0) blException.addException("testMasterId","Test master Id required");
       if(blException.hasExceptions()) throw blException;
    try
    {
     codeWiseTestPackageDetailsMap.put(code,testPackageDetails);
     java.util.List<TestPackageDetails> testPackageDetailsList=null;
     if(packageCodeWiseTestPackageDetailsMap.containsKey(packageCode)==false)
     {
testPackageDetailsList=new ArrayList<>();
testPackageDetailsList.add(testPackageDetails);
packageCodeWiseTestPackageDetailsMap.put(packageCode,testPackageDetailsList);
     }else
     {
        testPackageDetailsList=packageCodeWiseTestPackageDetailsMap.get(packageCode);
        testPackageDetailsList.add(testPackageDetails);
     }
     testPackageDetailsSet.add(testPackageDetails);
     testMasterIdWiseTestPackageDetailsMap.put(testMasterId,testPackageDetails);
    
    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }
    public void updateTestPackageDetails(TestPackageDetails testPackageDetails) throws BLException
    {
        BLException blException = new BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }

    public void deleteTestPackageDetails(int code) throws BLException
    {
        BLException blException=new BLException();
      if(code<=0)
      {
       blException.setGenericException("code is required");
      throw blException;
      }
    try
    {
TestPackageDetails testPackageDetailsToDelete=codeWiseTestPackageDetailsMap.get(code);
if(testPackageDetailsToDelete==null)
{
 blException.setGenericException("Invalid code "+code+" code doesn't exists");
throw blException;
}
codeWiseTestPackageDetailsMap.remove(testPackageDetailsToDelete);
java.util.List<TestPackageDetails> testPackageDetailsList=packageCodeWiseTestPackageDetailsMap.get(testPackageDetailsToDelete.getPackageCode());
if(testPackageDetailsList!=null) testPackageDetailsList.remove(testPackageDetailsToDelete);
if(testPackageDetailsList.size()==0)  packageCodeWiseTestPackageDetailsMap.remove(testPackageDetailsToDelete);
testPackageDetailsSet.remove(testPackageDetailsToDelete);
testMasterIdWiseTestPackageDetailsMap.remove(testPackageDetailsToDelete.getTestMasterId());
    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }
    
    // Naya aur zaroori method: Ek package ke saare tests ek sath delete karne ke liye
    public void deleteByPackageCode(int packageCode) throws BLException
    {
        BLException blException=new BLException();
      if(packageCode<=0)
      {
       blException.setGenericException("Package code is required");
      throw blException;
      }
    try
    {
        java.util.List<TestPackageDetails> testPackageDetailsList=packageCodeWiseTestPackageDetailsMap.get(packageCode);
if(testPackageDetailsList==null) 
{
    blException.setGenericException("Invalid code :"+packageCode+" code doesn't exists");
    throw blException;
}
        for(TestPackageDetails testPackageDetails : testPackageDetailsList)
        {
            codeWiseTestPackageDetailsMap.remove(testPackageDetails.getCode());
           testPackageDetailsSet.remove(testPackageDetails);
           testMasterIdWiseTestPackageDetailsMap.remove(testPackageDetails.getTestMasterId());            
        }
        packageCodeWiseTestPackageDetailsMap.remove(packageCode);
    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }
    
    public List<TestPackageDetails> DSGetAll() throws BLException
    {
List<TestPackageDetails> testPackageDetailsList=new ArrayList<>();
testPackageDetailsSet.forEach((testPackageDetails)->{
  TestPackageDetails dsTestPackageDetails=new TestPackageDetailsImpl();
  dsTestPackageDetails.setCode(testPackageDetails.getCode());
  dsTestPackageDetails.setPackageCode(testPackageDetails.getPackageCode());
  dsTestPackageDetails.setTestMasterId(testPackageDetails.getTestMasterId());
  testPackageDetailsList.add(dsTestPackageDetails);
});
return testPackageDetailsList;
}
    public TestPackageDetails DSGetByCode(int code) throws BLException
    {
        BLException blException = new BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }
    
    // Sabse important: Ek package ke andar kaun-kaun se tests hain, wo nikalne ke liye
    public List<TestPackageDetails> DSGetByPackageCode(int packageCode) throws BLException
{
    List<TestPackageDetails> testPackageDetailsList=new ArrayList<>();
    List<TestPackageDetails> dsTestPackageDetailsList=null;
    BLException blException=new BLException();
    if(packageCode<=0) return testPackageDetailsList;
    if(packageCodeWiseTestPackageDetailsMap.containsKey(packageCode)==false)return testPackageDetailsList;
    dsTestPackageDetailsList = packageCodeWiseTestPackageDetailsMap.get(packageCode);
    dsTestPackageDetailsList.forEach((dsTestPackage)->{
        TestPackageDetails testPackageDetails =new TestPackageDetailsImpl();
        testPackageDetails.setCode(dsTestPackage.getCode());
        testPackageDetails.setPackageCode(dsTestPackage.getPackageCode());
        testPackageDetails.setTestMasterId(dsTestPackage.getTestMasterId());
    testPackageDetailsList.add(testPackageDetails);
    });
return testPackageDetailsList;
    }
    }