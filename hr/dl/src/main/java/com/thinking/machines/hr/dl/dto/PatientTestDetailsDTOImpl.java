package com.thinking.machines.hr.dl.dto;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.enums.*;
import java.math.BigDecimal;

public class PatientTestDetailsDTOImpl implements PatientTestDetailsDTO 
{
private int id;
private int labNo;
private int testId;
private TEST_TYPE testType;
private BigDecimal rate;

    public void setId(int id)
{
this.id=id;
}
    public int getId()
{
return this.id;
}
    
    public void setLabNo(int labNo)
{
this.labNo=labNo;
}
    public int getLabNo()
{
return this.labNo;
}
    
 
   public void setTestId(int testId)
{
this.testId=testId;
}
    public int getTestId()
{
return this.testId;
}
    
    public void setTestType(TEST_TYPE testType)
{
this.testType=testType;
}
    public TEST_TYPE getTestType()
{
return this.testType;
}
    
    public void setRate(BigDecimal rate)
{
this.rate=rate;
}
    public BigDecimal getRate()
{
return this.rate;
}
public int compareTo(PatientTestDetailsDTO patientTestDetailsDTO)
{
return this.id-patientTestDetailsDTO.getId();
}
public boolean equals(Object other)
{
if(!(other instanceof PatientTestDetailsDTO)) return false;
PatientTestDetailsDTO patientTestDetailsDTO=(PatientTestDetailsDTO)other;
return this.id==patientTestDetailsDTO.getId();
}
}