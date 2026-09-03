package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public class PatientTestDetailsManagerImpl implements PatientTestDetailsManager
{
    private Map<Integer,PatientTestDetails> idWisePatientTestDetailsMap=null;
    private Map<Integer,List<PatientTestDetails>> labNoWisePatientTestDetailsMap=null;
    private Map<Integer,List<PatientTestDetails>> testIdWisePatientTestDetailsMap=null;
    private Set<PatientTestDetails> patientTestDetailsSet=null;
    private static PatientTestDetailsManager patientTestDetailsManager=null;
private PatientTestDetailsManagerImpl() throws BLException
{
    idWisePatientTestDetailsMap=new HashMap<>();
    labNoWisePatientTestDetailsMap=new HashMap<>();
    testIdWisePatientTestDetailsMap=new HashMap<>();
    patientTestDetailsSet=new TreeSet<>();
    try
    {
        PatientTestDetailsDAO patientTestDetailsDAO=new PatientTestDetailsDAOImpl();
        List<PatientTestDetailsDTO> patientTestDetailsDTOList=patientTestDetailsDAO.getAll();
     for(PatientTestDetailsDTO patientTestDetailsDTO:patientTestDetailsDTOList)
     {
        PatientTestDetails dsPatientTestDetails=new PatientTestDetailsImpl();
        dsPatientTestDetails.setId(patientTestDetailsDTO.getId());
        dsPatientTestDetails.setLabNo(patientTestDetailsDTO.getLabNo());
        dsPatientTestDetails.setTestId(patientTestDetailsDTO.getTestId());
        dsPatientTestDetails.setTestType(patientTestDetailsDTO.getTestType());
        dsPatientTestDetails.setRate(patientTestDetailsDTO.getRate());
        patientTestDetailsSet.add(dsPatientTestDetails);
        idWisePatientTestDetailsMap.put(dsPatientTestDetails.getId(),dsPatientTestDetails);
        List<PatientTestDetails> patientTestDetailsList=null;
        if(labNoWisePatientTestDetailsMap.containsKey(dsPatientTestDetails.getLabNo()))
        {
            patientTestDetailsList=labNoWisePatientTestDetailsMap.get(dsPatientTestDetails.getLabNo());
           patientTestDetailsList.add(dsPatientTestDetails);
        }
        else
     {
        patientTestDetailsList=new ArrayList<>();
        patientTestDetailsList.add(dsPatientTestDetails);
        labNoWisePatientTestDetailsMap.put(dsPatientTestDetails.getLabNo(),patientTestDetailsList);
     }
     if(testIdWisePatientTestDetailsMap.containsKey(dsPatientTestDetails.getTestId()))
     {
        patientTestDetailsList=testIdWisePatientTestDetailsMap.get(dsPatientTestDetails.getTestId());
        patientTestDetailsList.add(dsPatientTestDetails);
     }
     else
     {
        patientTestDetailsList=new ArrayList<>();
        patientTestDetailsList.add(dsPatientTestDetails);
        testIdWisePatientTestDetailsMap.put(dsPatientTestDetails.getTestId(),patientTestDetailsList);
     }
     }
    }catch(DAOException daoException)
    {
        daoException.printStackTrace();
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}
public static PatientTestDetailsManager getPatientTestDetailsManager()throws BLException
{
    if(patientTestDetailsManager==null) patientTestDetailsManager=new PatientTestDetailsManagerImpl();
    return patientTestDetailsManager;
}
public void addPatientTestDetails(PatientTestDetails patientTestDetails) throws BLException
{
    BLException blException=new BLException();
   if(patientTestDetails==null) 
   {
    blException.setGenericException("patient Test Details is null");
    throw blException;
   }
   PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
   int id=patientTestDetails.getId();
   int labNo=patientTestDetails.getLabNo();
   int testId=patientTestDetails.getTestId();
   TEST_TYPE testType=patientTestDetails.getTestType();
   BigDecimal rate=patientTestDetails.getRate();
   if(labNo<=0) blException.addException("labNo","Invalid lab No, negative or zero");
   if(! patientEntryDAO.labNoExists(labNo)) blException.addException("labNo","lab No cannot exists");
   if(testId<=0) blException.addException("testId","Invalid test id, negative or zero");

   if(!new TestMasterDAOImpl().testIdExists(testId)) blException.addException("testId","Test Id cannot Exists");
   if(testType==null) testType=TEST_TYPE.SINGLE_TEST;
  if(rate.signum()==-1) blException.addException("rate","Rate cannot be negative");
 try
 {
    PatientTestDetails dsPatientTestDetails=new PatientTestDetailsImpl();
    dsPatientTestDetails.setId(id);
    dsPatientTestDetails.setLabNo(labNo);
    dsPatientTestDetails.setTestId(testId);
    dsPatientTestDetails.setTestType(testType);
    dsPatientTestDetails.setRate(rate);
    patientTestDetailsSet.add(dsPatientTestDetails);
        idWisePatientTestDetailsMap.put(dsPatientTestDetails.getId(),dsPatientTestDetails);
      
  List<PatientTestDetails> patientTestDetailsList=null;
        if(labNoWisePatientTestDetailsMap.containsKey(dsPatientTestDetails.getLabNo()))
        {
            patientTestDetailsList=labNoWisePatientTestDetailsMap.get(dsPatientTestDetails.getLabNo());
           if(patientTestDetailsList.contains(dsPatientTestDetails)==false)patientTestDetailsList.add(dsPatientTestDetails);;
        }
        else
     {
        patientTestDetailsList=new ArrayList<>();
        patientTestDetailsList.add(dsPatientTestDetails);
        labNoWisePatientTestDetailsMap.put(dsPatientTestDetails.getLabNo(),patientTestDetailsList);
     }

 }catch(Exception exception)
 {
    blException.setGenericException(exception.getMessage());
    throw blException;
}
}
public void updatePatientTestDetails(PatientTestDetails PatientTestDetails) throws BLException
{

}
public void deleteByLabNoAndTestId(int labNo,int testId) throws BLException
{
    if(labNo<=0) throw new DAOException("Invalid lab No :"+labNo);
    if(testId<=0) throw new DAOException("Invalid test id :"+testId);

List<PatientTestDetails> patientTestDetailsListToDelete=testIdWisePatientTestDetailsMap.get(testId);
List<PatientTestDetails> patientTestDetailsListToDeleteFromLabNo=null;
PatientTestDetails patientTestDetailsToDelete=null;
for(PatientTestDetails patientTestDetails : patientTestDetailsListToDelete)
{
    idWisePatientTestDetailsMap.remove(patientTestDetails.getId());
    patientTestDetailsListToDeleteFromLabNo=labNoWisePatientTestDetailsMap.get(patientTestDetails.getLabNo());
   for(int i=0;i<patientTestDetailsListToDeleteFromLabNo.size();i++)
   {
    patientTestDetailsToDelete=patientTestDetailsListToDeleteFromLabNo.get(i);
    if(patientTestDetailsToDelete.getTestId()==testId) patientTestDetailsListToDeleteFromLabNo.remove(patientTestDetailsToDelete);
    i--;
   }
   patientTestDetailsSet.remove(patientTestDetails);
}
testIdWisePatientTestDetailsMap.remove(testId);
}


public List<PatientTestDetails> DSGetAll() throws BLException
{
List<PatientTestDetails> patientTestDetailsList=new LinkedList<>();
try
{
    PatientTestDetails patientTestDetails=null;
 for(PatientTestDetails dsPatientTestDetails:patientTestDetailsSet)
 {
patientTestDetails=new PatientTestDetailsImpl();
patientTestDetails.setId(dsPatientTestDetails.getId());
patientTestDetails.setLabNo(dsPatientTestDetails.getLabNo());
patientTestDetails.setTestId(dsPatientTestDetails.getTestId());
patientTestDetails.setTestType(dsPatientTestDetails.getTestType());
patientTestDetails.setRate(dsPatientTestDetails.getRate());
patientTestDetailsList.add(patientTestDetails);
 }
 return patientTestDetailsList;
}catch(DAOException daoException)
{
    daoException.printStackTrace();
 BLException blException=new BLException();
 blException.setGenericException(daoException.getMessage());
 throw blException;
}
}

public PatientTestDetails getById(int id) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("Not Yet Implemented");
    throw blException;
}
public java.util.List<PatientTestDetails> DSGetByLabNo(int labNo) throws BLException
{
List<PatientTestDetails> patientTestDetailsList=new LinkedList<>();
try
{
    List<PatientTestDetails> dsPatientTestDetailsList=labNoWisePatientTestDetailsMap.get(labNo);
    if(dsPatientTestDetailsList==null) return patientTestDetailsList;
    PatientTestDetails patientTestDetails=null;
 for(PatientTestDetails dsPatientTestDetails:dsPatientTestDetailsList)
 {
patientTestDetails=new PatientTestDetailsImpl();
patientTestDetails.setId(dsPatientTestDetails.getId());
patientTestDetails.setLabNo(dsPatientTestDetails.getLabNo());
patientTestDetails.setTestId(dsPatientTestDetails.getTestId());
patientTestDetails.setTestType(dsPatientTestDetails.getTestType());
patientTestDetails.setRate(dsPatientTestDetails.getRate());
patientTestDetailsList.add(patientTestDetails);
 }
 return patientTestDetailsList;
}catch(DAOException daoException)
{
    daoException.printStackTrace();
 BLException blException=new BLException();
 blException.setGenericException(daoException.getMessage());
 throw blException;
}


}
public boolean idExists(int id) 
{
    System.out.println("Abhi implement nahi hua he ");
    return false;

}
public boolean DSLabNoExists(int labNo)
{
    System.out.println("Abhi implement nahi hua he ");
    return false;
}
}