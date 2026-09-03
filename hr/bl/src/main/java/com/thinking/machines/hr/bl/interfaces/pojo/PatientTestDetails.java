package com.thinking.machines.hr.bl.interfaces.pojo;
import com.thinking.machines.enums.*;
import java.math.BigDecimal;

public interface PatientTestDetails extends Comparable<PatientTestDetails>
{
    public void setId(int id);
    public int getId();
    
    public void setLabNo(int labNo);
    public int getLabNo();
    
    public void setTestId(int testId);
    public int getTestId();
    
    public void setTestType(TEST_TYPE testType);
    public TEST_TYPE getTestType();
    
    public void setRate(BigDecimal rate);
    public BigDecimal getRate();
}