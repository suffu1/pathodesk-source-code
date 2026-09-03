package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.dao.*;
import java.util.*;
public class UsedLicenseManagerImpl implements UsedLicenseManager
{
    private Set<UsedLicense> usedLicenseSet=null;
    private Map<Integer,UsedLicense> idWiseUsedLicenseMap=null;
    private static UsedLicenseManager usedLicenseManager=null;
    private UsedLicenseManagerImpl() throws BLException
    {
        populateDataStructure();
    }
    public void populateDataStructure() throws BLException
    {
usedLicenseSet=new TreeSet<>();
idWiseUsedLicenseMap=new HashMap<>();
    try
    {
        UsedLicenseDAO usedLicenseDAO=new UsedLicenseDAOImpl();
        Set<UsedLicenseDTO> usedLicenseDTOSet=usedLicenseDAO.getUsedLicense();

        UsedLicense usedLicense=null;
        for(UsedLicenseDTO usedLicenseDTO: usedLicenseDTOSet)
        {
usedLicense=new UsedLicenseImpl();
usedLicense.setId(usedLicenseDTO.getId());
usedLicense.setLicenseKey(usedLicenseDTO.getLicenseKey());
usedLicenseSet.add(usedLicense);
idWiseUsedLicenseMap.put(usedLicense.getId(),usedLicense);
        }
    }catch(DAOException daoException)
    {
        daoException.printStackTrace();
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }

    }
    public static UsedLicenseManager getUsedLicenseManager() throws BLException
{
    if(usedLicenseManager==null) usedLicenseManager=new UsedLicenseManagerImpl();
    return usedLicenseManager;
}
    public void addUsedLicense(UsedLicense usedLicense) throws BLException
    {
        BLException blException=new BLException();
        if(usedLicense==null)
        {
            blException.setGenericException("usedLicense is null");
            throw blException;
        }
        String licenseKey=usedLicense.getLicenseKey();
        if(licenseKey==null) blException.setGenericException("License key is null");
        licenseKey=licenseKey.trim();
        if(licenseKey.length()==0) blException.setGenericException("Length of license key is zero");
        try
        {
            UsedLicenseDTO usedLicenseDTO=new UsedLicenseDTOImpl();
            UsedLicenseDAO usedLicenseDAO=new UsedLicenseDAOImpl();
            usedLicenseDTO.setLicenseKey(licenseKey);
            usedLicenseDAO.add(usedLicenseDTO);
            usedLicense.setId(usedLicenseDTO.getId());
        }catch(DAOException daoException)
        {
            daoException.printStackTrace();
            blException.setGenericException(daoException.getMessage());
            throw blException;
        }
    }
    public void updateUsedLicense(UsedLicense usedLicense) throws BLException
    {
        BLException blException=new BLException();
        blException.setGenericException("Not Yet Implemented");
        throw blException;
    }
    public Set<UsedLicense> getUsedLicense() throws BLException
    {
        Set<UsedLicense> usedLicenseSetToReturn=new TreeSet<>();
        UsedLicense usedLicense=null;
for(UsedLicense blUsedLicense: usedLicenseSet)
{
usedLicense=new UsedLicenseImpl();
usedLicense.setId(blUsedLicense.getId());
usedLicense.setLicenseKey(blUsedLicense.getLicenseKey());
usedLicenseSetToReturn.add(usedLicense);
}
return usedLicenseSetToReturn;
    }
}