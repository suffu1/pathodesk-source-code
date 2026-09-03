package com.thinking.machines.hr.dl.dto;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.math.BigDecimal;
import java.util.*;
public class TestParametersDTOImpl implements TestParametersDTO 
{
    private int paramId;
    private int testId;
    private String paramName;
    private String unit;
    private String defaultValue;
    private String normalRange;
    private BigDecimal minRange;
    private BigDecimal maxRange;
    private String testMethod;
    private String testNotes;
    private String machinesKeyword;
    private boolean isWidal;
    private boolean isTitleBold;
    private boolean isUnderline;
    private boolean isDlcFormula;
    private int displayOrder;
    private java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=new ArrayList<>();


    public void setParamId(int paramId) {
        this.paramId = paramId;
    }
    public int getParamId() {
        return this.paramId;
    }

    public void setTestId(int testId) {
        this.testId = testId;
    }
    public int getTestId() {
        return this.testId;
    }

    public void setParamName(String paramName) {
        this.paramName = paramName;
    }
    public String getParamName() {
        return this.paramName;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
    public String getUnit() {
        return this.unit;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }
    public String getDefaultValue() {
        return this.defaultValue;
    }

    public void setNormalRange(String normalRange) {
        this.normalRange = normalRange;
    }
    public String getNormalRange() {
        return this.normalRange;
    }

    public void setMinRange(BigDecimal minRange) {
        this.minRange = minRange;
    }
    public BigDecimal getMinRange() {
        return this.minRange;
    }

    public void setMaxRange(BigDecimal maxRange) {
        this.maxRange = maxRange;
    }
    public BigDecimal getMaxRange() {
        return this.maxRange;
    }

    public void setTestMethod(String testMethod) {
        this.testMethod = testMethod;
    }
    public String getTestMethod() {
        return this.testMethod;
    }

    public void setTestNotes(String testNotes) {
        this.testNotes = testNotes;
    }
    public String getTestNotes() {
        return this.testNotes;
    }

    public void setMachinesKeyword(String machinesKeyword) {
        this.machinesKeyword = machinesKeyword;
    }
    public String getMachinesKeyword() {
        return this.machinesKeyword;
    }

    public void setIsWidal(boolean isWidal) {
        this.isWidal = isWidal;
    }
    public boolean getIsWidal() {
        return this.isWidal;
    }

    public void setIsTitleBold(boolean isTitleBold) {
        this.isTitleBold = isTitleBold;
    }
    public boolean getIsTitleBold() {
        return this.isTitleBold;
    }

    public void setIsUnderline(boolean isUnderline) {
        this.isUnderline = isUnderline;
    }
    public boolean getIsUnderline() {
        return this.isUnderline;
    }

    public void setIsDlcFormula(boolean isDlcFormula) {
        this.isDlcFormula = isDlcFormula;
    }
    public boolean getIsDlcFormula() {
        return this.isDlcFormula;
    }


    public void setParameterNormalRangesDTOList(java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList)
    {
 this.parameterNormalRangesDTOList=parameterNormalRangesDTOList;
    }
    public java.util.List<ParameterNormalRangesDTO> getParameterNormalRangesDTOList()
    {
return this.parameterNormalRangesDTOList;
    }


    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }
    public int getDisplayOrder() {
        return this.displayOrder;
    }

    public int compareTo(TestParametersDTO testParametersDTO) {
        return this.paramId - testParametersDTO.getParamId();
    }

    public boolean equals(Object other) {
        if (!(other instanceof TestParametersDTO)) return false;
        TestParametersDTO testParametersDTO = (TestParametersDTO) other;
        return this.paramId == testParametersDTO.getParamId();
    }
}