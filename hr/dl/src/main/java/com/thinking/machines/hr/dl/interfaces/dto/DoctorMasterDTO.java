package com.thinking.machines.hr.dl.interfaces.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public interface DoctorMasterDTO extends Serializable, Comparable<DoctorMasterDTO>
{
    public void setDoctorId(int doctorId);
    public int getDoctorId();

    public void setDoctorName(String doctorName);
    public String getDoctorName();

    public void setDegree(String degree);
    public String getDegree();

    // --- NEW FIELDS ---
    public void setAddress1(String address1);
    public String getAddress1();

    public void setAddress2(String address2);
    public String getAddress2();

    public void setEmailId(String emailId);
    public String getEmailId();
    // ------------------

    public void setCity(String city);
    public String getCity();

    public void setContactNo(String contactNo);
    public String getContactNo();

    public void setCommissionPercentage(BigDecimal commissionPercentage);
    public BigDecimal getCommissionPercentage();
}