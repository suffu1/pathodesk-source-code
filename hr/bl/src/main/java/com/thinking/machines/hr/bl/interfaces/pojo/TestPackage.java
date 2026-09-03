package com.thinking.machines.hr.bl.interfaces.pojo;

import java.math.BigDecimal;

public interface TestPackage extends Comparable<TestPackage>
{
    public void setCode(int code);
    public int getCode();
    
    public void setTitle(String title);
    public String getTitle();
    
    public void setPackageRate(BigDecimal packageRate);
    public BigDecimal getPackageRate();
    
    public void setIsActive(boolean isActive);
    public boolean getIsActive();
}