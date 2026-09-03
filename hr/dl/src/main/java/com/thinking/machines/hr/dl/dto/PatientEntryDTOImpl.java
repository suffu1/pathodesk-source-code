package com.thinking.machines.hr.dl.dto;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public class PatientEntryDTOImpl implements PatientEntryDTO
{
private int labNo;
private TITLE title;
private String patientName;
private int age;
private AGE_TYPE ageType;
private GENDER gender;
private String mobile;
private int doctorId;
private java.util.Date collectionDate;
private java.util.Date receivedDate;
private java.util.Date reportingDate;
private String sampleType;
private BigDecimal totalCost;
private BigDecimal extraCharges;
private int discountPercentage;
private BigDecimal discountAmount;
private BigDecimal netPayable;
private BigDecimal advance;
private BigDecimal netBalance;

public void setLabNo(int labNo)
{
this.labNo=labNo;
}
public int getLabNo()
{
return this.labNo;
}
public void setTitle(TITLE title)
{
this.title=title;
}
public TITLE getTitle()
{
return this.title;
}
public void setPatientName(String patientName)
{
this.patientName=patientName;
}
public String getPatientName()
{
return this.patientName;
}
public void setAge(int age)
{
this.age=age;
}
public int getAge()
{
return this.age;
}
public void setAgeType(AGE_TYPE ageType)
{
this.ageType=ageType;
}
public AGE_TYPE getAgeType()
{
return this.ageType;
}
public void setGender(GENDER gender)
{
this.gender=gender;
}
public GENDER getGender()
{
return this.gender;
}
public void setMobile(String mobile)
{
this.mobile=mobile;
}
public String getMobile()
{
return this.mobile;
}
public void setDoctorId(int doctorId)
{
this.doctorId=doctorId;
}
public int getDoctorId()
{
return this.doctorId;
}


public void setCollectionDate(java.util.Date collectionDate)
{
this.collectionDate=collectionDate;
}
public java.util.Date getCollectionDate()
{
return this.collectionDate;
}

public void setReceivedDate(java.util.Date receivedDate)
{
this.receivedDate=receivedDate;
}
public java.util.Date getReceivedDate()
{
return this.receivedDate;
}
public void setReportingDate(java.util.Date reportingDate)
{
this.reportingDate=reportingDate;
}
public java.util.Date getReportingDate()
{
return this.reportingDate;
}
public void setSampleType(String sampleType)
{
this.sampleType=sampleType;
}
public String getSampleType()
{
return this.sampleType;
}
public void setTotalCost(BigDecimal totalCost)
{
this.totalCost=totalCost;
}
public BigDecimal getTotalCost()
{
return this.totalCost;
}

public void setExtraCharges(BigDecimal extraCharges)
{
this.extraCharges=extraCharges;
}

public BigDecimal getExtraCharges()
{
return this.extraCharges;
}

public void setDiscountPercentage(int discountPercentage)
{
this.discountPercentage=discountPercentage;
}

public int getDiscountPercentage()
{
return this.discountPercentage;
}

public void setDiscountAmount(BigDecimal discountAmount)
{
this.discountAmount=discountAmount;
}

public BigDecimal getDiscountAmount()
{
return this.discountAmount;
}

public void setNetPayable(BigDecimal netPayable)
{
this.netPayable=netPayable;
}

public BigDecimal getNetPayable()
{
return this.netPayable;
}

public void setAdvance(BigDecimal advance)
{
this.advance=advance;
}
public BigDecimal getAdvance()
{
return this.advance;
}

public void setNetBalance(BigDecimal netBalance)
{
this.netBalance=netBalance;
}

public BigDecimal getNetBalance()
{
return this.netBalance;
}

public int compareTo(PatientEntryDTO patientEntryDTO)
{
return this.labNo-patientEntryDTO.getLabNo();
}

public boolean equals(Object other)
{
if(!(other instanceof PatientEntryDTO)) return false;
PatientEntryDTO patientEntryDTO=(PatientEntryDTO) other;
return this.labNo==patientEntryDTO.getLabNo();
}

}