package com.thinking.machines.hr.bl.interfaces.pojo;

public interface UsedLicense extends java.io.Serializable,Comparable<UsedLicense>
{
public void setId(int id);
public int getId();
public void setLicenseKey(String licenseKey);
public String getLicenseKey();
}