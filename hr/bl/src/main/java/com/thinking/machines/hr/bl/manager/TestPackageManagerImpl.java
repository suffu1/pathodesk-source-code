package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
       
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.math.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

public class  TestPackageManagerImpl implements TestPackageManager
{
    private Map<Integer,TestPackage> codeWiseTestPackageMap=null;
    private Map<String,TestPackage> titleWiseTestPackageMap=null;
    private Set<TestPackage> testPackageSet=null;
    private static TestPackageManager testPackageManager;
    private java.util.List<TestPackageUpdateListener> listeners;
    private TestPackageManagerImpl() throws BLException
    {
        listeners=new LinkedList<>();
        codeWiseTestPackageMap=new HashMap<>();
        titleWiseTestPackageMap=new HashMap<>();
       testPackageSet=new TreeSet<>();
        TestPackageDAO testPackageDAO=new TestPackageDAOImpl();
        java.util.List<TestPackageDTO> testPackageList=testPackageDAO.getAll();
        testPackageList.forEach((testPackageDTO)->{
            TestPackage testPackage=new TestPackageImpl();
            testPackage.setCode(testPackageDTO.getCode());
            testPackage.setTitle(testPackageDTO.getTitle());
            testPackage.setPackageRate(testPackageDTO.getPackageRate());
            testPackage.setIsActive(testPackageDTO.getIsActive());

codeWiseTestPackageMap.put(testPackage.getCode(),testPackage);
titleWiseTestPackageMap.put(testPackage.getTitle(),testPackage);
            testPackageSet.add(testPackage);
        });
    }
    public static TestPackageManager getTestPackageManager()  throws BLException
 {
           if(testPackageManager==null) testPackageManager=new TestPackageManagerImpl();
        return testPackageManager;
    }
    public void addTestPackageUpdateListener(TestPackageUpdateListener listener)
    {
        listeners.add(listener);
    }
    public void addPackage(TestPackage testPackage,java.util.List<TestPackageDetails> testPackageDetailsList) throws BLException
    {
        BLException blException=new BLException();
    if(testPackage==null)
    {
     blException.setGenericException("Test Package is null");
    throw blException;
    }
    int code=testPackage.getCode();
    String title=testPackage.getTitle();
   BigDecimal packageRate=testPackage.getPackageRate();
    boolean isActive=testPackage.getIsActive();
    if(code!=0) blException.addException("code","code should be zero");
    if(title==null) blException.addException("title","Title is null");
    title=title.trim();
    if(title.length()==0) blException.addException("title","Title required");
    if(packageRate==null) packageRate=new BigDecimal("0.00");
try
{
    TestPackageDTO testPackageDTO=new TestPackageDTOImpl();
    testPackageDTO.setTitle(title);
    testPackageDTO.setPackageRate(packageRate);
    testPackageDTO.setIsActive(isActive);

    TestPackageDAO testPackageDAO=new TestPackageDAOImpl();
    java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOList=new ArrayList<>();
    for(TestPackageDetails testPackageDetails : testPackageDetailsList)
    {
    TestPackageDetailsDTO    testPackageDetailsDTO=new TestPackageDetailsDTOImpl(); 
        testPackageDetailsDTO.setPackageCode(testPackageDetails.getPackageCode());
        testPackageDetailsDTO.setTestMasterId(testPackageDetails.getTestMasterId());
        testPackageDetailsDTOList.add(testPackageDetailsDTO);
    }
    testPackageDAO.addAll(testPackageDTO,testPackageDetailsDTOList);
    code=testPackageDTO.getCode();

    TestPackage dsTestPackage=new TestPackageImpl();
    dsTestPackage.setCode(code);
    dsTestPackage.setTitle(title);
    dsTestPackage.setPackageRate(packageRate);
    dsTestPackage.setIsActive(isActive);
// note aapko is loop ka kam dao me krna chahiye, or waha pr setAutoCommit(false) connection.rollBack or connectin.commit ka kam krna hoga
// isliye aapko bs yaha pr dao.updateAll(yaha testPackage, yaha testPackageDetails list hogi)
// than aap usko testPackage details ke business lyaer me bhej dena waha pr sb data structure me rakha jaya, 
// ab so jao ake ye kam krna he inshalalh
TestPackageDetailsManager testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
TestPackageDetails dsTestPackageDetails;
for(TestPackageDetailsDTO testPackageDetailsDTO : testPackageDetailsDTOList)  
{
dsTestPackageDetails=new TestPackageDetailsImpl();
dsTestPackageDetails.setCode(testPackageDetailsDTO.getCode());
dsTestPackageDetails.setPackageCode(code);
dsTestPackageDetails.setTestMasterId(testPackageDetailsDTO.getTestMasterId());
testPackageDetailsManager.addTestPackageDetails(dsTestPackageDetails);
}

        codeWiseTestPackageMap.put(dsTestPackage.getCode(),dsTestPackage);
        titleWiseTestPackageMap.put(dsTestPackage.getTitle(),dsTestPackage);
        testPackageSet.add(dsTestPackage);

        listeners.forEach((listener)->{
            listener.onPackageUpdated();
        });
        
}catch(DAOException daoException)
{
    blException.setGenericException(daoException.getMessage());
    throw blException;
}
}
    public void updatePackage(TestPackage testPackage,java.util.List<TestPackageDetails> testPackageDetailsListToAdd,java.util.List<TestPackageDetails> testPackageDetailsListToDelete) throws BLException
    {
    BLException blException=new BLException();
    if(testPackage==null)
    {
     blException.setGenericException("Test Package is null");
    throw blException;
    }
    int code=testPackage.getCode();
    String title=testPackage.getTitle();
   BigDecimal packageRate=testPackage.getPackageRate();
    boolean isActive=testPackage.getIsActive();
    if(code<=0) blException.addException("code","code required");
    if(title==null) blException.addException("title","Title is null");
    title=title.trim();
    if(title.length()==0) blException.addException("title","Title required");
    if(packageRate==null) packageRate=new BigDecimal("0.00");
try
{
    TestPackageDTO testPackageDTO=new TestPackageDTOImpl();
    testPackageDTO.setCode(code);
    testPackageDTO.setTitle(title);
    testPackageDTO.setPackageRate(packageRate);
    testPackageDTO.setIsActive(isActive);

    TestPackageDAO testPackageDAO=new TestPackageDAOImpl();
    java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOListToAdd=new ArrayList<>();
    for(TestPackageDetails testPackageDetails : testPackageDetailsListToAdd)
    {
    TestPackageDetailsDTO testPackageDetailsDTO=new TestPackageDetailsDTOImpl(); 
        testPackageDetailsDTO.setPackageCode(testPackageDetails.getPackageCode());
        testPackageDetailsDTO.setTestMasterId(testPackageDetails.getTestMasterId());
        testPackageDetailsDTOListToAdd.add(testPackageDetailsDTO);
    }
    
    java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOListToDelete=new ArrayList<>();
    
for(TestPackageDetails testPackageDetails : testPackageDetailsListToDelete)
    {
    TestPackageDetailsDTO testPackageDetailsDTO=new TestPackageDetailsDTOImpl(); 
        testPackageDetailsDTO.setPackageCode(testPackageDetails.getPackageCode());
        testPackageDetailsDTO.setTestMasterId(testPackageDetails.getTestMasterId());
        testPackageDetailsDTOListToDelete.add(testPackageDetailsDTO);
    }
    testPackageDAO.updateAll(testPackageDTO,testPackageDetailsDTOListToAdd,testPackageDetailsDTOListToDelete);

    code=testPackageDTO.getCode();
    TestPackage dsTestPackage=new TestPackageImpl();
    dsTestPackage.setCode(code);
    dsTestPackage.setTitle(title);
    dsTestPackage.setPackageRate(packageRate);
    dsTestPackage.setIsActive(isActive);
TestPackageDetailsManager testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();
TestPackageDetails dsTestPackageDetails;
for(TestPackageDetailsDTO testPackageDetailsDTO : testPackageDetailsDTOListToDelete)  
{
testPackageDetailsManager.deleteTestPackageDetails(testPackageDetailsDTO.getCode());
}

for(TestPackageDetailsDTO testPackageDetailsDTO : testPackageDetailsDTOListToAdd)  
{
dsTestPackageDetails=new TestPackageDetailsImpl();
dsTestPackageDetails.setCode(testPackageDetailsDTO.getCode());
dsTestPackageDetails.setPackageCode(code);
dsTestPackageDetails.setTestMasterId(testPackageDetailsDTO.getTestMasterId());
testPackageDetailsManager.addTestPackageDetails(dsTestPackageDetails);
}


TestPackage testPackageToRemove=codeWiseTestPackageMap.get(dsTestPackage.getCode());


        codeWiseTestPackageMap.remove(testPackageToRemove.getCode());
        titleWiseTestPackageMap.remove(testPackageToRemove.getTitle());
        testPackageSet.remove(testPackageToRemove);


        codeWiseTestPackageMap.put(dsTestPackage.getCode(),dsTestPackage);
        titleWiseTestPackageMap.put(dsTestPackage.getTitle(),dsTestPackage);
        testPackageSet.add(dsTestPackage);

        listeners.forEach((listener)->{
            listener.onPackageUpdated();
        });

}catch(DAOException daoException)
{
    System.out.println(daoException.getMessage());
    daoException.printStackTrace();

    blException.setGenericException(daoException.getMessage());
    throw blException;
}
}
public void softDeletePackage(int code) throws BLException
{
BLException blException=new BLException();
if(code<=0)
{
    blException.setGenericException("Invalid code "+code);
    throw blException;
}
try
{
    TestPackageDAO testPackageDAO=new TestPackageDAOImpl();
    testPackageDAO.softDelete(code);


        listeners.forEach((listener)->{
            listener.onPackageUpdated();
        });
}catch(DAOException daoException)
{
    blException.setGenericException(daoException.getMessage());
    throw blException;
}
}
public void deletePackage(int code) throws BLException
{
   BLException blException=new BLException();
  if(code<=0)
  {
    blException.setGenericException("Invalid code "+code);
    throw blException;
    }
  try
  {
TestPackageDAO testPackageDAO=new TestPackageDAOImpl();
testPackageDAO.deleteAll(code);
TestPackageDetailsManager testPackageDetailsManager=TestPackageDetailsManagerImpl.getTestPackageDetailsManager();

TestPackage testPackageToDelete=codeWiseTestPackageMap.get(code);
if(testPackageToDelete==null)
{
    blException.setGenericException("Invalid code :"+code);
    throw blException;
}
testPackageDetailsManager.deleteByPackageCode(code);
codeWiseTestPackageMap.remove(code);
titleWiseTestPackageMap.remove(testPackageToDelete.getTitle());
testPackageSet.remove(testPackageToDelete);
  }catch(DAOException daoException)
  {
    blException.setGenericException(daoException.getMessage());
    throw blException;
  }
        }

