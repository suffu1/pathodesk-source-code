package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;

public interface TestPackageDAO
{
    public void addAll(TestPackageDTO testPackageDTO,java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOList) throws DAOException;
    public void updateAll(TestPackageDTO testPackageDTO,java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOListToAdd,java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOListToDelete) throws DAOException;
    public void softDelete(int code) throws DAOException;
    public void deleteAll(int code) throws DAOException;
    
    public List<TestPackageDTO> getAll() throws DAOException;
    public TestPackageDTO getByCode(int code) throws DAOException;
    public TestPackageDTO getByTitle(String title) throws DAOException;
    
    public boolean codeExists(int code) throws DAOException;
    public boolean titleExists(String title) throws DAOException;
}