package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.enums.*;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.math.*;
import java.sql.*;

public class PatientEntryManagerImpl implements PatientEntryManager
{
    private Map<Integer,PatientEntry> labNoWisePatientEntryMap=null;
    private Set<PatientEntry> patientEntrySet=null;
    private static PatientEntryManager patientEntryManager=null;
private PatientEntryManagerImpl() throws BLException
{
    populateDataStructures();
}
public static PatientEntryManager getPatientEntryManager() throws BLException
{
    if(patientEntryManager==null)patientEntryManager=new  PatientEntryManagerImpl();
    return patientEntryManager;
}
public void populateDataStructures() throws BLException
{
    labNoWisePatientEntryMap=new HashMap<>();
    patientEntrySet=new TreeSet<>();
    try
    {
    PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
    java.util.List<PatientEntryDTO> patientEntryDTOList=patientEntryDAO.getAll();
    patientEntryDTOList.forEach((dlPatientEntryDTO)->{
        PatientEntry patientEntry=new PatientEntryImpl();
        patientEntry.setLabNo(dlPatientEntryDTO.getLabNo());
        patientEntry.setTitle(dlPatientEntryDTO.getTitle());
        patientEntry.setPatientName(dlPatientEntryDTO.getPatientName());
        patientEntry.setAge(dlPatientEntryDTO.getAge());
        patientEntry.setAgeType(dlPatientEntryDTO.getAgeType());
        patientEntry.setGender(dlPatientEntryDTO.getGender());
        patientEntry.setMobile(dlPatientEntryDTO.getMobile());
        patientEntry.setDoctorId(dlPatientEntryDTO.getDoctorId());
        patientEntry.setCollectionDate(dlPatientEntryDTO.getCollectionDate());
        patientEntry.setReceivedDate(dlPatientEntryDTO.getReceivedDate());
        patientEntry.setReportingDate(dlPatientEntryDTO.getReportingDate());
        patientEntry.setSampleType(dlPatientEntryDTO.getSampleType());

        patientEntry.setTotalCost(dlPatientEntryDTO.getTotalCost());
        patientEntry.setExtraCharges(dlPatientEntryDTO.getExtraCharges());
        patientEntry.setDiscountPercentage(dlPatientEntryDTO.getDiscountPercentage());
        patientEntry.setNetPayable(dlPatientEntryDTO.getNetPayable());
        patientEntry.setAdvance(dlPatientEntryDTO.getAdvance());
        patientEntry.setNetBalance(dlPatientEntryDTO.getNetBalance());
 
       labNoWisePatientEntryMap.put(patientEntry.getLabNo(),patientEntry);
        labNoWisePatientEntryMap.put(patientEntry.getDoctorId(),patientEntry);
        patientEntrySet.add(patientEntry);
    });
    }catch(DAOException daoException)
    {
        daoException.printStackTrace();
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}

public void addPatientEntry(PatientEntry patientEntry,java.util.List<PatientTestDetails> patientTestDetailsList,java.util.List<PatientTestResults> patientTestResultsList) throws BLException
{
    BLException blException=new BLException();
    if(patientTestDetailsList.size()==0 || patientTestDetailsList==null) 
    {
        System.out.println("ha addPatientEntry me hi hu");
        blException.setGenericException("Test To Perform details is required");
        throw blException;
    }
    if(patientEntry==null)
    {
     blException.setGenericException("patientEntry is null");
    throw blException;
    }
    TITLE title=patientEntry.getTitle();
    String patientName=patientEntry.getPatientName();
    int age=patientEntry.getAge();
    AGE_TYPE ageType=patientEntry.getAgeType();
    GENDER  gender=patientEntry.getGender();
    String mobile = patientEntry.getMobile();
    int doctorId=patientEntry.getDoctorId();
    java.util.Date collectionDate=patientEntry.getCollectionDate();
    java.util.Date receivedDate=patientEntry.getReceivedDate();
    java.util.Date reportingDate=patientEntry.getReportingDate();// it should be null on patient entry time
    String sampleType=patientEntry.getSampleType();

BigDecimal totalCost=patientEntry.getTotalCost();
BigDecimal extraCharges=patientEntry.getExtraCharges();
int discountPercentage=patientEntry.getDiscountPercentage();
BigDecimal discountAmount=patientEntry.getDiscountAmount();
BigDecimal netPayable=patientEntry.getNetPayable();
BigDecimal advance=patientEntry.getAdvance();
BigDecimal netBalance=patientEntry.getNetBalance();

 if(title==null) blException.addException("title","title null");
if(patientName==null) blException.addException("patientName","patient name null");
patientName=patientName.trim();
if(patientName.length()==0) blException.addException("patientName","Length of patient name is zero");
if(age<=0) blException.addException("age","age should not be negative or zero");
if(ageType==null) blException.addException("ageType","age Type is null");
if(gender==null)blException.addException("gender","gender is null");

if(mobile!=null)
{
    mobile=mobile.trim();
    if(mobile.length()==0) mobile=null;
    else if(mobile.length()!=10)blException.addException("mobile","mobile should be of 10 digit");
}
if(doctorId<=0) blException.addException("doctorId","Doctor required");
if(receivedDate==null)
{
receivedDate=new java.util.Date();
}
if(collectionDate==null)
{
    collectionDate=new java.util.Date();//it should not happend because it is required field
}

if(reportingDate!=null) reportingDate=null;
if(sampleType==null) blException.addException("sampleType","sampleType required");

if(totalCost!=null && totalCost.signum()==-1) blException.addException("totalCost","total cost is can't be negative");
if(totalCost==null) totalCost=new BigDecimal("0.00");
if(extraCharges!=null && extraCharges.signum()==-1) blException.addException("extraCharges","extra charges can't be negative");
if(extraCharges==null) extraCharges=new BigDecimal("0.00");
if(discountPercentage<0)blException.addException("discountPercentage","discount percentage can't be negative"); 
if(discountAmount!=null && discountAmount.signum()==-1) blException.addException("discountAmount","discount amount can't be negative");
if(discountAmount==null) discountAmount=new BigDecimal("0.00");
if(netPayable!=null && netPayable.signum()==-1) blException.addException("netPayable","net Payable can't be negative");
if(netPayable==null) netPayable=new BigDecimal("0.00");
if(advance!=null && advance.signum()==-1) blException.addException("advance","advance can't be negative");
if(advance==null) advance=new BigDecimal("0.00");
if(netBalance!=null && netBalance.signum()==-1) blException.addException("netBalance","net Balance can't be negative");
if(netBalance==null) netBalance=new BigDecimal("0.00");

if(blException.hasExceptions()) throw blException;

patientEntry.setTotalCost(totalCost);
patientEntry.setExtraCharges(extraCharges);
patientEntry.setDiscountPercentage(discountPercentage);
patientEntry.setDiscountAmount(discountAmount);
patientEntry.setNetPayable(netPayable);
patientEntry.setAdvance(advance);
patientEntry.setNetBalance(netBalance);

try
{
PatientEntryDTO patientEntryDTO=new PatientEntryDTOImpl();
patientEntryDTO.setTitle(title);
patientEntryDTO.setPatientName(patientName);
patientEntryDTO.setAge(age);
patientEntryDTO.setAgeType(ageType);
patientEntryDTO.setGender(gender);
patientEntryDTO.setMobile(mobile);
patientEntryDTO.setDoctorId(doctorId);
patientEntryDTO.setCollectionDate(collectionDate);
patientEntryDTO.setReceivedDate(receivedDate);
patientEntryDTO.setReportingDate(reportingDate);
patientEntryDTO.setSampleType(sampleType);

patientEntryDTO.setTotalCost(totalCost);
patientEntryDTO.setExtraCharges(extraCharges);
patientEntryDTO.setDiscountPercentage(discountPercentage);
patientEntryDTO.setDiscountAmount(discountAmount);
patientEntryDTO.setNetPayable(netPayable);
patientEntryDTO.setAdvance(advance);
patientEntryDTO.setNetBalance(netBalance);



java.util.List<PatientTestDetailsDTO> patientTestDetailsDTOList=new LinkedList<>();
for(PatientTestDetails patientTestDetails:patientTestDetailsList)
{
    PatientTestDetailsDTO patientTestDetailsDTO=new PatientTestDetailsDTOImpl();
    patientTestDetailsDTO.setLabNo(patientTestDetails.getLabNo());
    patientTestDetailsDTO.setTestId(patientTestDetails.getTestId());
    patientTestDetailsDTO.setTestType(patientTestDetails.getTestType());
    patientTestDetailsDTO.setRate(patientTestDetails.getRate());
patientTestDetailsDTOList.add(patientTestDetailsDTO);
}

 java.util.List<PatientTestResultsDTO> patientTestResultsDTOList=new LinkedList<>();
for(PatientTestResults patientTestResults: patientTestResultsList)
{
    PatientTestResultsDTO patientTestResultsDTO=new PatientTestResultsDTOImpl();
    patientTestResultsDTO.setResultId(patientTestResults.getResultId());
    patientTestResultsDTO.setLabNo(patientTestResults.getLabNo());
    patientTestResultsDTO.setTestId(patientTestResults.getTestId());
    patientTestResultsDTO.setParamId(patientTestResults.getParamId());
    patientTestResultsDTO.setObservedValue(patientTestResults.getObservedValue());
    patientTestResultsDTO.setIsAbnormal(patientTestResults.getIsAbnormal());
    patientTestResultsDTOList.add(patientTestResultsDTO);
}

PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
patientEntryDAO.add(patientEntryDTO,patientTestDetailsDTOList,patientTestResultsDTOList);    

patientTestDetailsList.forEach((patientTestDetails)->{
    patientTestDetails.setLabNo(patientEntryDTO.getLabNo());
});



patientEntry.setLabNo(patientEntryDTO.getLabNo());
PatientEntry dsPatientEntry=new PatientEntryImpl();


dsPatientEntry.setLabNo(patientEntryDTO.getLabNo());
dsPatientEntry.setTitle(title);
dsPatientEntry.setPatientName(patientName);
dsPatientEntry.setAge(age);
dsPatientEntry.setAgeType(ageType);
dsPatientEntry.setGender(gender);
dsPatientEntry.setMobile(mobile);
dsPatientEntry.setDoctorId(doctorId);
dsPatientEntry.setCollectionDate(collectionDate);
dsPatientEntry.setReceivedDate(receivedDate);
dsPatientEntry.setReportingDate(reportingDate);
dsPatientEntry.setSampleType(sampleType);

dsPatientEntry.setTotalCost(totalCost);
dsPatientEntry.setExtraCharges(extraCharges);
dsPatientEntry.setDiscountPercentage(discountPercentage);
dsPatientEntry.setDiscountAmount(discountAmount);
dsPatientEntry.setNetPayable(netPayable);
dsPatientEntry.setAdvance(advance);
dsPatientEntry.setNetBalance(netBalance);

labNoWisePatientEntryMap.put(dsPatientEntry.getLabNo(),dsPatientEntry);
patientEntrySet.add(dsPatientEntry);
PatientTestDetails patientTestDetails=null;
PatientTestDetailsManager patientTestDetailsManager=PatientTestDetailsManagerImpl.getPatientTestDetailsManager();
for(PatientTestDetailsDTO patientTestDetailsDTO:patientTestDetailsDTOList)
{
patientTestDetails=new PatientTestDetailsImpl();
patientTestDetails.setId(patientTestDetailsDTO.getId());
patientTestDetails.setLabNo(patientTestDetailsDTO.getLabNo());
patientTestDetails.setTestId(patientTestDetailsDTO.getTestId());
patientTestDetails.setTestType(patientTestDetailsDTO.getTestType());
patientTestDetails.setRate(patientTestDetailsDTO.getRate());
patientTestDetailsManager.addPatientTestDetails(patientTestDetails);
}
}catch(DAOException daoException)
{
    daoException.printStackTrace();
blException.setGenericException(daoException.getMessage());
throw blException;
}
}


public void updatePatientEntry(PatientEntry patientEntry,java.util.List<PatientTestDetails> patientTestDetailsList,List<PatientTestResults> patientTestResultsList,List<PatientTestDetails> patientTestDetailsListToDelete,List<PatientTestResults> patientTestResultsListToDelete)throws BLException
{
    BLException blException=new BLException();

    if(patientEntry==null){
        blException.setGenericException("Patient Entry is null");
        throw  blException;
    }
int labNo=patientEntry.getLabNo();
TITLE title=patientEntry.getTitle();
String patientName=patientEntry.getPatientName();
int age=patientEntry.getAge();
AGE_TYPE ageType=patientEntry.getAgeType();
GENDER gender=patientEntry.getGender();
String mobile=patientEntry.getMobile();    
int doctorId=patientEntry.getDoctorId();
    java.util.Date collectionDate=patientEntry.getCollectionDate();
    java.util.Date receivedDate=patientEntry.getReceivedDate();
    java.util.Date reportingDate=patientEntry.getReportingDate();// it should be null on patient entry time
    String sampleType=patientEntry.getSampleType();

BigDecimal totalCost=patientEntry.getTotalCost();
BigDecimal extraCharges=patientEntry.getExtraCharges();
int discountPercentage=patientEntry.getDiscountPercentage();
BigDecimal discountAmount=patientEntry.getDiscountAmount();
BigDecimal netPayable=patientEntry.getNetPayable();
BigDecimal advance=patientEntry.getAdvance();
BigDecimal netBalance=patientEntry.getNetBalance();

if(labNo<=0)blException.addException("labNo","labNo is required");
if(title==null) blException.addException("title","title null");
if(patientName==null) blException.addException("patientName","patient name null");
patientName=patientName.trim();
if(patientName.length()==0) blException.addException("patientName","Length of patient name is zero");
if(age<=0) blException.addException("age","age should not be negative or zero");
if(ageType==null) blException.addException("ageType","age Type is null");
if(gender==null)blException.addException("gender","gender is null");

if(mobile!=null)
{
    mobile=mobile.trim();
    if(mobile.length()==0) mobile=null;
    else if(mobile.length()!=10)blException.addException("mobile","mobile should be of 10 digit");
}
if(doctorId<=0) blException.addException("doctorId","Doctor required");
if(receivedDate==null)
{
receivedDate=new java.util.Date();
}
if(collectionDate==null)
{
    collectionDate=new java.util.Date();//it should not happend because it is required field
}

if(reportingDate!=null) reportingDate=null;
if(sampleType==null) blException.addException("sampleType","sampleType required");

if(totalCost!=null && totalCost.signum()==-1) blException.addException("totalCost","total cost is can't be negative");
if(totalCost==null) totalCost=new BigDecimal("0.00");
if(extraCharges!=null && extraCharges.signum()==-1) blException.addException("extraCharges","extra charges can't be negative");
if(extraCharges==null) extraCharges=new BigDecimal("0.00");
if(discountPercentage<0)blException.addException("discountPercentage","discount percentage can't be negative"); 
if(discountAmount!=null && discountAmount.signum()==-1) blException.addException("discountAmount","discount amount can't be negative");
if(discountAmount==null) discountAmount=new BigDecimal("0.00");
if(netPayable!=null && netPayable.signum()==-1) blException.addException("netPayable","net Payable can't be negative");
if(netPayable==null) netPayable=new BigDecimal("0.00");
if(advance!=null && advance.signum()==-1) blException.addException("advance","advance can't be negative");
if(advance==null) advance=new BigDecimal("0.00");
if(netBalance!=null && netBalance.signum()==-1) blException.addException("netBalance","net Balance can't be negative");
if(netBalance==null) netBalance=new BigDecimal("0.00");
if(blException.hasExceptions()) throw blException;


PatientEntryDTO patientEntryDTO=new PatientEntryDTOImpl();
patientEntryDTO.setLabNo(labNo);
patientEntryDTO.setTitle(title);
patientEntryDTO.setPatientName(patientName);
patientEntryDTO.setAge(age);
patientEntryDTO.setAgeType(ageType);
patientEntryDTO.setGender(gender);
patientEntryDTO.setMobile(mobile);
patientEntryDTO.setDoctorId(doctorId);
patientEntryDTO.setCollectionDate(collectionDate);
patientEntryDTO.setReceivedDate(receivedDate);
patientEntryDTO.setReportingDate(reportingDate);
patientEntryDTO.setSampleType(sampleType);

patientEntryDTO.setTotalCost(totalCost);
patientEntryDTO.setExtraCharges(extraCharges);
patientEntryDTO.setDiscountPercentage(discountPercentage);
patientEntryDTO.setDiscountAmount(discountAmount);
patientEntryDTO.setNetPayable(netPayable);
patientEntryDTO.setAdvance(advance);
patientEntryDTO.setNetBalance(netBalance);




java.util.List<PatientTestDetailsDTO> patientTestDetailsDTOList=new LinkedList<>();
for(PatientTestDetails patientTestDetails:patientTestDetailsList)
{
    PatientTestDetailsDTO patientTestDetailsDTO=new PatientTestDetailsDTOImpl();
    patientTestDetailsDTO.setLabNo(patientTestDetails.getLabNo());
    patientTestDetailsDTO.setTestId(patientTestDetails.getTestId());
    patientTestDetailsDTO.setTestType(patientTestDetails.getTestType());
    patientTestDetailsDTO.setRate(patientTestDetails.getRate());
patientTestDetailsDTOList.add(patientTestDetailsDTO);
}


 java.util.List<PatientTestResultsDTO> patientTestResultsDTOList=new LinkedList<>();
for(PatientTestResults patientTestResults: patientTestResultsList)
{
    PatientTestResultsDTO patientTestResultsDTO=new PatientTestResultsDTOImpl();
    patientTestResultsDTO.setResultId(patientTestResults.getResultId());
    patientTestResultsDTO.setLabNo(patientTestResults.getLabNo());
    patientTestResultsDTO.setTestId(patientTestResults.getTestId());
    patientTestResultsDTO.setParamId(patientTestResults.getParamId());
    patientTestResultsDTO.setObservedValue(patientTestResults.getObservedValue());
    patientTestResultsDTO.setIsAbnormal(patientTestResults.getIsAbnormal());
    patientTestResultsDTOList.add(patientTestResultsDTO);
}




Connection connection=null; 
try
{
    connection=DAOConnection.getConnection();
    connection.setAutoCommit(false);

PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
patientEntryDAO.update(patientEntryDTO,connection);

PatientEntry  dsPatientEntry=new PatientEntryImpl();
labNo=patientEntryDTO.getLabNo();
dsPatientEntry.setLabNo(patientEntryDTO.getLabNo());
dsPatientEntry.setTitle(title);
dsPatientEntry.setPatientName(patientName);
dsPatientEntry.setAge(age);
dsPatientEntry.setAgeType(ageType);
dsPatientEntry.setGender(gender);
dsPatientEntry.setMobile(mobile);
dsPatientEntry.setDoctorId(doctorId);
dsPatientEntry.setCollectionDate(collectionDate);
dsPatientEntry.setReceivedDate(receivedDate);
dsPatientEntry.setReportingDate(reportingDate);
dsPatientEntry.setSampleType(sampleType);

dsPatientEntry.setTotalCost(totalCost);
dsPatientEntry.setExtraCharges(extraCharges);
dsPatientEntry.setDiscountPercentage(discountPercentage);
dsPatientEntry.setDiscountAmount(discountAmount);
dsPatientEntry.setNetPayable(netPayable);
dsPatientEntry.setAdvance(advance);
dsPatientEntry.setNetBalance(netBalance);



  if(labNoWisePatientEntryMap.containsKey(labNo)) labNoWisePatientEntryMap.remove(labNo);
  labNoWisePatientEntryMap.put(labNo,dsPatientEntry);
  if(patientEntrySet.contains(dsPatientEntry)) patientEntrySet.remove(dsPatientEntry);
  patientEntrySet.add(dsPatientEntry);



PatientTestDetailsDAO patientTestDetailsDAO=new PatientTestDetailsDAOImpl();
for(PatientTestDetailsDTO patientTestDetailsDTO : patientTestDetailsDTOList)
{
patientTestDetailsDTO.setLabNo(labNo);
patientTestDetailsDAO.add(patientTestDetailsDTO,connection);
}


PatientTestDetailsManager patientTestDetailsManager=PatientTestDetailsManagerImpl.getPatientTestDetailsManager();
PatientTestDetails dsPatientTestDetails=null;
for(PatientTestDetailsDTO patientTestDetailsDTO:patientTestDetailsDTOList)
{
    dsPatientTestDetails=new PatientTestDetailsImpl();
    dsPatientTestDetails.setLabNo(patientTestDetailsDTO.getLabNo());
    dsPatientTestDetails.setTestId(patientTestDetailsDTO.getTestId());
    dsPatientTestDetails.setTestType(patientTestDetailsDTO.getTestType());
    dsPatientTestDetails.setRate(patientTestDetailsDTO.getRate());
patientTestDetailsManager.addPatientTestDetails(dsPatientTestDetails);
}

PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
for(PatientTestResultsDTO dsPatientTestResultsDTO:patientTestResultsDTOList){
dsPatientTestResultsDTO.setLabNo(labNo);
patientTestResultsDAO.add(dsPatientTestResultsDTO,connection);
}
for(PatientTestDetails patientTestDetails : patientTestDetailsListToDelete)
{
    patientTestDetailsDAO.deleteByLabNoAndTestId(labNo,patientTestDetails.getTestId(),connection);
    patientTestDetailsManager.deleteByLabNoAndTestId(labNo,patientTestDetails.getTestId());
}

for(PatientTestResults patientTestResults : patientTestResultsListToDelete)
{
    patientTestResultsDAO.deleteByLabNoAndParamId   (labNo,patientTestResults.getParamId(),connection);
}

connection.commit();

}catch(Exception exception)
{
    exception.printStackTrace();
    try
    {
    if(connection!=null) connection.rollback();
    }catch(SQLException sqlException)
    {
    }
blException.setGenericException(exception.getMessage());
}finally
{
try
{
 if(connection.getAutoCommit()==false) connection.setAutoCommit(true);
 DAOConnection.closeConnection(null,null,connection); 
}catch(Exception exception)
{
    exception.printStackTrace();
}
}
 }

public void updatePatientEntry(PatientEntry patientEntry,Map<Integer,PatientTestResults> patientTestResultsMap,java.util.List<Integer> testIdToDeleteFromDetails) throws BLException
{
    BLException blException=new BLException();
    if(patientEntry==null) 
{
    blException.setGenericException("patientEntry is null");
    throw blException;
}
int labNo=patientEntry.getLabNo();
TITLE title=patientEntry.getTitle();
String patientName=patientEntry.getPatientName();
int age=patientEntry.getAge();
AGE_TYPE ageType=patientEntry.getAgeType();
GENDER gender=patientEntry.getGender();
String mobile=patientEntry.getMobile();
int doctorId=patientEntry.getDoctorId();
String sampleType =patientEntry.getSampleType();
java.util.Date collectionDate=patientEntry.getCollectionDate();
java.util.Date receivedDate=patientEntry.getCollectionDate();
java.util.Date reportingDate=new java.util.Date();

BigDecimal totalCost=patientEntry.getTotalCost();
BigDecimal extraCharges=patientEntry.getExtraCharges();
int discountPercentage=patientEntry.getDiscountPercentage();
BigDecimal discountAmount=patientEntry.getDiscountAmount();
BigDecimal netPayable=patientEntry.getNetPayable();
BigDecimal advance=patientEntry.getAdvance();
BigDecimal netBalance=patientEntry.getNetBalance();
if(labNo<=0) blException.addException("labNo","Patient entry required");
if(patientName==null) blException.addException("patientName","Patient name is null");
patientName=patientName.trim();
if(patientName.length()==0) blException.addException("patientName","Patient Name required");
if(age<=0) blException.addException("age","Age required");

if(mobile!=null & mobile.length()!=0)
{
if(mobile.length()!=10) blException.addException("mobile","length of mobile no should be 10");
}
if(sampleType==null) blException.addException("sampleType","Sample Type is null");
sampleType=sampleType.trim();
if(sampleType.length()==0) blException.addException("sampleType","sample type required");
if(blException.hasExceptions()) throw blException;
java.sql.Connection connection=null;
try
{
PatientEntryDTO patientEntryDTO=new PatientEntryDTOImpl();
patientEntryDTO.setLabNo(labNo);
patientEntryDTO.setTitle(title);
patientEntryDTO.setAge(age);
patientEntryDTO.setMobile(mobile);
patientEntryDTO.setAgeType(ageType);
patientEntryDTO.setGender(gender);
patientEntryDTO.setPatientName(patientName);
patientEntryDTO.setDoctorId(doctorId);
patientEntryDTO.setSampleType(sampleType);
patientEntryDTO.setCollectionDate(collectionDate);
patientEntryDTO.setReceivedDate(receivedDate);
patientEntryDTO.setReportingDate(reportingDate);
patientEntryDTO.setTotalCost(totalCost);
patientEntryDTO.setExtraCharges(extraCharges);
patientEntryDTO.setDiscountPercentage(discountPercentage);
patientEntryDTO.setDiscountAmount(discountAmount);
patientEntryDTO.setNetPayable(netPayable);
patientEntryDTO.setAdvance(advance);
patientEntryDTO.setNetBalance(netBalance);
connection=DAOConnection.getConnection();
connection.setAutoCommit(false);
PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
patientEntryDAO.update(patientEntryDTO,connection);

PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
for(Map.Entry<Integer,PatientTestResults> entry: patientTestResultsMap.entrySet())
{
PatientTestResults patientTestResults=entry.getValue();
PatientTestResultsDTO patientTestResultsDTO=new PatientTestResultsDTOImpl();
patientTestResultsDTO.setResultId(patientTestResults.getResultId());
patientTestResultsDTO.setLabNo(patientTestResults.getLabNo());
patientTestResultsDTO.setTestId(patientTestResults.getTestId());
patientTestResultsDTO.setParamId(patientTestResults.getParamId());
patientTestResultsDTO.setObservedValue(patientTestResults.getObservedValue());
patientTestResultsDTO.setIsAbnormal(patientTestResults.getIsAbnormal());
patientTestResultsDAO.update(patientTestResultsDTO,connection);
}

PatientTestDetailsDAO patientTestDetailsDAO=new PatientTestDetailsDAOImpl();
    for(Integer testId : testIdToDeleteFromDetails)
    {

    patientTestDetailsDAO.deleteByLabNoAndTestId(patientEntry.getLabNo(),testId,connection);
    patientTestResultsDAO.deleteByLabNoAndTestId(patientEntry.getLabNo(),testId,connection);
    }
connection.commit();
PatientTestDetailsManager patientTestDetailsManager=PatientTestDetailsManagerImpl.getPatientTestDetailsManager();

for(Integer testId : testIdToDeleteFromDetails)
    {
patientTestDetailsManager.deleteByLabNoAndTestId(patientEntry.getLabNo(),testId);
    }

PatientEntry dsPatientEntry=new PatientEntryImpl();

dsPatientEntry.setLabNo(labNo); 
dsPatientEntry.setTitle(title);
dsPatientEntry.setPatientName(patientName);
dsPatientEntry.setMobile(mobile);
dsPatientEntry.setAge(age);
dsPatientEntry.setAgeType(ageType);
dsPatientEntry.setDoctorId(doctorId);
dsPatientEntry.setGender(gender);

dsPatientEntry.setSampleType(sampleType);
dsPatientEntry.setCollectionDate(collectionDate);
dsPatientEntry.setReceivedDate(receivedDate);
dsPatientEntry.setReportingDate(reportingDate);
dsPatientEntry.setTotalCost(totalCost);
dsPatientEntry.setExtraCharges(extraCharges);
dsPatientEntry.setDiscountPercentage(discountPercentage);
dsPatientEntry.setDiscountAmount(discountAmount);
dsPatientEntry.setNetPayable(netPayable);
dsPatientEntry.setAdvance(advance);
dsPatientEntry.setNetBalance(netBalance);
labNoWisePatientEntryMap.put(labNo,dsPatientEntry);
patientEntrySet.add(dsPatientEntry); 



}catch(Exception  exception)
{
    exception.printStackTrace();
    try
    {
    if(connection!=null) connection.rollback();
     }catch(SQLException sqlException)
     {} blException.setGenericException(exception.getMessage());
  throw blException;
}
finally
{
    try
    {
        if(connection!=null) connection.setAutoCommit(true);
        DAOConnection.closeConnection(null,null,connection);
    }catch(Exception exception)
    {
        blException.setGenericException(exception.getMessage());
        throw blException;
    }
}
}
public java.util.List<PatientEntry> DSGetAll() 
{
    PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
    java.util.List<PatientEntry> patientEntryList=new ArrayList<>();

    java.util.List<PatientEntryDTO> patientEntryDTOList=patientEntryDAO.getAll();
    patientEntryDTOList.forEach((patientEntryDTO)->{
   PatientEntry patientEntry=new PatientEntryImpl();
patientEntry.setLabNo(patientEntryDTO.getLabNo());
patientEntry.setTitle(patientEntryDTO.getTitle());

patientEntry.setGender(patientEntryDTO.getGender());
patientEntry.setDoctorId(patientEntryDTO.getDoctorId());
patientEntry.setPatientName(patientEntryDTO.getPatientName());
patientEntry.setAge(patientEntryDTO.getAge());
patientEntry.setAgeType(patientEntryDTO.getAgeType());
patientEntry.setSampleType(patientEntryDTO.getSampleType());
patientEntry.setCollectionDate(patientEntryDTO.getCollectionDate());
patientEntry.setReceivedDate(patientEntryDTO.getReceivedDate());
patientEntry.setReportingDate(patientEntryDTO.getReportingDate());
patientEntry.setTotalCost(patientEntryDTO.getTotalCost());
patientEntry.setExtraCharges(patientEntryDTO.getExtraCharges());
patientEntry.setDiscountPercentage(patientEntryDTO.getDiscountPercentage());
patientEntry.setNetPayable(patientEntryDTO.getNetPayable());
patientEntry.setDiscountAmount(patientEntryDTO.getDiscountAmount());
patientEntry.setAdvance(patientEntryDTO.getAdvance());
patientEntry.setNetBalance(patientEntryDTO.getNetBalance());

patientEntryList.add(patientEntry);
});
return patientEntryList;
}
public PatientEntry DSGetByLabNo(int labNo) throws BLException
{
BLException blException=new BLException();
if(labNo<=0) 
{
    blException.setGenericException("Invalid lab No:"+labNo);
    throw blException;
}
if(labNoWisePatientEntryMap.containsKey(labNo)==false)
{
      blException.setGenericException("Invalid lab No:"+labNo);
      throw blException;
}
PatientEntry dsPatientEntry=labNoWisePatientEntryMap.get(labNo);


PatientEntry patientEntry=new PatientEntryImpl();
patientEntry.setLabNo(dsPatientEntry.getLabNo());
patientEntry.setTitle(dsPatientEntry.getTitle());

patientEntry.setGender(dsPatientEntry.getGender());
patientEntry.setDoctorId(dsPatientEntry.getDoctorId());
patientEntry.setPatientName(dsPatientEntry.getPatientName());
patientEntry.setMobile(dsPatientEntry.getMobile());
patientEntry.setAge(dsPatientEntry.getAge());
patientEntry.setAgeType(dsPatientEntry.getAgeType());
patientEntry.setSampleType(dsPatientEntry.getSampleType());
patientEntry.setCollectionDate(dsPatientEntry.getCollectionDate());
patientEntry.setReceivedDate(dsPatientEntry.getReceivedDate());
patientEntry.setReportingDate(dsPatientEntry.getReportingDate());
patientEntry.setTotalCost(dsPatientEntry.getTotalCost());
patientEntry.setExtraCharges(dsPatientEntry.getExtraCharges());
patientEntry.setDiscountPercentage(dsPatientEntry.getDiscountPercentage());
patientEntry.setNetPayable(dsPatientEntry.getNetPayable());
patientEntry.setDiscountAmount(dsPatientEntry.getDiscountAmount());
patientEntry.setAdvance(dsPatientEntry.getAdvance());
patientEntry.setNetBalance(dsPatientEntry.getNetBalance());

return patientEntry;

}
public boolean DSLabNoExists(int labNo) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("not yet implemented");
    throw blException;
}
public java.util.List<PatientEntry> DSGetByName(String name) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("not yet implemented");
    throw blException;
}
public int getLastLabNo()
{
    PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
    return patientEntryDAO.getLastLabNo();
}
public java.util.List<PatientEntry> DSGetByMobile(String mobile) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("not yet implemented");
    throw blException;
}
public boolean DSMobileExists(String mobile) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("not yet implemented");
    throw blException;
}
public java.util.List<PatientEntry> DSGetByDateRange(java.util.Date fromDate,java.util.Date toDate,String mode) throws BLException
{
    java.util.List<PatientEntry> patientEntryList=new ArrayList<>();
try
{
    PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
java.util.List<PatientEntryDTO> patientEntryDTOList = patientEntryDAO.getByDateRange(fromDate,toDate,mode);
patientEntryDTOList.forEach((patientEntryDTO)->{
    PatientEntry patientEntry=new PatientEntryImpl();
    

    patientEntry.setLabNo(patientEntryDTO.getLabNo());
patientEntry.setTitle(patientEntryDTO.getTitle());
patientEntry.setGender(patientEntryDTO.getGender());
patientEntry.setDoctorId(patientEntryDTO.getDoctorId());
patientEntry.setPatientName(patientEntryDTO.getPatientName());
patientEntry.setAge(patientEntryDTO.getAge());
patientEntry.setAgeType(patientEntryDTO.getAgeType());
patientEntry.setSampleType(patientEntryDTO.getSampleType());
patientEntry.setCollectionDate(patientEntryDTO.getCollectionDate());
patientEntry.setReceivedDate(patientEntryDTO.getReceivedDate());
patientEntry.setReportingDate(patientEntryDTO.getReportingDate());
patientEntry.setTotalCost(patientEntryDTO.getTotalCost());
patientEntry.setExtraCharges(patientEntryDTO.getExtraCharges());
patientEntry.setDiscountPercentage(patientEntryDTO.getDiscountPercentage());
patientEntry.setNetPayable(patientEntryDTO.getNetPayable());
patientEntry.setDiscountAmount(patientEntryDTO.getDiscountAmount());
patientEntry.setAdvance(patientEntryDTO.getAdvance());
patientEntry.setNetBalance(patientEntryDTO.getNetBalance());

patientEntryList.add(patientEntry);
});

return patientEntryList;
}catch(DAOException daoException)
{
    daoException.printStackTrace();
    throw daoException;
}
}
public java.util.List<PatientEntry> DSGetByDoctorId(int doctorId) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("not yet implemented");
    throw blException;
}
public boolean DSDoctorIdExists(int doctorId) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("not yet implemented");
    throw blException;
}
}