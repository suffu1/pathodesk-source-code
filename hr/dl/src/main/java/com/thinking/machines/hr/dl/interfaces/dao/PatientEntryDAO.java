package com.thinking.machines.hr.dl.interfaces.dao;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.util.*;
import java.sql.*;
public interface PatientEntryDAO
{
public void add(PatientEntryDTO patientEntryDTO,java.util.List<PatientTestDetailsDTO> patientTestDetailsDTOList,java.util.List<PatientTestResultsDTO> patientTestResultsDTOList) throws DAOException;
public void update(PatientEntryDTO patientEntryDTO,Connection connection) throws DAOException;
public List<PatientEntryDTO> getAll(); 
public PatientEntryDTO getByLabNo(int labNo); 
public boolean labNoExists(int labNo); 
public List<PatientEntryDTO> getByName(String name); 
public List<PatientEntryDTO> getByMobile(String mobile);
public boolean mobileExists(String mobile); 
public int getLastLabNo();
public List<PatientEntryDTO> getByDateRange(java.util.Date fromDate,java.util.Date toDate,String mode) ;
public List<PatientEntryDTO> getByDoctorId(int doctorId);
public boolean doctorIdExists(int doctorId);
}