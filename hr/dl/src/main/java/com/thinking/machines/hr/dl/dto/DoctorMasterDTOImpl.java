package com.thinking.machines.hr.dl.dto;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.math.BigDecimal;

public class DoctorMasterDTOImpl implements DoctorMasterDTO
{
    private int doctorId;
    private String doctorName;
    private String degree;
    private String address1;
    private String address2;
    private String emailId;
    private String city;
    private String contactNo;
    private BigDecimal commissionPercentage;

    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public int getDoctorId() { return this.doctorId; }

    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getDoctorName() { return this.doctorName; }

    public void setDegree(String degree) { this.degree = degree; }
    public String getDegree() { return this.degree; }

    // --- NEW FIELDS ---
    public void setAddress1(String address1) { this.address1 = address1; }
    public String getAddress1() { return this.address1; }

    public void setAddress2(String address2) { this.address2 = address2; }
    public String getAddress2() { return this.address2; }

    public void setEmailId(String emailId) { this.emailId = emailId; }
    public String getEmailId() { return this.emailId; }
    // ------------------

    public void setCity(String city) { this.city = city; }
    public String getCity() { return this.city; }

    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public String getContactNo() { return this.contactNo; }

    public void setCommissionPercentage(BigDecimal commissionPercentage) { this.commissionPercentage = commissionPercentage; }
    public BigDecimal getCommissionPercentage() { return this.commissionPercentage; }

    public int compareTo(DoctorMasterDTO other) {
        return this.doctorName.compareToIgnoreCase(other.getDoctorName());
    }

    public boolean equals(Object other) {
        if(!(other instanceof DoctorMasterDTO)) return false;
        DoctorMasterDTO dto = (DoctorMasterDTO) other;
        return this.doctorId == dto.getDoctorId();
    }
}