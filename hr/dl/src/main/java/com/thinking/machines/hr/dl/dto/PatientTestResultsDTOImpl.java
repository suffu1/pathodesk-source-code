package com.thinking.machines.hr.dl.dto;

import com.thinking.machines.hr.dl.interfaces.dto.*;

public class PatientTestResultsDTOImpl implements PatientTestResultsDTO
{
    private int resultId;
    private int labNo;
    private int testId;
    private int paramId;
    private String observedValue;
    private boolean isAbnormal;

    public void setResultId(int resultId)
    {
        this.resultId = resultId;
    }
    public int getResultId()
    {
        return this.resultId;
    }

    public void setLabNo(int labNo)
    {
        this.labNo = labNo;
    }
    public int getLabNo()
    {
        return this.labNo;
    }

    public void setTestId(int testId)
    {
        this.testId = testId;
    }
    public int getTestId()
    {
        return this.testId;
    }

    public void setParamId(int paramId)
    {
        this.paramId = paramId;
    }
    public int getParamId()
    {
        return this.paramId;
    }

    public void setObservedValue(String observedValue)
    {
        this.observedValue = observedValue;
    }
    public String getObservedValue()
    {
        return this.observedValue;
    }

    public void setIsAbnormal(boolean isAbnormal)
    {
        this.isAbnormal = isAbnormal;
    }
    public boolean getIsAbnormal()
    {
        return this.isAbnormal;
    }

    public int compareTo(PatientTestResultsDTO patientTestResultsDTO)
    {
        return this.resultId - patientTestResultsDTO.getResultId();
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof PatientTestResultsDTO)) return false;
        PatientTestResultsDTO patientTestResultsDTO = (PatientTestResultsDTO) other;
        return this.resultId == patientTestResultsDTO.getResultId();
    }
}