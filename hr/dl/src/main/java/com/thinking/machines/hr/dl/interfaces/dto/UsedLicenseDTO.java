package com.thinking.machines.hr.dl.interfaces.dto;

public interface UsedLicenseDTO extends java.io.Serializable,Comparable<UsedLicenseDTO>
{
public void setId(int id);
public int getId();
public void setLicenseKey(String licenseKey);
public String getLicenseKey();
}