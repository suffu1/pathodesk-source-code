package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;

public interface DoctorMasterDAO
{
    public void add(DoctorMasterDTO doctorMasterDTO) throws DAOException;
    public void update(DoctorMasterDTO doctorMasterDTO) throws DAOException;
    public void delete(int doctorId) throws DAOException;
    
    public List<DoctorMasterDTO> getAll() throws DAOException;
    public DoctorMasterDTO getById(int doctorId) throws DAOException;
    public DoctorMasterDTO getByContactNo(String contactNo) throws DAOException;
    public boolean contactNoExists(String contactNo) throws DAOException;
    public boolean doctorIdExists(int doctorId) throws DAOException;
}