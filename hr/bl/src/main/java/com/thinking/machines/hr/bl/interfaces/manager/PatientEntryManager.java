package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;

public interface PatientEntryManager
{
public void addPatientEntry(PatientEntry patientEntry,java.util.List<PatientTestDetails> patientTestDetailsList,java.util.List<PatientTestResults> patientTestResultsList) throws BLException;
public void updatePatientEntry(PatientEntry patientEntry,Map<Integer,PatientTestResults> patientTestResultsMap,java.util.List<Integer> testIdToDeleteFromDetails) throws BLException;
public void updatePatientEntry(PatientEntry patientEntry,java.util.List<PatientTestDetails> patientTestDetailsList,List<PatientTestResults> patientTestResultsList,List<PatientTestDetails> patientTestDetailsListToDelete,List<PatientTestResults> patientTestResultsListToDelete)throws BLException;

public List<PatientEntry> DSGetAll() throws BLException;
public PatientEntry DSGetByLabNo(int labNo) throws BLException;
public boolean DSLabNoExists(int labNo) throws BLException;
public List<PatientEntry> DSGetByName(String name) throws BLException;
public List<PatientEntry> DSGetByMobile(String mobile) throws BLException;
public boolean DSMobileExists(String mobile) throws BLException;	
public int getLastLabNo();  

public List<PatientEntry> DSGetByDateRange(java.util.Date fromDate,java.util.Date toDate,String mode) throws BLException;
public List<PatientEntry> DSGetByDoctorId(int doctorId) throws BLException;
public boolean DSDoctorIdExists(int doctorId) throws BLException;
}