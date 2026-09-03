package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;

public interface TransactionsDAO 
{
    public void add(TransactionsDTO transactionsDTO) throws DAOException;
    public void update(TransactionsDTO transactionsDTO) throws DAOException;
    public void delete(int transId) throws DAOException;
    
    public List<TransactionsDTO> getAll() throws DAOException;
    public TransactionsDTO getByTransId(int transId) throws DAOException;
    public List<TransactionsDTO> getByLabNo(int labNo) throws DAOException;
    public List<TransactionsDTO> getByDoctorId(int doctorId) throws DAOException;
    public List<TransactionsDTO> getByDateRange(java.util.Date fromDate, java.util.Date toDate) throws DAOException;
}