package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;

public class PatientTestResultsManagerImpl implements PatientTestResultsManager
{
    private static PatientTestResultsManager patientTestResultsManager;
private PatientTestResultsManagerImpl() throws BLException
{
    populateDataStructures();
}
public void populateDataStructures() throws BLException
{
}
public static PatientTestResultsManager getPatientTestResultsManager() throws BLException
{
    if(patientTestResultsManager==null) patientTestResultsManager=new PatientTestResultsManagerImpl();
    return patientTestResultsManager;
}
public void addPatientTestResults(PatientTestResults patientTestResults) throws BLException
{
//     BLException blException=new BLException();
// if(patientTestResults==null) 
// {
//     blException.setGenericException("patientTestResults is null");
//     throw blException;
// }
// int resultId=patientTestResults.getResultId();
// int labNo=patientTestResults.getLabNo();
// int testId=patientTestResults.getTestId();
// int paramId=patientTestResults.getParamId();
// String observedValue=patientTestResults.getObservedValue();
// boolean isAbnormal=patientTestResults.getIsAbnormal();
// if(resultId!=0) blException.addException("resultId","result Id should be zero");
// if(labNo<=0) blException.addException("labNo","Invalid Lab No "+labNo);
// if(testId<=0) blException.addException("testId","Invalid testId "+testId);
// if(paramId<=0) blException.addException("paramId","Invalid param Id :"+paramId);
// try
// {
//     PatientTestResultsDTO patientTestResultsDTO=new PatientTestResultsDTOImpl();
//     patientTestResultsDTO.setLabNo(labNo);
//     patientTestResultsDTO.setTestId(testId);
//     patientTestResultsDTO.setParamId(paramId);
//     patientTestResultsDTO.setIsAbnormal(isAbnormal);
// PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
// patientTestResultsDAO.add(patientTestResultsDTO);
// patientTestResults.setResultId(patientTestResultsDTO.getResultId());
// }catch(DAOException daoException)
// {
//     blException.setGenericException(daoException.getMessage());
//     throw blException;
// }
BLException blException=new BLException();
blException.setGenericException("add method of blException cannot be called");
throw blException;
}
public void updatePatientTestResults(PatientTestResults patientTestResults) throws BLException
{
    BLException blException=new BLException();
if(patientTestResults==null) 
{
    blException.setGenericException("patientTestResults is null");
    throw blException;
}
int resultId=patientTestResults.getResultId();
int labNo=patientTestResults.getLabNo();
int testId=patientTestResults.getTestId();
int paramId=patientTestResults.getParamId();
String observedValue=patientTestResults.getObservedValue();
boolean isAbnormal=patientTestResults.getIsAbnormal();
if(resultId<=0) blException.addException("resultId","Invalid Lab No "+labNo);
if(labNo<=0) blException.addException("labNo","Invalid Lab No "+labNo);
if(testId<=0) blException.addException("testId","Invalid testId "+testId);
if(paramId<=0) blException.addException("paramId","Invalid param Id "+paramId);
try
{
    PatientTestResultsDTO patientTestResultsDTO=new PatientTestResultsDTOImpl();
    patientTestResultsDTO.setResultId(resultId);
    patientTestResultsDTO.setLabNo(labNo);
    patientTestResultsDTO.setTestId(testId);
    patientTestResultsDTO.setParamId(paramId);
    patientTestResultsDTO.setIsAbnormal(isAbnormal);
PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
// patientTestResultsDAO.update(patientTestResultsDTO);
}catch(DAOException daoException)
{
    daoException.printStackTrace();
    blException.setGenericException(daoException.getMessage());
    throw blException;
}
}



public java.util.List<PatientTestResults> DSGetByLabNoAndTestId(int labNo,int testId) throws BLException
{
    List<PatientTestResults> patientTestResultsList=new ArrayList<>();
    try
    {
        PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
     List<PatientTestResultsDTO> patientTestResultsDTOList=patientTestResultsDAO.getByLabNo(labNo);
     patientTestResultsDTOList.forEach((patientTestResultsDTO)->{
        if(patientTestResultsDTO.getTestId()==testId)
        {
        PatientTestResults patientTestResults=new PatientTestResultsImpl();
        patientTestResults.setResultId(patientTestResultsDTO.getResultId());
        patientTestResults.setLabNo(patientTestResultsDTO.getLabNo());
        patientTestResults.setTestId(patientTestResultsDTO.getTestId());
        patientTestResults.setParamId(patientTestResultsDTO.getParamId());
        patientTestResults.setObservedValue(patientTestResultsDTO.getObservedValue());
        patientTestResults.setIsAbnormal(patientTestResultsDTO.getIsAbnormal());
        patientTestResultsList.add(patientTestResults);
        }
     });
     return patientTestResultsList;
    }catch(DAOException daoException)
{
    daoException.printStackTrace();
    BLException blException=new BLException();
    blException.setGenericException(daoException.getMessage());
    throw blException;
}

}



public java.util.List<PatientTestResults> DSGetByLabNo(int labNo) throws BLException
{
    List<PatientTestResults> patientTestResultsList=new ArrayList<>();
    try
    {
        PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
     List<PatientTestResultsDTO> patientTestResultsDTOList=patientTestResultsDAO.getByLabNo(labNo);
     patientTestResultsDTOList.forEach((patientTestResultsDTO)->{
        PatientTestResults patientTestResults=new PatientTestResultsImpl();
        patientTestResults.setResultId(patientTestResultsDTO.getResultId());
        patientTestResults.setLabNo(patientTestResultsDTO.getLabNo());
        patientTestResults.setTestId(patientTestResultsDTO.getTestId());
        patientTestResults.setParamId(patientTestResultsDTO.getParamId());
        patientTestResults.setObservedValue(patientTestResultsDTO.getObservedValue());
        patientTestResults.setIsAbnormal(patientTestResultsDTO.getIsAbnormal());
        patientTestResultsList.add(patientTestResults);
     });
     return patientTestResultsList;
    }catch(DAOException daoException)
{
    daoException.printStackTrace();
    BLException blException=new BLException();
    blException.setGenericException(daoException.getMessage());
    throw blException;
}
}

public void deleteByLabNoAndParamId(int labNo,int paramId) throws BLException
{

    BLException blException=new BLException();
    if(labNo<=0) blException.addException("labNo","Invalid lab No"+labNo);
        if(paramId<=0) blException.addException("paramId","Invalid parameter Id "+paramId);
        if(blException.hasExceptions()) throw blException;
try
    {
        PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
         patientTestResultsDAO.deleteByLabNoAndParamId(labNo,paramId);
    }catch(DAOException daoException)
    {   
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }

}

public void deleteByLabNoAndTestId(int labNo, int testId) throws BLException
{
    try
    {
        PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
         patientTestResultsDAO.deleteByLabNoAndTestId(labNo,testId);
    }catch(DAOException daoException)
    {   
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}

public void deleteByLabNo(int labNo) throws BLException
{

        try
    {
        PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
        patientTestResultsDAO.deleteByLabNo(labNo);
    }catch(DAOException daoException)
    {
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}

public boolean resultIdExists(int resultId) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("Not yet Implemented");
    throw blException;
}
public boolean DSLabNoExists(int labNo) throws BLException
{
    BLException blException=new BLException();
    blException.setGenericException("Not yet Implemented");
    throw blException;
}
}