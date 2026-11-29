package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;
public interface SoftwareLicenseManager
{
public void addLicense(SoftwareLicense softwareLicense) throws BLException;
public void updateLicense(SoftwareLicense  softwareLicense) throws BLException;
public void updateLRDate(java.util.Date date) throws BLException;
public boolean licenseExists() throws BLException;
public SoftwareLicense getLicense() throws BLException;
public boolean isPlanActive() throws BLException;
}