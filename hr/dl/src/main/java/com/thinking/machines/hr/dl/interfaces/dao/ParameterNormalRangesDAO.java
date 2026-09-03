package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;

public interface ParameterNormalRangesDAO {
    public void add(ParameterNormalRangesDTO parameterNormalRangesDTO, Connection connection) throws DAOException;
    public void update(ParameterNormalRangesDTO parameterNormalRangesDTO,Connection connection) throws DAOException;
    public void delete(int rangeId,Connection connection) throws DAOException;
    
    public List<ParameterNormalRangesDTO> getAll() throws DAOException;
    public ParameterNormalRangesDTO getById(int rangeId) throws DAOException;
    
    // FIXED: Ab yeh List return karega kyunki ek parameter ki bohot si ranges ho sakti hain
    public List<ParameterNormalRangesDTO> getByParamId(int paramId) throws DAOException; 
    
    public boolean paramIdExists(int paramId) throws DAOException;
    public boolean rangeIdExists(int rangeId) throws DAOException;
}