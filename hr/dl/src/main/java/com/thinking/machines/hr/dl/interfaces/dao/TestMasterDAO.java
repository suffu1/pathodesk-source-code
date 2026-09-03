package com.thinking.machines.hr.dl.interfaces.dao;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.util.*;
import com.thinking.machines.hr.dl.dto.*;
public interface TestMasterDAO 
{
public void addAll(TestMasterDTO testMasterDTO,java.util.List<TestParametersDTO> testParametersDTOList) throws DAOException;
public void updateAll(TestMasterDTO testMasterDTO,java.util.List<TestParametersDTO> testParametersDTOListToAdd,java.util.List<TestParametersDTO> testParametersDTOList,java.util.List<TestParametersDTO> testParametersDTOListToDelete) throws DAOException;
public void delete(int testId) throws DAOException;
public List<TestMasterDTO> getAll() throws DAOException;
public TestMasterDTO getByTestId(int testId) throws DAOException;
public TestMasterDTO getByTestName(String testName) throws DAOException;
public List<TestMasterDTO> getByGroupId(int groupId) throws DAOException;
public boolean testIdExists(int testId) throws DAOException;
public boolean testNameExists(String testName) throws DAOException;
public boolean groupIdExists(int groupId) throws DAOException;
}