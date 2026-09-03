package com.thinking.machines.hr.dl.dto;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.math.BigDecimal;

public class TestPackageDTOImpl implements TestPackageDTO
{
    private int code;
    private String title;
    private BigDecimal packageRate;
    private boolean isActive;

    public TestPackageDTOImpl()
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

    public int compareTo(TestPackageDTO testPackageDTO)
    {
        return this.code - testPackageDTO.getCode();
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof TestPackageDTO)) return false;
        TestPackageDTO testPackageDTO = (TestPackageDTO) other;
        return this.code == testPackageDTO.getCode();
    }
}