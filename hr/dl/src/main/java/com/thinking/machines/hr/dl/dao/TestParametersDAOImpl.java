package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;

import java.util.*;
import java.math.*;
import java.sql.*;

public class TestParametersDAOImpl implements TestParametersDAO 
{
    public void add(TestParametersDTO testParametersDTO,Connection connection) throws DAOException 
    {
        if(testParametersDTO == null) throw new DAOException("Test Parameter DTO is null");
        
        int testId = testParametersDTO.getTestId();
        String paramName = testParametersDTO.getParamName();
        String unit = testParametersDTO.getUnit();
        String defaultValue = testParametersDTO.getDefaultValue();
        String testMethod = testParametersDTO.getTestMethod();
        String testNotes = testParametersDTO.getTestNotes();
        String machinesKeyword = testParametersDTO.getMachinesKeyword();
        int displayOrder=testParametersDTO.getDisplayOrder();
        boolean isWidal = testParametersDTO.getIsWidal();
        boolean isTitleBold = testParametersDTO.getIsTitleBold();
        boolean isUnderline = testParametersDTO.getIsUnderline();
        boolean isDlcFormula = testParametersDTO.getIsDlcFormula();
        
        // 1. Validations & Trimming
        if(testId <= 0) throw new DAOException("Invalid Test Id: " + testId);
        
        if(paramName == null) throw new DAOException("Parameter Name is required");
        paramName = paramName.trim();
        if(paramName.length() == 0) throw new DAOException("Parameter Name cannot be empty");

        if(unit != null) { unit = unit.trim(); if(unit.length() == 0) unit = null; }
        if(defaultValue != null) { defaultValue = defaultValue.trim(); if(defaultValue.length() == 0) defaultValue = null; }
        
        if(testMethod != null) { testMethod = testMethod.trim(); if(testMethod.length() == 0) testMethod = null; }
        if(testNotes != null) { testNotes = testNotes.trim(); if(testNotes.length() == 0) testNotes = null; }
        if(machinesKeyword != null) { machinesKeyword = machinesKeyword.trim(); if(machinesKeyword.length() == 0) machinesKeyword = null; }
            PreparedStatement preparedStatement=null;
            ResultSet resultSet=null;
        try 
        {
            // 2. Check if Test Master Exists
            preparedStatement = connection.prepareStatement("select test_id from test_master where test_id=?");
            preparedStatement.setInt(1, testId);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close(); preparedStatement.close();
                throw new DAOException("Test Id : " + testId + " doesn't exist in Master");
            }
            resultSet.close(); preparedStatement.close();

            // 3. Check if Parameter Name already exists for THIS specific Test
            if(paramNameExists(paramName, testId)) {
                connection.close();
                throw new DAOException("Parameter Name : '" + paramName + "' already exists for Test Id: " + testId);
            }

            // 4. Auto-Calculate Display Order

            // 5. INSERT Query (15 variables)
            preparedStatement = connection.prepareStatement(
                "insert into test_parameters(test_id, param_name, unit, default_value, test_method, test_notes, machines_keyword, is_widal, is_title_bold, is_underline, is_dlc_formula, display_order) values(?,?,?,?,?,?,?,?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setInt(1, testId);
            preparedStatement.setString(2, paramName);
            
            if(unit == null) preparedStatement.setNull(3, java.sql.Types.VARCHAR); else preparedStatement.setString(3, unit);
            if(defaultValue == null) preparedStatement.setNull(4, java.sql.Types.VARCHAR); else preparedStatement.setString(4, defaultValue);
            
            
            
            
            
            if(testMethod == null) preparedStatement.setNull(5, java.sql.Types.VARCHAR); else preparedStatement.setString(5, testMethod);
            if(testNotes == null) preparedStatement.setNull(6, java.sql.Types.LONGVARCHAR); else preparedStatement.setString(6, testNotes);
            if(machinesKeyword == null) preparedStatement.setNull(7, java.sql.Types.VARCHAR); else preparedStatement.setString(7, machinesKeyword);
            
            preparedStatement.setBoolean(8, isWidal);
            preparedStatement.setBoolean(9, isTitleBold);
            preparedStatement.setBoolean(10, isUnderline);
            preparedStatement.setBoolean(11, isDlcFormula);
            preparedStatement.setInt(12, displayOrder);

            preparedStatement.executeUpdate();
            
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int paramId = resultSet.getInt(1);
            
            testParametersDTO.setParamId(paramId);
            ParameterNormalRangesDAO parameterNormalRangesDAO=new ParameterNormalRangesDAOImpl();
            java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=testParametersDTO.getParameterNormalRangesDTOList();
            for(ParameterNormalRangesDTO parameterNormalRangesDTO : parameterNormalRangesDTOList)
            {
                
                parameterNormalRangesDTO.setParamId(paramId);
            parameterNormalRangesDAO.add(parameterNormalRangesDTO,connection);
            
            }
        } catch(Exception exception) {
            exception.printStackTrace();
            throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                
                DAOConnection.closeConnection(resultSet,preparedStatement,null);
                              
            }catch(Exception sqlExcption)
            {
                
            }
        }

    }

    public void update(TestParametersDTO testParametersDTO,Connection connection) throws DAOException 
    {
        if(testParametersDTO == null) throw new DAOException("Test Parameter DTO is null");
        
        int paramId = testParametersDTO.getParamId();
        int testId = testParametersDTO.getTestId();
        String paramName = testParametersDTO.getParamName();
        String unit = testParametersDTO.getUnit();
        String defaultValue = testParametersDTO.getDefaultValue();
        


        String testMethod = testParametersDTO.getTestMethod();
        String testNotes = testParametersDTO.getTestNotes();
        String machinesKeyword = testParametersDTO.getMachinesKeyword();
        
        boolean isWidal = testParametersDTO.getIsWidal();
        boolean isTitleBold = testParametersDTO.getIsTitleBold();
        boolean isUnderline = testParametersDTO.getIsUnderline();
        boolean isDlcFormula = testParametersDTO.getIsDlcFormula();
        int displayOrder = testParametersDTO.getDisplayOrder();

        if(paramId <= 0) throw new DAOException("Invalid Param Id: " + paramId);
        if(testId <= 0) throw new DAOException("Invalid Test Id: " + testId);
        if(paramName == null) throw new DAOException("Parameter Name is required");
        paramName = paramName.trim();
        if(paramName.length() == 0) throw new DAOException("Parameter Name cannot be empty");

        if(unit != null) { unit = unit.trim(); if(unit.length() == 0) unit = null; }
        if(defaultValue != null) { defaultValue = defaultValue.trim(); if(defaultValue.length() == 0) defaultValue = null; }
        
        if(testMethod != null) { testMethod = testMethod.trim(); if(testMethod.length() == 0) testMethod = null; }
        if(testNotes != null) { testNotes = testNotes.trim(); if(testNotes.length() == 0) testNotes = null; }
        if(machinesKeyword != null) { machinesKeyword = machinesKeyword.trim(); if(machinesKeyword.length() == 0) machinesKeyword = null; }
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        try 
        {

            // Check if Param ID exists
            if(!paramIdExists(paramId)) {
                throw new DAOException("Param Id : " + paramId + " doesn't exist");
            }

            // Check if Test Master Exists
            preparedStatement = connection.prepareStatement("select test_id from test_master where test_id=?");
            preparedStatement.setInt(1, testId);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close(); preparedStatement.close();
                throw new DAOException("Test Id : " + testId + " doesn't exist in Master");
            }
            resultSet.close(); preparedStatement.close();

            // Check duplicate Name for same Test ID but different Param ID
            preparedStatement = connection.prepareStatement("select param_id from test_parameters where param_name=? and test_id=? and param_id!=?");
            preparedStatement.setString(1, paramName);
            preparedStatement.setInt(2, testId);
            preparedStatement.setInt(3, paramId);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                resultSet.close(); preparedStatement.close(); connection.close();
                throw new DAOException("Parameter Name : '" + paramName + "' already exists for Test Id: " + testId);
            }
            resultSet.close(); preparedStatement.close();

            // UPDATE Query
            preparedStatement = connection.prepareStatement(
                "update test_parameters set test_id=?, param_name=?, unit=?, default_value=?,  test_method=?, test_notes=?, machines_keyword=?, is_widal=?, is_title_bold=?, is_underline=?, is_dlc_formula=?, display_order=? where param_id=?"
            );

            preparedStatement.setInt(1, testId);
            preparedStatement.setString(2, paramName);
            
            if(unit == null) preparedStatement.setNull(3, java.sql.Types.VARCHAR); else preparedStatement.setString(3, unit);
            if(defaultValue == null) preparedStatement.setNull(4, java.sql.Types.VARCHAR); else preparedStatement.setString(4, defaultValue);
            
            
            
            
            if(testMethod == null) preparedStatement.setNull(5, java.sql.Types.VARCHAR); else preparedStatement.setString(5, testMethod);
            if(testNotes == null) preparedStatement.setNull(6, java.sql.Types.LONGVARCHAR); else preparedStatement.setString(6, testNotes);
            if(machinesKeyword == null) preparedStatement.setNull(7, java.sql.Types.VARCHAR); else preparedStatement.setString(7, machinesKeyword);
            
            preparedStatement.setBoolean(8, isWidal);
            preparedStatement.setBoolean(9, isTitleBold);
            preparedStatement.setBoolean(10, isUnderline);
            preparedStatement.setBoolean(11, isDlcFormula);
            preparedStatement.setInt(12, displayOrder);
            
            preparedStatement.setInt(13, paramId); // WHERE Clause

            preparedStatement.executeUpdate();
            ParameterNormalRangesDAO parameterNormalRangesDAO=new ParameterNormalRangesDAOImpl();
            List<ParameterNormalRangesDTO> parameterNormalRangesDTOList = testParametersDTO.getParameterNormalRangesDTOList();
            parameterNormalRangesDTOList.forEach((parameterNormalRanges)->{
                parameterNormalRanges.setParamId(paramId);
           parameterNormalRangesDAO.update(parameterNormalRanges,connection);
            });

