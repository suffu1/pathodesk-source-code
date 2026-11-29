package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;
public interface PatientTestResultsDAO
{
    // Basic CRUD
    public void add(PatientTestResultsDTO patientTestResultsDTO,Connection connection) throws DAOException;
    public void update(PatientTestResultsDTO patientTestResultsDTO,Connection connection) throws DAOException;
    
    // Yahan normal delete(id) ki jagah hum composite delete use karenge
    public void delete(int resultId,Connection connection) throws DAOException;

    // --- SPECIAL BUSINESS LOGIC METHODS ---
    
    // 1. Ek patient ke poore bill (LabNo) ke saare results laane ke liye (For Final PDF Report)
    public List<PatientTestResultsDTO> getByLabNo(int labNo) throws DAOException;
    
    // 2. Ek patient ke kisi specific Test (jaise sirf CBC) ke results laane ke liye
    public List<PatientTestResultsDTO> getByLabNoAndTestId(int labNo, int testId) throws DAOException;
    public void deleteByLabNoAndParamId(int labNo, int paramId,Connection connection) throws DAOException;    
 
   public void deleteByLabNoAndParamId(int labNo,int paramId) throws DAOException;
   public void deleteByLabNoAndTestId(int labNo,int testId) throws DAOException;


    // 3. Agar patient ne test cancel kar diya, toh uske saare results ek sath udane ke liye
    public void deleteByLabNoAndTestId(int labNo, int testId,Connection connection) throws DAOException;
    
    // 4. Poore patient ka data udane ke liye
    public void deleteByLabNo(int labNo) throws DAOException;
}