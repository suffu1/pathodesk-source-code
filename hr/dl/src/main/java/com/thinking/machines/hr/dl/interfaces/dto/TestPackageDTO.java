package com.thinking.machines.hr.dl.interfaces.dto;

import java.math.BigDecimal;

public interface TestPackageDTO extends Comparable<TestPackageDTO>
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