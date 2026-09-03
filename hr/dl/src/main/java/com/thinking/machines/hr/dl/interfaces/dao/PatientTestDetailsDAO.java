package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;

public interface PatientTestDetailsDAO
{
    public void add(PatientTestDetailsDTO patientTestDetailsDTO,Connection connection) throws DAOException;
    public void update(PatientTestDetailsDTO patientTestDetailsDTO) throws DAOException;
    public void delete(int id,Connection connection) throws DAOException;
    public void deleteByLabNoAndTestId(int labNo,int testId,Connection connection) throws DAOException;

    public List<PatientTestDetailsDTO> getAll() throws DAOException;
    
    public PatientTestDetailsDTO getById(int id) throws DAOException;
    
    // Sabse zaroori method: Ek patient (LabNo) ke saare tests nikalne ke liye
    public List<PatientTestDetailsDTO> getByLabNo(int labNo) throws DAOException;
    
    // Naya method: Ek patient ke saare tests ek sath delete karne ke liye (Edit bill ke waqt kaam aayega)
    public void deleteByLabNo(int labNo) throws DAOException;
}