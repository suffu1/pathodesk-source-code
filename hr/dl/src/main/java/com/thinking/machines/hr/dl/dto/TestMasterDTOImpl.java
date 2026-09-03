package com.thinking.machines.hr.dl.dto;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.math.*;
public class TestMasterDTOImpl implements TestMasterDTO
{
private int testId;
private int groupId;
private String testName;
private String printHeadingName;
private String shortName;
private BigDecimal mrp;
private BigDecimal cost;
private String method;
private String comments;

public void setTestId(int testId)
{
this.testId=testId;
}
public int getTestId()
{
return this.testId;
}
public void setGroupId(int groupId)
{
this.groupId=groupId;
}
public int getGroupId()
{
return this.groupId;
}
public void setTestName(String testName)
{
this.testName=testName;
}
public String getTestName()
{
return this.testName;
}
public void setPrintHeadingName(String printHeadingName)
{
this.printHeadingName=printHeadingName;
}
public String getPrintHeadingName()
{
return this.printHeadingName;
}
public void setShortName(String shortName)
{
this.shortName=shortName;
}
public String getShortName()
{
return this.shortName;
}
public void setMRP(BigDecimal mrp)
{
this.mrp=mrp;
}
public BigDecimal getMRP()
{
return this.mrp;
}
public void setCost(BigDecimal cost)
{
this.cost=cost;
}
public BigDecimal getCost()
{
return this.cost;
}
public void setMethod(String method)
{
this.method=method;
}
public String getMethod()
{
return this.method;
}
public void setComments(String comments)
{
this.comments=comments;
}
public String getComments()
{
return this.comments;
}
public boolean equals(Object other)
{
if(!(other instanceof TestMasterDTO))return false;
TestMasterDTO testMasterDTO=(TestMasterDTO) other;
return this.testId==testMasterDTO.getTestId();
}
public int compareTo(TestMasterDTO testMasterDTO)
{
return this.testId-testMasterDTO.getTestId();
}
}