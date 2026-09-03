package com.thinking.machines.hr.dl.interfaces.dto;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public interface PatientEntryDTO extends java.io.Serializable,Comparable<PatientEntryDTO>
{
public void setLabNo(int labNO);
public int getLabNo();
public void setTitle(TITLE title);
public TITLE getTitle();
public void setPatientName(String patientName);
public String getPatientName();
public void setAge(int age);
public int getAge();
public void setAgeType(AGE_TYPE ageType);
public AGE_TYPE getAgeType();
public void setGender(GENDER gender);
public GENDER getGender();
public void setMobile(String mobile);
public String getMobile();
public void setDoctorId(int doctorId);
public int getDoctorId();
public void setCollectionDate(Date collectionDate);
public Date getCollectionDate();
public void setReceivedDate(Date receivedDate);
public Date getReceivedDate();
public void setReportingDate(Date reportingDate);
public Date getReportingDate();
public void setSampleType(String sampleType);
public String getSampleType();

public void setTotalCost(BigDecimal totalCost);
public BigDecimal getTotalCost();
public void setExtraCharges(BigDecimal extraCharges);
public BigDecimal getExtraCharges();
public void setDiscountPercentage(int discountPercentage);
public int getDiscountPercentage();
public void setDiscountAmount(BigDecimal discountAmount);
public BigDecimal getDiscountAmount();
public void setNetPayable(BigDecimal netPayable);
public BigDecimal getNetPayable();
public void setAdvance(BigDecimal advance);
public BigDecimal getAdvance();
public void setNetBalance(BigDecimal netBalance);
public BigDecimal getNetBalance();
}