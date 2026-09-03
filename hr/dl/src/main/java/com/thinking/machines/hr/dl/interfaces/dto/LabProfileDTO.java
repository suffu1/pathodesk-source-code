package com.thinking.machines.hr.dl.interfaces.dto;

import java.io.Serializable;

public interface LabProfileDTO extends Serializable, Comparable<LabProfileDTO>
{
    public void setId(int id);
    public int getId();

    public void setLabName(String labName);
    public String getLabName();
   
   
    public void setAddress(String address);
    public String getAddress();
 
     public void setCity(String city);
    public String getCity();

    public void setState(String state);
    public String getState();


    public void setMobile1(String mobile1);
    public String getMobile1();


    public void setMobile2(String mobile2);
    public String getMobile2();


    public void setEmail(String email);
    public String getEmail();

    public void setOwnerName(String ownerName);
    public String getOwnerName();


    public void setUserName(String userName);
    public String getUserName();

    public void setPassword(String password);
    public String getPassword();

  public void setIsTrialUsed(boolean isTrialUsed);
  public boolean getIsTrialUsed();    

}