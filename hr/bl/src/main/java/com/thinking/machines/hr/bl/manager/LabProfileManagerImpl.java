package com.thinking.machines.hr.bl.manager;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;

import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.bl.pojo.*;
import java.util.*;

public class LabProfileManagerImpl implements LabProfileManager
{
    private Map<Integer,LabProfile> idWiseLabProfileMap = null;
    private Map<String,LabProfile> emailWiseLabProfileMap = null;
    private Map<String,LabProfile> userNameWiseLabProfileMap = null;
    private Set<LabProfile> labProfileSet = null;
    
    // Yahan static lagana zaroori hai Singleton ke liye
    private static LabProfileManager labProfileManager = null;

    private LabProfileManagerImpl() throws BLException
    {
        populateDataStructures();
    }
    private void populateDataStructures() throws BLException
    {
        idWiseLabProfileMap = new HashMap<>();
        emailWiseLabProfileMap = new HashMap<>();
        
        // FIX 1: 'private' hataya aur sirf variable name use kiya
        userNameWiseLabProfileMap = new HashMap<>();
        
        // FIX 2: HashMap ki jagah HashSet kiya
        labProfileSet = new HashSet<>(); 

        
    }

    // FIX 4: Method ko static banaya taaki bahar se directly call ho sake
    public static LabProfileManager getLabProfileManager() throws BLException
    {                               
        if(labProfileManager == null) labProfileManager = new LabProfileManagerImpl();
        return labProfileManager;
    }

