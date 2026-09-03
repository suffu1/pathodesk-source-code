package com.thinking.machines.hr.dl.interfaces.dto;
import java.math.*;
public interface TestMasterDTO extends java.io.Serializable,Comparable<TestMasterDTO>
{
public void setTestId(int testId);
public int getTestId();
public void setGroupId(int groupId);
public int getGroupId();
public void setTestName(String testName);
public String getTestName();
public void setPrintHeadingName(String printHeadingName);
public String getPrintHeadingName();
public void setShortName(String shortName);
public String getShortName();
public void setMRP(BigDecimal mrp);
public BigDecimal getMRP();
public void setCost(BigDecimal cost);
public BigDecimal getCost();
public void setMethod(String method);
public String getMethod();
public void setComments(String comments);
public String getComments();
}