    public List<TestPackage> DSGetAll() throws BLException
        {
           java.util.List<TestPackage> testPackageList=new ArrayList<>();
           try
           {
                this.testPackageSet.forEach((dsTestPackage)->{
                TestPackage testPackage=new TestPackageImpl();
                testPackage.setCode(dsTestPackage.getCode()); 
                testPackage.setTitle(dsTestPackage.getTitle());
                testPackage.setPackageRate(dsTestPackage.getPackageRate());
                testPackage.setIsActive(dsTestPackage.getIsActive());
                testPackageList.add(testPackage);
            });
            return testPackageList;
           }catch(DAOException daoException)
           {
            BLException blException=new BLException();
            blException.setGenericException(daoException.getMessage());
            throw blException;
           }
         }
    public TestPackage DSGetByCode(int code) throws BLException
        {
           TestPackage dsTestPackage=codeWiseTestPackageMap.get(code);
           System.out.println(code);
           if(dsTestPackage==null) return null; 
           try
           {
                TestPackage testPackage=new TestPackageImpl();
                testPackage.setCode(dsTestPackage.getCode()); 
                testPackage.setTitle(dsTestPackage.getTitle());
                testPackage.setPackageRate(dsTestPackage.getPackageRate());
                testPackage.setIsActive(dsTestPackage.getIsActive());

            
            return testPackage;
           }catch(DAOException daoException)
           {
            BLException blException=new BLException();
            blException.setGenericException(daoException.getMessage());
            throw blException;
           }
    }
   public TestPackage DSGetByTitle(String title) throws BLException
    {
        BLException blException=new BLException();
        blException.setGenericException("Not yet Implemented");
        throw blException;
    }

    public boolean codeExists(int code) throws BLException
    {
        BLException blException=new BLException();
        blException.setGenericException("Not yet Implemented");
        throw blException;
    }
    public boolean titleExists(String title) throws BLException
    {
        BLException blException=new BLException();
        blException.setGenericException("Not yet Implemented");
        throw blException;
    }
}