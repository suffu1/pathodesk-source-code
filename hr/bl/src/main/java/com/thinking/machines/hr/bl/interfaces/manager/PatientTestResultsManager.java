package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;

public interface PatientTestResultsManager
{
public void addPatientTestResults(PatientTestResults patientTestResults) throws BLException;
public void updatePatientTestResults(PatientTestResults patientTestResults) throws BLException;
public void deleteByLabNoAndParamId(int labNo,int paramId) throws BLException;
public void deleteByLabNoAndTestId(int labNo, int testId) throws BLException;
public void deleteByLabNo(int labNo) throws BLException;
public java.util.List<PatientTestResults> DSGetByLabNo(int labNo) throws BLException;
public boolean resultIdExists(int resultId)throws BLException;
public boolean DSLabNoExists(int labNo)throws BLException;
}