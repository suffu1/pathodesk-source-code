package com.thinking.machines.hr.dl.interfaces.dto;

import java.math.BigDecimal;

public interface TestParametersDTO extends java.io.Serializable,Comparable<TestParametersDTO>
{
    public void setParamId(int paramId);
    public int getParamId();
    
    public void setTestId(int testId);
    public int getTestId();
    
    public void setParamName(String paramName);
    public String getParamName();
    
    public void setUnit(String unit);
    public String getUnit();
    
    public void setDefaultValue(String defaultValue);
    public String getDefaultValue();
    
    public void setTestMethod(String testMethod);
    public String getTestMethod();
    
    public void setTestNotes(String testNotes);
    public String getTestNotes();
    
    public void setMachinesKeyword(String machinesKeyword);
    public String getMachinesKeyword();
    
    public void setIsWidal(boolean isWidal);
    public boolean getIsWidal();
    
    public void setIsTitleBold(boolean isTitleBold);
    public boolean getIsTitleBold();
    
    public void setIsUnderline(boolean isUnderline);
    public boolean getIsUnderline();
    
    public void setIsDlcFormula(boolean isDlcFormula);
    public boolean getIsDlcFormula();
    
    public void setDisplayOrder(int displayOrder);
    public int getDisplayOrder();

    public void setParameterNormalRangesDTOList(java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList);
    public java.util.List<ParameterNormalRangesDTO> getParameterNormalRangesDTOList();
}