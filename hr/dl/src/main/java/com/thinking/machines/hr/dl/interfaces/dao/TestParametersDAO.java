package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;

public interface TestParametersDAO 
{
    public void add(TestParametersDTO testParametersDTO,Connection connection) throws DAOException;
    public void update(TestParametersDTO testParametersDTO,Connection connection) throws DAOException;
    public void delete(int paramId,Connection connection) throws DAOException;
    public void deleteByTestId(int testId,Connection connection) throws DAOException;    
    public List<TestParametersDTO> getAll() throws DAOException;
    public TestParametersDTO getByParamId(int paramId) throws DAOException;


    public List<TestParametersDTO> getByTestId(int testId) throws DAOException;
    
    public boolean paramIdExists(int paramId) throws DAOException;
    public boolean paramNameExists(String paramName, int testId) throws DAOException;
    public int getNextDisplayOrder(int testId) throws DAOException;
}