package com.thinking.machines.hr.bl.interfaces.manager;

import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;
import java.sql.*;
public interface ParameterNormalRangesManager
{
    public void addParameterNormalRanges(ParameterNormalRanges parameterNormalRanges) throws BLException;
    public void updateParameterNormalRanges(ParameterNormalRanges parameterNormalRanges) throws BLException;
    public void deleteParameterNormalRanges(int rangeId) throws BLException;
    
    public List<ParameterNormalRanges> DSGetAll() throws BLException;
    public ParameterNormalRanges DSGetById(int rangeId) throws BLException;
    public List<ParameterNormalRanges> DSGetByParamId(int paramId) throws BLException;
    public boolean paramIdExists(int paramId) throws BLException;
    public boolean rangeIdExists(int rangeId) throws BLException;
}