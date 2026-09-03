package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;
public interface UsedLicenseManager
{
    public void addUsedLicense(UsedLicense usedLicense) throws BLException;
    public void updateUsedLicense(UsedLicense usedLicense) throws BLException;
    public Set<UsedLicense> getUsedLicense() throws BLException;
}