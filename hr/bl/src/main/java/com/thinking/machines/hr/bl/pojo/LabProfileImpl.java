package com.thinking.machines.hr.bl.pojo;
import com.thinking.machines.hr.bl.interfaces.pojo.*;

public class LabProfileImpl implements LabProfile
{
    private int id;
    private String labName;
    private String address;
    private String city;
    private String state;
    private String mobile1;
    private String mobile2;
    private String email;
    private String ownerName;
    private String username;
    private String password;
    private boolean isTrialUsed;

    // Constructors
    public LabProfileImpl() {
        this.id = 0;
        this.labName = "";
        this.address = "";
        this.city = "";
        this.state="";
        this.mobile1 = "";
        this.mobile2 = "";
        this.email = "";
        this.ownerName = "";
        this.username = "";
        this.password = "";
        this.isTrialUsed=false;
    }

    // Getters and Setters
    public void setId(int id) { this.id = id; }
    public int getId() { return this.id; }

    public void setLabName(String labName) { this.labName = labName; }
    public String getLabName() { return this.labName; }

    public void setAddress(String address) { this.address = address; }
    public String getAddress() { return this.address; }

    public void setCity(String city) { this.city = city; }
    public String getCity() { return this.city; }


    public void setState(String state) { this.state = state; }
    public String getState() { return this.state; }

    public void setMobile1(String mobile1) { this.mobile1 = mobile1; }
    public String getMobile1() { return this.mobile1; }

public void setMobile2(String mobile2) { this.mobile2 = mobile2; }
    public String getMobile2() { return this.mobile2; }

public void setEmail(String email)
{
    this.email=email;
}
public String getEmail()
{
  return this.email;
}
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getOwnerName() { return this.ownerName; }

    public void setUserName(String username) { this.username = username; }
    public String getUserName() { return this.username; }

    public void setPassword(String password) { this.password = password; }
    public String getPassword() { return this.password; }


    public void setIsTrialUsed(boolean isTrialUsed)
    {
        this.isTrialUsed=isTrialUsed;
    }
    public boolean getIsTrialUsed()
    {
        return this.isTrialUsed;
    }
    // Comparable Implementation (Sorting by ID)
    public int compareTo(LabProfile other) {
        return this.id - other.getId();
    }

    // Equals Implementation
    public boolean equals(Object other) {
        if (!(other instanceof LabProfile)) return false;
        LabProfile labProfile = (LabProfile) other;
        return this.id == labProfile.getId();
    }
    public int hashCode()
    {
        return this.id;
    }
}