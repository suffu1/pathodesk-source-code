package com.thinking.machines.hr.bl.pojo;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.enums.*;
import java.math.BigDecimal;

public class PatientTestDetailsImpl implements PatientTestDetails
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
public int compareTo(PatientTestDetails patientTestDetails)
{
return this.id-patientTestDetails.getId();
}
public boolean equals(Object other)
{
if(!(other instanceof PatientTestDetails)) return false;
PatientTestDetails patientTestDetails=(PatientTestDetails)other;
return this.id==patientTestDetails.getId();
}
public int hashCode()
{
    return this.id;
}
}