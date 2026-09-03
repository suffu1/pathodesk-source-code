package com.thinking.machines.hr.bl.interfaces.pojo;

public interface TestPackageDetails extends Comparable<TestPackageDetails>
{
    public void setCode(int code);
    public int getCode();
    
    public void setPackageCode(int packageCode);
    public int getPackageCode();
    
    public void setTestMasterId(int testMasterId);
    public int getTestMasterId();
}