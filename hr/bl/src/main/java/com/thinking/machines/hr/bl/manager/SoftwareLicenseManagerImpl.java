package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
public class SoftwareLicenseManagerImpl implements SoftwareLicenseManager
{
   private static SoftwareLicenseManager softwareLicenseManager=null;
   private SoftwareLicense blSoftwareLicense=null;
    private SoftwareLicenseManagerImpl() throws BLException
    {
populateDataStructure();
    }
    public void populateDataStructure()
{

}

    public static SoftwareLicenseManager getSoftwareLicenseManager()  throws BLException
    {
        if(softwareLicenseManager==null) softwareLicenseManager=new SoftwareLicenseManagerImpl();
        return softwareLicenseManager;
    } 
public void addLicense(SoftwareLicense softwareLicense) throws BLException
{
    BLException blException=new BLException();
if(softwareLicense==null) 
{
    blException.setGenericException("software License is null");
    throw blException;
}
String licenseKey=softwareLicense.getLicenseKey();
String planType=softwareLicense.getPlanType();
Date activationDate=softwareLicense.getActivationDate();
Date expiryDate=softwareLicense.getExpiryDate();
Date lastRecordedDate=softwareLicense.getLastRecordedDate();
if(licenseKey==null) blException.addException("licenseKey","licenseKey is null");
licenseKey=licenseKey.trim();
if(licenseKey.length()==0) blException.addException("licenseKey","license Key required");


    if(planType==null) blException.addException("planType","plan Type is null");
    planType=planType.trim();
    if(planType.length()==0) blException.addException("PlanType","Plan Type required");
    
    if(activationDate==null) blException.addException("activationDate","Activation Date required");
    if(expiryDate==null) blException.addException("expiryDate","Expiry Date required");
    if(lastRecordedDate==null) blException.addException("lastRecordedDate","Last recorded Date required");
if(blException.hasExceptions()) throw blException;
    try
  {
  SoftwareLicenseDTO softwareLicenseDTO=new SoftwareLicenseDTOImpl();
  softwareLicenseDTO.setLicenseKey(licenseKey);
  softwareLicenseDTO.setPlanType(planType);
  softwareLicenseDTO.setActivationDate(activationDate);
  softwareLicenseDTO.setExpiryDate(expiryDate);
  softwareLicenseDTO.setLastRecordedDate(lastRecordedDate);
  SoftwareLicenseDAO softwareLicenseDAO=new SoftwareLicenseDAOImpl();
  softwareLicenseDAO.add(softwareLicenseDTO);
  softwareLicense.setId(softwareLicenseDTO.getId());
}catch(DAOException daoException)
{
   blException.setGenericException(daoException.getMessage());
   throw blException; 
}
}

public boolean licenseExists() throws BLException
{

try
{ 
  SoftwareLicenseDAO softwareLicenseDAO=new SoftwareLicenseDAOImpl();
return  softwareLicenseDAO.licenseExists();   
}catch(DAOException daoException)
{
    BLException blException=new BLException();
blException.setGenericException(daoException.getMessage());
throw blException;
}
}
public void updateLicense(SoftwareLicense  softwareLicense) throws BLException
{
        BLException blException=new BLException();
if(softwareLicense==null) 
{
    blException.setGenericException("software License is null");
    throw blException;
}
int id=softwareLicense.getId();
String licenseKey=softwareLicense.getLicenseKey();
String planType=softwareLicense.getPlanType();
Date activationDate=softwareLicense.getActivationDate();
Date expiryDate=softwareLicense.getExpiryDate();
Date lastRecordedDate=softwareLicense.getLastRecordedDate();
// if(id<=0) blException.addException("id","Invalid License Id");
if(licenseKey==null) blException.addException("licenseKey","licenseKey is null");
licenseKey=licenseKey.trim();
if(licenseKey.length()==0) blException.addException("licenseKey","license Key required");


    if(planType==null) blException.addException("planType","plan Type is null");
    planType=planType.trim();
    if(planType.length()==0) blException.addException("PlanType","Plan Type required");
    
    if(activationDate==null) blException.addException("activationDate","Activation Date required");
    if(expiryDate==null) blException.addException("expiryDate","Expiry Date required");
    if(lastRecordedDate==null) blException.addException("lastRecordedDate","Last recorded Date required");
if(blException.hasExceptions()) throw blException;
    try
  {
  SoftwareLicenseDTO softwareLicenseDTO=new SoftwareLicenseDTOImpl();
  softwareLicenseDTO.setId(id);
  softwareLicenseDTO.setLicenseKey(licenseKey);
  softwareLicenseDTO.setPlanType(planType);
  softwareLicenseDTO.setActivationDate(activationDate);
  softwareLicenseDTO.setExpiryDate(expiryDate);
  softwareLicenseDTO.setLastRecordedDate(lastRecordedDate);
  SoftwareLicenseDAO softwareLicenseDAO=new SoftwareLicenseDAOImpl();
  softwareLicenseDAO.update(softwareLicenseDTO);
}catch(DAOException daoException)
{
    daoException.printStackTrace();
   blException.setGenericException(daoException.getMessage());
   throw blException; 
}
}
public void updateLRDate(java.util.Date date) throws BLException
{
    BLException blException=new BLException();
    if(date==null) 
    {
        blException.setGenericException("Date is null, date required");
        throw blException;
    }
    try
    {
        SoftwareLicenseDAO softwareLicenseDAO=new SoftwareLicenseDAOImpl();
        softwareLicenseDAO.updateLRDate(date);
    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }

}
public SoftwareLicense getLicense() throws BLException
{
    BLException blException=new BLException();
    SoftwareLicense softwareLicense=new SoftwareLicenseImpl();
try
{
    SoftwareLicenseDAO softwareLicenseDAO=new SoftwareLicenseDAOImpl();
    SoftwareLicenseDTO softwareLicenseDTO=softwareLicenseDAO.getLicense();
  softwareLicense.setId(softwareLicenseDTO.getId());
  softwareLicense.setLicenseKey(softwareLicenseDTO.getLicenseKey());
  softwareLicense.setPlanType(softwareLicenseDTO.getPlanType());
  softwareLicense.setActivationDate(softwareLicenseDTO.getActivationDate());
  softwareLicense.setExpiryDate(softwareLicenseDTO.getExpiryDate());
  softwareLicense.setLastRecordedDate(softwareLicenseDTO.getLastRecordedDate());
 return softwareLicense;
}catch(DAOException daoException)
{
    blException.setGenericException(daoException.getMessage());
    throw blException;
}
}
public boolean isPlanActive() throws BLException
{
    BLException blException=new BLException();
    boolean isPlanActive=false;
 try
{
    SoftwareLicenseDAO softwareLicenseDAO=new SoftwareLicenseDAOImpl();
    isPlanActive=softwareLicenseDAO.isPlanActive();
    return isPlanActive;
}catch(DAOException daoException)
{
    return false;
}
}
}