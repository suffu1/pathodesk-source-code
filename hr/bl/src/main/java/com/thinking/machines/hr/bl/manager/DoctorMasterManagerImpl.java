
package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.math.*;
public class DoctorMasterManagerImpl implements DoctorMasterManager
{
private Map<Integer,DoctorMaster> doctorIdWiseDoctorMasterMap=null;
private Map<String,DoctorMaster> contactNoWiseDoctorMasterMap=null;
private Set<DoctorMaster> doctorMasterSet=null;
private static DoctorMasterManager doctorMasterManager=null;
private List<DoctorMasterUpdateListener> listeners;
private DoctorMasterManagerImpl() throws BLException
{
populateDataStructures();
}
public void populateDataStructures() throws BLException
{
    listeners=new ArrayList<>();
doctorIdWiseDoctorMasterMap=new HashMap<>();
 contactNoWiseDoctorMasterMap=new HashMap<>();
doctorMasterSet=new TreeSet<>();
try
{
DoctorMasterDAO doctorMasterDAO=new DoctorMasterDAOImpl();
List<DoctorMasterDTO> dlDoctorMasterDTOList=doctorMasterDAO.getAll();
dlDoctorMasterDTOList.forEach((DLDoctorMasterDTO)->{
    DoctorMaster doctorMaster=new DoctorMasterImpl();
doctorMaster.setDoctorId(DLDoctorMasterDTO.getDoctorId());
doctorMaster.setDoctorName(DLDoctorMasterDTO.getDoctorName());
doctorMaster.setDegree(DLDoctorMasterDTO.getDegree());
doctorMaster.setAddress1(DLDoctorMasterDTO.getAddress1());
doctorMaster.setAddress2(DLDoctorMasterDTO.getAddress2());
doctorMaster.setEmailId(DLDoctorMasterDTO.getEmailId());
doctorMaster.setContactNo(DLDoctorMasterDTO.getContactNo());
doctorMaster.setCommissionPercentage(DLDoctorMasterDTO.getCommissionPercentage());
doctorMaster.setCity(DLDoctorMasterDTO.getCity());


doctorIdWiseDoctorMasterMap.put(doctorMaster.getDoctorId(),doctorMaster);
contactNoWiseDoctorMasterMap.put(doctorMaster.getContactNo(),doctorMaster);
doctorMasterSet.add(doctorMaster);
});
}catch(DAOException daoException)
{
BLException blException=new BLException();
blException.setGenericException(daoException.getMessage());
throw blException; 
}
}

public static DoctorMasterManager getDoctorMasterManager() throws BLException
{
    if(doctorMasterManager==null)doctorMasterManager=new DoctorMasterManagerImpl();
    return doctorMasterManager;
}
public void addDoctorMaster(DoctorMaster doctorMaster) throws BLException
{
    BLException blException;
    blException=new BLException();
    if(doctorMaster==null)
    {
        blException.setGenericException("doctorMaster is null");
        throw blException;
    }
int doctorId=doctorMaster.getDoctorId();
String doctorName=doctorMaster.getDoctorName();
String degree=doctorMaster.getDegree();
String address1=doctorMaster.getAddress1();
String address2=doctorMaster.getAddress2();
String emailId=doctorMaster.getEmailId();
String city=doctorMaster.getCity();
String contactNo=doctorMaster.getContactNo();
BigDecimal commissionPercentage=doctorMaster.getCommissionPercentage();
    if(doctorId!=0) blException.addException("doctorId","doctor Id should be zero");
    if(doctorName==null) blException.addException("doctorName","doctor name required");
    else
    {
doctorName=doctorName.trim();
    if(doctorName.length()==0) blException.addException("doctorName","doctor name required");
    }
    if(degree!=null)
    {
        degree=degree.trim();
        if(degree.length()==0) degree=null;
    }
    if(address1!=null)
    {
        address1=address1.trim();
        if(address1.length()==0) address1=null;
    }
    if(emailId!=null)
    {
        emailId=emailId.trim();
       if(emailId.length()==0) emailId=null;
    }
    if(city!=null)
    {
        city=city.trim();
        if(city.length()==0) city=null;
    }
if(contactNo!=null)
    {
        contactNo=contactNo.trim();
        if(contactNo.length()==0) contactNo=null;
       else if(contactNo.length()!=10) blException.addException("contactNo","contact No should be be of 10 digit");
    }
    if(commissionPercentage!=null)
    {
        if(commissionPercentage.signum()==-1) blException.addException("commissionPercentage","commission percentage can't be null");
    }
    if(blException.hasExceptions())
    {
        throw blException;
    }
    try
    {
DoctorMasterDTO doctorMasterDTO=new DoctorMasterDTOImpl();
doctorMasterDTO.setDoctorName(doctorName);
doctorMasterDTO.setDegree(degree);
doctorMasterDTO.setAddress1(address1);
doctorMasterDTO.setAddress2(address2);
doctorMasterDTO.setEmailId(emailId);
doctorMasterDTO.setCity(city);
doctorMasterDTO.setContactNo(contactNo);
doctorMasterDTO.setCommissionPercentage(commissionPercentage);


DoctorMasterDAO doctorMasterDAO=new DoctorMasterDAOImpl();
doctorMasterDAO.add(doctorMasterDTO);
doctorId=doctorMasterDTO.getDoctorId();

DoctorMaster dsDoctorMaster=new DoctorMasterImpl();
dsDoctorMaster.setDoctorId(doctorId);  
dsDoctorMaster.setDoctorName(doctorName);
dsDoctorMaster.setDegree(degree);
dsDoctorMaster.setAddress1(address1);
dsDoctorMaster.setAddress2(address2);
dsDoctorMaster.setEmailId(emailId);
dsDoctorMaster.setCity(city);
dsDoctorMaster.setContactNo(contactNo);
dsDoctorMaster.setCommissionPercentage(commissionPercentage);


doctorIdWiseDoctorMasterMap.put(dsDoctorMaster.getDoctorId(),dsDoctorMaster);
contactNoWiseDoctorMasterMap.put(dsDoctorMaster.getContactNo(),dsDoctorMaster);
doctorMasterSet.add(dsDoctorMaster);
for(DoctorMasterUpdateListener listener:listeners)
{
    listener.onDoctorUpdated();
}
    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
    }
}
 public void updateDoctorMaster(DoctorMaster doctorMaster) throws BLException
{

    BLException blException;
    blException=new BLException();
    if(doctorMaster==null)
    {
        blException.setGenericException("doctorMaster is null");
        throw blException;
    }
int doctorId=doctorMaster.getDoctorId();
String doctorName=doctorMaster.getDoctorName();
String degree=doctorMaster.getDegree();
String address1=doctorMaster.getAddress1();
String address2=doctorMaster.getAddress2();
String emailId=doctorMaster.getEmailId();
String city=doctorMaster.getCity();
String contactNo=doctorMaster.getContactNo();
BigDecimal commissionPercentage=doctorMaster.getCommissionPercentage();
    if(doctorId<=0) blException.addException("doctorId","Invalid doctor id");
    if(doctorName==null) blException.addException("doctorName","doctor name required");
    else
    {
doctorName=doctorName.trim();
    if(doctorName.length()==0) blException.addException("doctorName","doctor name required");
    }
    if(degree!=null)
    {
        degree=degree.trim();
        if(degree.length()==0) degree=null;
    }
    if(address1!=null)
    {
        address1=address1.trim();
        if(address1.length()==0) address1=null;
    }
    if(emailId!=null)
    {
        emailId=emailId.trim();
       if(emailId.length()==0) emailId=null;
    }
    if(city!=null)
    {
        city=city.trim();
        if(city.length()==0) city=null;
    }
if(contactNo!=null)
    {
        contactNo=contactNo.trim();
        if(contactNo.length()==0) contactNo=null;
        if(contactNo.length()!=10) blException.addException("contactNo","contact No should be be of 10 digit");
    }
    if(commissionPercentage!=null)
    {
        if(commissionPercentage.signum()==-1) blException.addException("commissionPercentage","commission percentage can't be null");
    }
    if(blException.hasExceptions()) throw blException;
try
{
    DoctorMasterDTO doctorMasterDTO=new DoctorMasterDTOImpl();
    doctorMasterDTO.setDoctorId(doctorId);
    doctorMasterDTO.setDoctorName(doctorName);
    doctorMasterDTO.setAddress1(address1);
    doctorMasterDTO.setAddress2(address2);
    doctorMasterDTO.setDegree(degree);
    doctorMasterDTO.setEmailId(emailId);
    doctorMasterDTO.setContactNo(contactNo);
    doctorMasterDTO.setCommissionPercentage(commissionPercentage);

DoctorMasterDAO doctorMasterDAO=new DoctorMasterDAOImpl();
if(!doctorMasterDAO.doctorIdExists(doctorId)) 
{
    blException.setGenericException("Invalid doctor Id "+doctorId+" doctor Id cannot exists");
    throw blException;
}
doctorMasterDAO.update(doctorMasterDTO);

DoctorMaster dlDoctorMaster=new DoctorMasterImpl();
    dlDoctorMaster.setDoctorId(doctorId);
    dlDoctorMaster.setDoctorName(doctorName);
    dlDoctorMaster.setAddress1(address1);
    dlDoctorMaster.setAddress2(address2);
    dlDoctorMaster.setDegree(degree);
    dlDoctorMaster.setEmailId(emailId);
    dlDoctorMaster.setContactNo(contactNo);
    dlDoctorMaster.setCommissionPercentage(commissionPercentage);
if(dlDoctorMaster.getContactNo()!=null)
{
    contactNoWiseDoctorMasterMap.remove(dlDoctorMaster.getContactNo());
   }
      doctorIdWiseDoctorMasterMap.remove(dlDoctorMaster.getDoctorId());
     doctorMasterSet.remove(dlDoctorMaster);
if(dlDoctorMaster.getContactNo()!=null)
  {
    contactNoWiseDoctorMasterMap.put(dlDoctorMaster.getContactNo(),dlDoctorMaster);
   }
    doctorIdWiseDoctorMasterMap.put(dlDoctorMaster.getDoctorId(),dlDoctorMaster);
    doctorMasterSet.add(dlDoctorMaster);
}catch(DAOException daoException)
{
blException.setGenericException(daoException.getMessage());
throw blException;
}
}
    public void deleteDoctorMaster(int doctorId) throws BLException
{
    BLException blException=new BLException();
if(doctorId<=0) throw new DAOException("invalid doctor Id :"+doctorId);
try
{
    
DoctorMasterDAO doctorMasterDAO=new DoctorMasterDAOImpl();
if(!doctorMasterDAO.doctorIdExists(doctorId)) 
{
    blException.setGenericException("Invalid doctor Id "+doctorId+" doctor Id cannot exists");
    throw blException;
}
doctorMasterDAO.delete(doctorId);

  if(doctorIdWiseDoctorMasterMap.get(doctorId).getContactNo()!=null)
  {
    contactNoWiseDoctorMasterMap.remove(doctorIdWiseDoctorMasterMap.get(doctorId).getContactNo());
   }
doctorIdWiseDoctorMasterMap.remove(doctorId);
  
 doctorMasterSet.remove(doctorIdWiseDoctorMasterMap.get(doctorId));

}catch(DAOException daoException)
{
blException.setGenericException(daoException.getMessage());
throw blException;
}
}
    