// preparedStatement.close();
// preparedStatement =connection.prepareStatemetn("update parameter")          ;
            
        } catch(Exception exception) {
            exception.printStackTrace();
           try
           {
            if(connection!=null) 
            {
                connection.rollback();
            }
           }catch(SQLException sqlException)
           {
           }
            throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                DAOConnection.closeConnection(resultSet,preparedStatement,null);
                              
            }catch(Exception sqlExcption)
            {
                
            }
        }
 

    }
public void deleteByTestId(int testId,Connection connection) throws DAOException
{
    if(testId<=0) throw new DAOException("Invalid test Id :"+testId);
    PreparedStatement preparedStatement=null;
     ResultSet resultSet=null;   
    try
    {
                  preparedStatement=connection.prepareStatement("select * from patient_test_results where test_id=?");
 preparedStatement.setInt(1,testId);
 resultSet=preparedStatement.executeQuery();
 if(resultSet.next()==true)
 {
    throw new DAOException("This Test is assigned to some patient, you cannot delete it");
 }
 resultSet.close();
 preparedStatement.close();
   preparedStatement=connection.prepareStatement("delete  from test_parameters where test_id=?");
preparedStatement.setInt(1,testId);
preparedStatement.executeUpdate();
preparedStatement.close();
    } catch(Exception exception) {
           try
           {
            throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                DAOConnection.closeConnection(resultSet,preparedStatement,null);
                              
            }catch(Exception excption)
            {
                
            }
        }
    }
}
    public void delete(int paramId,Connection connection) throws DAOException 
    {
        if(paramId <= 0) throw new DAOException("Invalid Param Id : " + paramId);
        PreparedStatement preparedStatement=null;
        try 
        {
            if(!paramIdExists(paramId)) {
                connection.close();
                throw new DAOException("Param Id : " + paramId + " doesn't exist");
            }

            preparedStatement = connection.prepareStatement("delete from test_parameters where param_id=?");
            preparedStatement.setInt(1, paramId);
            preparedStatement.executeUpdate();
            preparedStatement.close();

            preparedStatement=connection.prepareStatement("delete from parameter_normal_ranges where param_id=?");
        } catch(Exception exception) {
                        
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(null,preparedStatement,null);
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
    }

    public List<TestParametersDTO> getAll() throws DAOException 
    {
        List<TestParametersDTO> list = new ArrayList<>();
  Connection connection=null;
  Statement statement=null;
  ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             statement = connection.createStatement();
             resultSet = statement.executeQuery("select  * from test_parameters  ");
            
            while(resultSet.next()) {
                list.add(extractDTO(resultSet));
            }
            resultSet.close();
            statement.close();
            Map<Integer,List<ParameterNormalRangesDTO>> normalRangesListMap=new HashMap<>();
            List<ParameterNormalRangesDTO> normalRangesList=null;
            resultSet=statement.executeQuery("select * from parameter_normal_ranges");
            ParameterNormalRangesDTO ranges=null;
            int resultId=0;
            int paramId=0;
            char gender=' ';
            int minAge=0;
            int maxAge=0;
            String ageType="";
            String normalRange="0";
            BigDecimal minRange=null;
            BigDecimal maxRange=null;
            while(resultSet.next())
            {
              resultId=resultSet.getInt("range_id");
              paramId=resultSet.getInt("param_id");
              gender=resultSet.getString("gender").charAt(0);
               minAge=resultSet.getInt("min_age");
               maxAge=resultSet.getInt("max_age");
               ageType=resultSet.getString("age_type");
                normalRange=resultSet.getString("normal_range");
                minRange=resultSet.getBigDecimal("min_result_val");
                maxRange=resultSet.getBigDecimal("max_result_val");
                
                ranges=new ParameterNormalRangesDTOImpl();
                ranges.setRangeId(resultId);
                ranges.setParamId(paramId);
                ranges.setGender(gender);
                ranges.setMinAge(minAge);
                ranges.setMaxAge(maxAge);
                ranges.setAgeType(ageType);
                ranges.setNormalRange(normalRange);
                ranges.setMinRange(minRange);
                ranges.setMaxRange(maxRange);
                if(normalRangesListMap.containsKey(paramId))
            {
                            normalRangesList=normalRangesListMap.get(paramId);
                            normalRangesList.add(ranges);
          }
            else
            {
                normalRangesList=new ArrayList<>();
                normalRangesList.add(ranges);
                normalRangesListMap.put(paramId,normalRangesList);
            }
            }
for(TestParametersDTO testParametersDTO : list)
{
    normalRangesList=normalRangesListMap.get(testParametersDTO.getParamId());
    testParametersDTO.setParameterNormalRangesDTOList(normalRangesList);
}
        } catch(Exception exception) {
                        exception.printStackTrace();
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(resultSet,null,connection);
                            if(statement!=null) statement.close();
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
        return list;
    }

    public TestParametersDTO getByParamId(int paramId) throws DAOException 
    {
        if(paramId <= 0) throw new DAOException("Invalid Parameter ID: " + paramId);
        try {
            Connection connection = DAOConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from test_parameters where param_id=?");
            preparedStatement.setInt(1, paramId);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            if(resultSet.next() == false) {
                resultSet.close(); preparedStatement.close(); connection.close();
                throw new DAOException("Parameter ID " + paramId + " not found");
            }
            
            TestParametersDTO dto = extractDTO(resultSet);
            
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return dto;
        } catch(SQLException sqlException) {
            throw new DAOException(sqlException.getMessage());
        }
    }

    public List<TestParametersDTO> getByTestId(int testId) throws DAOException 
    {
        if(testId <= 0) throw new DAOException("Invalid Test Id : " + testId);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        List<TestParametersDTO> list = new ArrayList<>();
        try 
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from test_parameters where test_id=? order by display_order");
            preparedStatement.setInt(1, testId);
            resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) 
            {
                list.add(extractDTO(resultSet));
            }
            
    
            return list;
            
        } catch(Exception exception) {
                        
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
    }

    public boolean paramIdExists(int paramId) throws DAOException 
    {
        Connection connection=null;
        PreparedStatement preparedStatement=null;
       ResultSet resultSet=null;
        if(paramId <= 0) return false;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select param_id from test_parameters where param_id=?");
            preparedStatement.setInt(1, paramId);
            resultSet = preparedStatement.executeQuery();
            boolean exists = resultSet.next();
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return exists;
        }catch(Exception exception) {
                        
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
    }

    public boolean paramNameExists(String paramName, int testId) throws DAOException 
    {
        Connection connection=null;
        ResultSet resultSet=null;
        PreparedStatement preparedStatement=null;
        if(paramName == null || paramName.trim().length() == 0 || testId <= 0) return false;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select param_id from test_parameters where param_name=? and test_id=?");
            preparedStatement.setString(1, paramName.trim());
            preparedStatement.setInt(2, testId);
            resultSet = preparedStatement.executeQuery();
            boolean exists = resultSet.next();
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return exists;
        } catch(Exception exception) {
                        
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
    }

    public int getNextDisplayOrder(int testId) throws DAOException 
    {
        if(testId <= 0) throw new DAOException("Invalid Test ID: " + testId);
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        int nextOrder = 1; 
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select max(display_order) as max_order from test_parameters where test_id=?");
            preparedStatement.setInt(1, testId);
             resultSet = preparedStatement.executeQuery();
            
            if(resultSet.next()) {
                int max = resultSet.getInt("max_order");
                nextOrder = max + 1; 
            }
            

        } catch(Exception exception) {
                        
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
        return nextOrder;
    }

    // Helper Method banaya hai taaki ResultSet mapping baar-baar na likhni pade
    private TestParametersDTO extractDTO(ResultSet resultSet) throws SQLException {
        TestParametersDTO dto = new TestParametersDTOImpl();
        dto.setParamId(resultSet.getInt("param_id"));
        dto.setTestId(resultSet.getInt("test_id"));
        dto.setParamName(resultSet.getString("param_name"));
        dto.setUnit(resultSet.getString("unit"));
        dto.setDefaultValue(resultSet.getString("default_value"));
        dto.setTestMethod(resultSet.getString("test_method"));
        dto.setTestNotes(resultSet.getString("test_notes"));
        dto.setMachinesKeyword(resultSet.getString("machines_keyword"));
        dto.setIsWidal(resultSet.getBoolean("is_widal"));
        dto.setIsTitleBold(resultSet.getBoolean("is_title_bold"));
        dto.setIsUnderline(resultSet.getBoolean("is_underline"));
        dto.setIsDlcFormula(resultSet.getBoolean("is_dlc_formula"));
        dto.setDisplayOrder(resultSet.getInt("display_order"));
        return dto;
    }
}