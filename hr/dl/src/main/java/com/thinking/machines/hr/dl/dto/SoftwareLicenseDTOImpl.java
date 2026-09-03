package com.thinking.machines.hr.dl.dto;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.util.*;
public class  SoftwareLicenseDTOImpl implements SoftwareLicenseDTO 
{
    private int id;
    private String licenseKey;
    private String planType;
    private Date activationDate;
    private Date expiryDate;
    private Date lastRecordedDate;
    public SoftwareLicenseDTOImpl()
    {
        this.id=0;
        this.licenseKey="";
        this.planType="";
        this.activationDate=null;
        this.expiryDate=null;
        this.lastRecordedDate=null;
    }
    public void setId(int id)
{
    this.id=id;
}
    public int getId()
{
    return this.id;
}
    public void setLicenseKey(String licenseKey)
    {
        this.licenseKey=licenseKey;
    }
    public String getLicenseKey()
    {
        return this.licenseKey;
    }
    public void setPlanType(String planType)
    {
        this.planType=planType;
    }
    public String getPlanType()
    {
        return this.planType;
    }
    public void setActivationDate(Date activationDate)
    {
        this.activationDate=activationDate;
    }
    public Date getActivationDate()
    {
        return this.activationDate;
    }
    public void setExpiryDate(Date expiryDate)
    {
        this.expiryDate=expiryDate;
    }
    public Date getExpiryDate()
    {
        return this.expiryDate;
    }
    public void setLastRecordedDate(Date lastRecordedDate)
    {
        this.lastRecordedDate=lastRecordedDate;
    }
    public Date getLastRecordedDate()
    {
        return this.lastRecordedDate;
    }
}

