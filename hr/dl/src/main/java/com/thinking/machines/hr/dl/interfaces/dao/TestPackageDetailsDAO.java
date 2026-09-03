package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;
public interface TestPackageDetailsDAO
{
    public void add(TestPackageDetailsDTO testPackageDetailsDTO,Connection connection) throws DAOException;
    public void update(TestPackageDetailsDTO testPackageDetailsDTO) throws DAOException;
    public void delete(int code,Connection connection) throws DAOException;
    
    // Naya aur zaroori method: Ek package ke saare tests ek sath delete karne ke liye
    public void deleteByPackageCode(int packageCode) throws DAOException;
    
    public List<TestPackageDetailsDTO> getAll() throws DAOException;
    public TestPackageDetailsDTO getByCode(int code) throws DAOException;
    
    // Sabse important: Ek package ke andar kaun-kaun se tests hain, wo nikalne ke liye
    public List<TestPackageDetailsDTO> getByPackageCode(int packageCode) throws DAOException;
}