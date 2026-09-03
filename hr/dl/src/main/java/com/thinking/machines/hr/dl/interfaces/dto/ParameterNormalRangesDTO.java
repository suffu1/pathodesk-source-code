package com.thinking.machines.hr.dl.interfaces.dto;
import java.math.*;
import java.io.Serializable;
public interface  ParameterNormalRangesDTO extends Serializable, Comparable<ParameterNormalRangesDTO>
{
    public void setRangeId(int rangeId);
    public int getRangeId();
    public void setParamId(int paramId);
    public int getParamId();
    public void setGender(char gender);
    public char getGender();
    public void setMinAge(int minAge);
    public int getMinAge();
    public void setMaxAge(int maxAge);
    public int getMaxAge();
    public void setAgeType(String ageType);
    public String getAgeType();
    public void setNormalRange(String normalRange);
    public String getNormalRange();
    public void setMinRange(BigDecimal minRange);
    public BigDecimal getMinRange();
    public void setMaxRange(BigDecimal maxRange);
    public BigDecimal getMaxRange();

}