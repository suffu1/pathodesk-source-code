package com.thinking.machines.hr.dl.interfaces.dto;

import java.io.Serializable;

public interface PatientTestResultsDTO extends Serializable, Comparable<PatientTestResultsDTO>
{
    public void setResultId(int resultId);
    public int getResultId();

    public void setLabNo(int labNo);
    public int getLabNo();

    public void setTestId(int testId);
    public int getTestId();

    public void setParamId(int paramId);
    public int getParamId();

    public void setObservedValue(String observedValue);
    public String getObservedValue();

    public void setIsAbnormal(boolean isAbnormal);
    public boolean getIsAbnormal();
}