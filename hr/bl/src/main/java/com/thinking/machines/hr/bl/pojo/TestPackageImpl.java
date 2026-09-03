package com.thinking.machines.hr.bl.pojo;

import com.thinking.machines.hr.bl.interfaces.pojo.*;
import java.math.BigDecimal;

public class TestPackageImpl implements TestPackage
{
    private int code;
    private String title;
    private BigDecimal packageRate;
    private boolean isActive;

    public TestPackageImpl()
    {
        this.isActive = true; // Default value true rakhi hai
    }

    public void setCode(int code)
    {
        this.code = code;
    }
    public int getCode()
    {
        return this.code;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }
    public String getTitle()
    {
        return this.title;
    }

    public void setPackageRate(BigDecimal packageRate)
    {
        this.packageRate = packageRate;
    }
    public BigDecimal getPackageRate()
    {
        return this.packageRate;
    }

    public void setIsActive(boolean isActive)
    {
        this.isActive = isActive;
    }
    public boolean getIsActive()
    {
        return this.isActive;
    }

    public int compareTo(TestPackage testPackage)
    {
        return this.code - testPackage.getCode();
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof TestPackage)) return false;
        TestPackage testPackage = (TestPackage) other;
        return this.code == testPackage.getCode();
    }
}