package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;

public interface PatientTestDetailsManager
{
public void addPatientTestDetails(PatientTestDetails patientTestDetails) throws BLException;
public void updatePatientTestDetails(PatientTestDetails PatientTestDetails) throws BLException;
public List<PatientTestDetails> DSGetAll() throws BLException;
public PatientTestDetails getById(int id) throws BLException;
public void deleteByLabNoAndTestId(int labNo,int testId) throws BLException;
public java.util.List<PatientTestDetails> DSGetByLabNo(int labNo) throws BLException;
public boolean idExists(int id);
public boolean DSLabNoExists(int labNo);
}