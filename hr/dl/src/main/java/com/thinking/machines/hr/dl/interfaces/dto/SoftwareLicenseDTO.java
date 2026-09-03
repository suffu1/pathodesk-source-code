package com.thinking.machines.hr.dl.interfaces.dto;
import java.util.*;
public interface SoftwareLicenseDTO 
{
    public void setId(int id);
    public int getId();
    public void setLicenseKey(String licenseKey);
    public String getLicenseKey();
    public void setPlanType(String planType);
    public String getPlanType();
    public void setActivationDate(Date activationDate);
    public Date getActivationDate();
    public void setExpiryDate(Date expiryDate);
    public Date getExpiryDate();
    public void setLastRecordedDate(Date lastRecordedDate);
    public Date getLastRecordedDate();
}