    public void add(LabProfile labProfile) throws BLException
    {
        BLException blException=new BLException();
        if(labProfile==null) 
        {
            blException.setGenericException("Lab profile is null");
            throw blException;
        }
        String labName=labProfile.getLabName();
        String address=labProfile.getAddress();
        String city=labProfile.getCity();
        String state=labProfile.getState();
        String mobile1=labProfile.getMobile1();
        String mobile2=labProfile.getMobile2();
        String email=labProfile.getEmail();
        String ownerName=labProfile.getOwnerName();
        String userName=labProfile.getUserName();
        String password=labProfile.getPassword();
        if(labProfile==null) blException.addException("labProfile","Lab profile is null");
        
        
        
        if(labName==null) blException.addException("labName","Lab Name is null");
        else
        {
            labName=labName.trim();
            if(labName.length()==0) blException.addException("labName","Lab Name required");
        }
        if(address==null) blException.addException("address","Address is null");
        else
        {
            address=address.trim();
            if(address.length()==0) blException.addException("address","Address required");
            
        }
        
        if(city==null) blException.addException("city","City is null");
        else
        {
            city=city.trim();
            if(city.length()==0) blException.addException("city","City required");
        }
        
        if(state==null) blException.addException("state","State is null");
        else
        {
            state=state.trim();
            if(state.length()==0) blException.addException("state","State required");
        }
        
        if(mobile1==null) blException.addException("mobile1","Mobile 1 is null");
        else
        {
            mobile1=mobile1.trim();
            if(mobile1.length()==0)blException.addException("mobile1","Mobile 1. required");
            else
            if(mobile1.length()!=10) blException.addException("mobile1","Mobile 1. should be of 10 of digit");
        }
        if(mobile2==null) blException.addException("mobile2","Mobile 2. is null");
        else
        {
            mobile2=mobile2.trim();
                        if(mobile2.length()!=0 && mobile2.length()!=10) blException.addException("mobile2","Mobile 2. should be of 10 of digit");

        }



        if(email==null) blException.addException("email","Email is null");
        else
        {
            email=email.trim();
if(email.length()==0)blException.addException("email","Email required");
        if(email.contains("@")==false) blException.addException("email","Please enter Valid email");
        }



if(ownerName==null) blException.addException("ownerName","Owner Name is null");
        else
        {
            ownerName=ownerName.trim();
            if(ownerName.length()==0) blException.addException("ownerName","Owner Name required");
        }
        if(userName==null) blException.addException("userName","User Nameis null");
        else
        {
            userName=userName.trim();
            if(userName.length()==0) blException.addException("userName","User Name required");
        }
        if(password==null) blException.addException("password","password is null");
        else
        {
            password=password.trim();
            if(password.length()==0) blException.addException("password","password required");
        }
        if(blException.hasExceptions())throw blException;
    try
    {
        LabProfileDTO labProfileDTO=new LabProfileDTOImpl();
        labProfileDTO.setLabName(labName);
        labProfileDTO.setAddress(address);
        labProfileDTO.setCity(city);
        labProfileDTO.setState(state);
        labProfileDTO.setMobile1(mobile1);
        labProfileDTO.setMobile2(mobile2);
        labProfileDTO.setEmail(email);
        labProfileDTO.setOwnerName(ownerName);
        labProfileDTO.setUserName(userName);
        labProfileDTO.setPassword(password);

LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
labProfileDAO.add(labProfileDTO);
labProfile.setId(labProfileDTO.getId());

    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }
    
    // Edit Profile ya Change Password ke liye
    public void update(LabProfile labProfile) throws BLException 
    {
        BLException blException = new BLException();
        if(labProfile==null)
        {
            blException.setGenericException("Lab Profile is null");
            throw blException;
        }
        int id=labProfile.getId();
        String labName=labProfile.getLabName();
        String address=labProfile.getAddress();
        String city=labProfile.getCity();
        String state=labProfile.getState();
        String mobile1=labProfile.getMobile1();
        String mobile2=labProfile.getMobile2();
        String email=labProfile.getEmail();
        String ownerName=labProfile.getOwnerName();
        String userName=labProfile.getUserName();
        String password=labProfile.getPassword();

if(id==0) 
{
blException.setGenericException("Lab id is required");
throw blException;
}
        if(labName==null) blException.addException("labName","Lab Name is null");
        else
        {
            labName=labName.trim();
            if(labName.length()==0) blException.addException("labName","Lab Name required");
        }
        if(address==null) blException.addException("address","Address is null");
        else
        {
            address=address.trim();
            if(address.length()==0) blException.addException("address","Address required");
            
        }
        
        if(city==null) blException.addException("city","City is null");
        else
        {
            city=city.trim();
            if(city.length()==0) blException.addException("city","City required");
        }
        
        if(state==null) blException.addException("state","State is null");
        else
        {
            state=state.trim();
            if(state.length()==0) blException.addException("state","State required");
        }
        
        if(mobile1==null) blException.addException("mobile1","Mobile 1 is null");
        else
        {
            mobile1=mobile1.trim();
            if(mobile1.length()==0)blException.addException("mobile1","Mobile 1. required");
            else
            if(mobile1.length()!=10) blException.addException("mobile1","Mobile 1. should be of 10 of digit");
        }
        if(mobile2==null) mobile2="";
        else
        {
            mobile2=mobile2.trim();
                        if(mobile2.length()!=0 && mobile2.length()!=10) blException.addException("mobile2","Mobile 2. should be of 10 of digit");

        }



        if(email==null) blException.addException("email","Email is null");
        else
        {
            email=email.trim();
if(email.length()==0)blException.addException("email","Email required");
        }



if(ownerName==null) blException.addException("ownerName","Owner Name is null");
        else
        {
            ownerName=ownerName.trim();
            if(ownerName.length()==0) blException.addException("ownerName","Owner Name required");
        }
        if(userName==null) blException.addException("userName","User Nameis null");
        else
        {
            userName=userName.trim();
            if(userName.length()==0) blException.addException("userName","User Name required");
        }
        if(password==null) blException.addException("password","password is null");
        else
        {
            password=password.trim();
            if(password.length()==0) blException.addException("password","password required");
        }
        if(blException.hasExceptions())throw blException;
        try
        {
            LabProfileDTO labProfileDTO=new LabProfileDTOImpl();
            labProfileDTO.setId(id);
            labProfileDTO.setLabName(labName);
            labProfileDTO.setAddress(address);
            labProfileDTO.setCity(city);
            labProfileDTO.setState(state);
            labProfileDTO.setMobile1(mobile1);
            labProfileDTO.setMobile2(mobile2);
            labProfileDTO.setEmail(email);
            labProfileDTO.setOwnerName(ownerName);
            labProfileDTO.setUserName(userName);
            labProfileDTO.setPassword(password);
LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
labProfileDAO.update(labProfileDTO);
        }catch(DAOException daoException)
        {
         blException.setGenericException(daoException.getMessage());
         throw blException;
        }
    }
    
        public void changePassword(String currentPassword,String newPassword) throws BLException
        {
            BLException blException=new BLException();
            if(currentPassword==null) blException.addException("currentPassword","Current password is null");
            currentPassword=currentPassword.trim();
            if(currentPassword.length()==0) blException.addException("currentPassword","Current password is required");


            if(newPassword==null) blException.addException("newPassword","new password is null");
            newPassword=newPassword.trim();
            if(newPassword.length()==0) blException.addException("newPassword","new password is required");
            if(blException.hasExceptions()) throw blException;
            try
            {
                LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
                labProfileDAO.changePassword(currentPassword,newPassword);
            }catch(DAOException daoException)
            {
                blException.setGenericException(daoException.getMessage());
                throw blException;
            }
        }
    public LabProfile getProfile() throws BLException
    {
        BLException blException=new BLException();
        LabProfileDTO dslabProfile=null;
        LabProfile labProfile=null;
        try
        {
    LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
dslabProfile=labProfileDAO.getProfile();

        if(dslabProfile!=null)
        {
labProfile=new LabProfileImpl();
            labProfile.setId(dslabProfile.getId());
    labProfile.setLabName(dslabProfile.getLabName());
    labProfile.setAddress(dslabProfile.getAddress());
    labProfile.setCity(dslabProfile.getCity());
    labProfile.setState(dslabProfile.getState());
    labProfile.setMobile1(dslabProfile.getMobile1());
    labProfile.setMobile2(dslabProfile.getMobile2());
    labProfile.setEmail(dslabProfile.getEmail());
    labProfile.setOwnerName(dslabProfile.getOwnerName());
    labProfile.setUserName(dslabProfile.getUserName());
    labProfile.setPassword(dslabProfile.getPassword());
 return labProfile;
        }else
{
    blException.setGenericException("Please login and authenticate than try again");
    throw blException;
}
        }catch(DAOException daoException)
        {
blException.setGenericException(daoException.getMessage());
throw blException;
        }
    }
    public LabProfile loadDataInMaps(String userName,String password) throws BLException
    {
        LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
        LabProfile labProfile=null;
 try
 {
    if(authenticate(userName,password))
 {
    labProfile=new LabProfileImpl();
    LabProfileDTO labProfileDTO=labProfileDAO.getProfile();
    labProfile.setId(labProfileDTO.getId());
    labProfile.setLabName(labProfileDTO.getLabName());
    labProfile.setAddress(labProfileDTO.getAddress());
    labProfile.setCity(labProfileDTO.getCity());
    labProfile.setState(labProfileDTO.getState());
    labProfile.setMobile1(labProfileDTO.getMobile1());
    labProfile.setMobile2(labProfileDTO.getMobile2());
    labProfile.setEmail(labProfileDTO.getEmail());
    labProfile.setOwnerName(labProfileDTO.getOwnerName());
    labProfile.setUserName(labProfileDTO.getUserName());
    labProfile.setPassword(labProfileDTO.getPassword());

        idWiseLabProfileMap.put(labProfile.getId(),labProfile);
        emailWiseLabProfileMap.put(labProfile.getEmail(),labProfile);
        userNameWiseLabProfileMap.put(labProfile.getUserName(),labProfile);
        labProfileSet.add(labProfile); 
    return labProfile;
 }
 return null;
 }catch(DAOException daoException)
    {
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
    }
    
    // Check karne ke liye ki software pehli baar khula hai ya nahi (Registration form dikhayein ya Login?)
    public boolean isProfileExists() throws BLException
    {
        BLException blException = new BLException();
        blException.setGenericException("Not Yet Implemented");
        throw blException;
    }
    public void updateTrialUsed(boolean isTrialUsed) throws BLException
    {
        System.out.println("hello me yaha agaya upateTrial used me");
        LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
        labProfileDAO.updateTrialUsed(isTrialUsed);
    }
    public boolean isTrialUsed() throws BLException
    {
        LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
        return labProfileDAO.isTrialUsed();
    }
    // Login check karne ke liye
    public boolean authenticate(String userName, String password) throws BLException
    {
        BLException blException=new BLException();
     if(userName==null)
     {
      blException.setGenericException("User name is null");
      throw blException;
     }
     else
     {
        userName=userName.trim();
        if(userName.length()==0) 
        {
        blException.setGenericException("User name required");
        throw blException;
        }
     }
     if(password==null) 
     {
        blException.setGenericException("password is null");
     throw blException;
     }
     else
     {
        password=password.trim();
        if(password.length()==0) 
        {
            blException.setGenericException("password required");
        throw blException;
        }
     }
        LabProfileDAO labProfileDAO=new LabProfileDAOImpl();
        try
        {
if(labProfileDAO.isProfileExists()==false)
{
    blException.setGenericException("Lab profile is not exists, please create profile first to login");
    throw blException;
}
if(labProfileDAO.isUserNameExists(userName)==false)
{
    blException.setGenericException("user Name is not exists, please enter valid user name");
    throw blException;
}
System.out.println("hello guys ");
boolean authenticate=labProfileDAO.authenticate(userName,password);
        if(authenticate==false)
        {
            blException.setGenericException("Invalid password, please enter valid password");
            throw blException;
        }
 return authenticate;
        }catch(DAOException daoException)
        {
             blException.setGenericException(daoException.getMessage());
        throw blException;
        }
    }
}   