    public List<DoctorMaster> DSGetAll() throws BLException
{
    List<DoctorMaster> doctorMasterList=new ArrayList();
    doctorMasterSet.forEach((d)->{
        DoctorMaster doctorMaster=new DoctorMasterImpl();
        doctorMaster.setDoctorId(d.getDoctorId());
        doctorMaster.setDoctorName(d.getDoctorName());
        doctorMaster.setDegree(d.getDegree());
        doctorMaster.setAddress1(d.getAddress1());
        doctorMaster.setAddress2(d.getAddress2());
        doctorMaster.setEmailId(d.getEmailId());
        doctorMaster.setCity(d.getCity());
        doctorMaster.setContactNo(d.getContactNo());
        doctorMaster.setCommissionPercentage(d.getCommissionPercentage());
        doctorMasterList.add(doctorMaster);
    });
return doctorMasterList;
}
public DoctorMaster getByContactNo(String contactNo) throws BLException
{
    BLException blException;
    blException=new BLException();
    if(contactNo==null) 
    {
        blException.setGenericException("contact no. required");
        throw blException;
    }
    contactNo=contactNo.trim();
    if(contactNo.length()!=10) 
{
       blException.setGenericException("contact no should be of 10 digit");
        throw blException; 
}
DoctorMaster doctorMaster=new DoctorMasterImpl();
DoctorMaster d=contactNoWiseDoctorMasterMap.get(contactNo);
if(d==null) 
{
blException.setGenericException("Invalid contact No :"+contactNo);
throw blException;
}
        doctorMaster.setDoctorId(d.getDoctorId());
        doctorMaster.setDoctorName(d.getDoctorName());
        doctorMaster.setDegree(d.getDegree());
        doctorMaster.setAddress1(d.getAddress1());
        doctorMaster.setAddress2(d.getAddress2());
        doctorMaster.setEmailId(d.getEmailId());
        doctorMaster.setCity(d.getCity());
        doctorMaster.setContactNo(d.getContactNo());
        doctorMaster.setCommissionPercentage(d.getCommissionPercentage());

return doctorMaster;

}
    public DoctorMaster DSGetByDoctorId(int doctorId) throws BLException
{
   BLException blException;
    blException=new BLException();
    if(doctorId<=0) 
    {
        blException.setGenericException("doctor Id required");
        throw blException;
    }
DoctorMaster doctorMaster=new DoctorMasterImpl();
DoctorMaster d=doctorIdWiseDoctorMasterMap.get(doctorId);
if(d==null) 
{
blException.setGenericException("Invalid doctor Id :"+doctorId);
throw blException;
}
        doctorMaster.setDoctorId(d.getDoctorId());
        doctorMaster.setDoctorName(d.getDoctorName());
        doctorMaster.setDegree(d.getDegree());
        doctorMaster.setAddress1(d.getAddress1());
        doctorMaster.setAddress2(d.getAddress2());
        doctorMaster.setEmailId(d.getEmailId());
        doctorMaster.setCity(d.getCity());
        doctorMaster.setContactNo(d.getContactNo());
        doctorMaster.setCommissionPercentage(d.getCommissionPercentage());

return doctorMaster;
}
       public boolean DSContactNoExists(String contactNo)throws BLException
{
BLException blException=new BLException();
    if(contactNo==null) 
    {
        blException.setGenericException("contact no. required");
        throw blException;
    }
    contactNo=contactNo.trim();
    if(contactNo.length()!=10) 
{
       blException.setGenericException("contact no should be of 10 digit");
        throw blException; 
}
return contactNoWiseDoctorMasterMap.containsKey(contactNo);
}
public boolean DSDoctorIdExists(int doctorId) throws BLException
{
   BLException blException;
    blException=new BLException();
    if(doctorId<=0) 
    {
        blException.setGenericException("doctor Id required");
        throw blException;
    }
    return doctorIdWiseDoctorMasterMap.containsKey(doctorId);
    }

 public void addDoctorUpdateListener(DoctorMasterUpdateListener listener)
 {
listeners.add(listener);
 }
}