package com.thinking.machines.hr.dl.interfaces.dto;

public interface TestPackageDetailsDTO extends Comparable<TestPackageDetailsDTO>
{
    public void setCode(int code);
    public int getCode();
    
    public void setPackageCode(int packageCode);
    public int getPackageCode();
    
    public void setTestMasterId(int testMasterId);
    public int getTestMasterId();
}