package com.thinking.machines.hr.dl.dto;
import java.util.*;
import com.thinking.machines.hr.dl.interfaces.dto.ParameterNormalRangesDTO;
import java.math.BigDecimal;

public class ParameterNormalRangesDTOImpl implements ParameterNormalRangesDTO
{
    private int rangeId;
    private int paramId;
    private char gender;
    private int minAge;
    private int maxAge;
    private String ageType;
    private String normalRange;
    private BigDecimal minRange;
    private BigDecimal maxRange;
   private java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList;
    public ParameterNormalRangesDTOImpl()
    {
        this.rangeId = 0;
        this.paramId = 0;
        this.gender = ' ';
        this.minAge = 0;
        this.maxAge = 0;
        this.ageType = "";
        this.normalRange = "";
        this.minRange = BigDecimal.ZERO;
        this.maxRange = BigDecimal.ZERO;
        parameterNormalRangesDTOList=new ArrayList<>();
    }

    @Override
    public void setRangeId(int rangeId)
    {
        this.rangeId = rangeId;
    }

    @Override
    public int getRangeId()
    {
        return this.rangeId;
    }

    @Override
    public void setParamId(int paramId)
    {
        this.paramId = paramId;
    }

    @Override
    public int getParamId()
    {
        return this.paramId;
    }

    @Override
    public void setGender(char gender)
    {
        this.gender = gender;
    }

    @Override
    public char getGender()
    {
        return this.gender;
    }

    @Override
    public void setMinAge(int minAge)
    {
        this.minAge = minAge;
    }

    @Override
    public int getMinAge()
    {
        return this.minAge;
    }

    @Override
    public void setMaxAge(int maxAge)
    {
        this.maxAge = maxAge;
    }

    @Override
    public int getMaxAge()
    {
        return this.maxAge;
    }

    @Override
    public void setAgeType(String ageType)
    {
        this.ageType = ageType;
    }

    @Override
    public String getAgeType()
    {
        return this.ageType;
    }

    @Override
    public void setNormalRange(String normalRange)
    {
        this.normalRange = normalRange;
    }

    @Override
    public String getNormalRange()
    {
        return this.normalRange;
    }

    @Override
    public void setMinRange(BigDecimal minRange)
    {
        this.minRange = minRange;
    }

    @Override
    public BigDecimal getMinRange()
    {
        return this.minRange;
    }

    @Override
    public void setMaxRange(BigDecimal maxRange)
    {
        this.maxRange = maxRange;
    }

    @Override
    public BigDecimal getMaxRange()
    {
        return this.maxRange;
    }

@Override
public boolean equals(Object object)
{
    if(!(object instanceof ParameterNormalRangesDTO)) return false;

    ParameterNormalRangesDTO parameterNormalRangesDTO;
    parameterNormalRangesDTO=(ParameterNormalRangesDTO)object;

    return this.rangeId==parameterNormalRangesDTO.getRangeId();
}

@Override
public int hashCode()
{
    return this.rangeId;
}

@Override
public int compareTo(ParameterNormalRangesDTO parameterNormalRangesDTO)
{
    return this.rangeId-parameterNormalRangesDTO.getRangeId();
}  

 }