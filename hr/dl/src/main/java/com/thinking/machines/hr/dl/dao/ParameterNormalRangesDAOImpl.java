package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
// DTO ka import zaroori hai taaki Impl class mil sake
import com.thinking.machines.hr.dl.dto.*; 

import java.util.*;
import java.math.*;
import java.sql.*;

public class ParameterNormalRangesDAOImpl implements ParameterNormalRangesDAO {
    
    public void add(ParameterNormalRangesDTO parameterNormalRangesDTO, Connection connection) throws DAOException {
        if (parameterNormalRangesDTO == null) throw new DAOException("ParameterNormalRanges is null");
        
        int paramId = parameterNormalRangesDTO.getParamId();


        char gender = parameterNormalRangesDTO.getGender();
        int minAge =0;
        int maxAge = 0;
        if(gender=='C')
        {    if(maxAge>18)
            {
             maxAge = 18;
            if(minAge>18) minAge =0;
            else  minAge =parameterNormalRangesDTO.getMinAge();
            }
             
                    }else
        {
            minAge =parameterNormalRangesDTO.getMinAge();
            maxAge =parameterNormalRangesDTO.getMaxAge();
        }


        String ageType = parameterNormalRangesDTO.getAgeType();
        String normalRange = parameterNormalRangesDTO.getNormalRange();
        BigDecimal minRange = parameterNormalRangesDTO.getMinRange();
        BigDecimal maxRange = parameterNormalRangesDTO.getMaxRange();
        




        if (paramId <= 0) throw new DAOException("Invalid paramId " + paramId);
        if (gender!='c' && gender!='C' && gender != 'm' && gender != 'M' && gender != 'f' && gender != 'F' && gender != 'a' && gender != 'A')  gender='A';//throw new DAOException("Invalid Gender " + gender);
        if (minAge < 0) throw new DAOException("Invalid min Age :" + minAge);

        if (maxAge > 150 || maxAge < minAge) throw new DAOException("Invalid max Age :" + maxAge);
        
        if (ageType == null || ageType.trim().length() == 0) throw new DAOException("Age Type required (Years/Months/Days)");
        ageType = ageType.trim();
        
        if (normalRange == null) throw new DAOException("Normal Range cannot be null");
        normalRange = normalRange.trim();
        if (normalRange.length() == 0) throw new DAOException("Normal Range required");

        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            preparedStatement= connection.prepareStatement("Select * from parameter_normal_ranges where param_id=? and gender=?");
            preparedStatement.setInt(1,paramId);
            preparedStatement.setString(2,String.valueOf(gender));
             resultSet=preparedStatement.executeQuery();
             if(resultSet.next()==true)
             {
                int rangeIdForUpdate=resultSet.getInt("range_id");
                preparedStatement=connection.prepareStatement("Update parameter_normal_ranges set param_id=?,gender=?,min_age=?,max_age=?, age_type=?,normal_range=?, min_result_val=?, max_result_val=? where range_id=? ");
            
            preparedStatement.setInt(1, paramId);
            preparedStatement.setString(2, String.valueOf(gender));
            preparedStatement.setInt(3, minAge);
            preparedStatement.setInt(4, maxAge);
            preparedStatement.setString(5, ageType);
            preparedStatement.setString(6, normalRange);
            
            if (minRange == null) preparedStatement.setNull(7, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(7, minRange);
            
            if (maxRange == null) preparedStatement.setNull(8, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(8, maxRange);
            
            preparedStatement.setInt(9,rangeIdForUpdate);
        preparedStatement.executeUpdate();
             }
             else
        {
            preparedStatement = connection.prepareStatement("INSERT INTO parameter_normal_ranges (param_id, gender, min_age, max_age, age_type, normal_range, min_result_val, max_result_val) VALUES (?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            
            preparedStatement.setInt(1, paramId);
            preparedStatement.setString(2, String.valueOf(gender));
            preparedStatement.setInt(3, minAge);
            preparedStatement.setInt(4, maxAge);
            preparedStatement.setString(5, ageType);
            preparedStatement.setString(6, normalRange);
            
            if (minRange == null) preparedStatement.setNull(7, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(7, minRange);
            
            if (maxRange == null) preparedStatement.setNull(8, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(8, maxRange);
            
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                parameterNormalRangesDTO.setRangeId(resultSet.getInt(1));
            }


long rangeId = 0;
Statement stmt = connection.createStatement();
// last_insert_rowid() usi connection par aakhri insert hui ID nikalta hai
ResultSet rs = stmt.executeQuery("SELECT last_insert_rowid()");
if (resultSet.next()) {
    rangeId = rs.getLong(1);
}
stmt.close();
        }


            resultSet.close();
            preparedStatement.close();
            
        } catch (Exception exception) {
            exception.printStackTrace();
            throw new DAOException("Error in adding normal range: " + exception.getMessage());
        } finally {
            try {
                if (resultSet != null && !resultSet.isClosed()) resultSet.close();
                if (preparedStatement != null && !preparedStatement.isClosed()) preparedStatement.close();
            } catch (Exception sqlException) {
            }
        }
    }

    public void update(ParameterNormalRangesDTO parameterNormalRangesDTO,Connection connection) throws DAOException {
        if (parameterNormalRangesDTO == null) throw new DAOException("ParameterNormalRangesDTO is null");
        int rangeId = parameterNormalRangesDTO.getRangeId();
        int paramId=  parameterNormalRangesDTO.getParamId();
        char gender=parameterNormalRangesDTO.getGender();
        int minAge=0;
        int maxAge=0;
        if(gender=='C')
        {    if(parameterNormalRangesDTO.getMaxAge()>18)
            {
             maxAge = 18;
            if(parameterNormalRangesDTO.getMinAge()>18)   minAge =0;
            else  minAge =parameterNormalRangesDTO.getMinAge();
            }
             
                    }else
        {
            minAge =parameterNormalRangesDTO.getMinAge();
            maxAge =parameterNormalRangesDTO.getMaxAge();
        }
        String ageType=parameterNormalRangesDTO.getAgeType();
        String normalRange=parameterNormalRangesDTO.getNormalRange();
        BigDecimal minRange=parameterNormalRangesDTO.getMinRange();
        BigDecimal maxRange=parameterNormalRangesDTO.getMaxRange();
    ResultSet resultSet=null;
        PreparedStatement preparedStatement = null;
        try {

        

if(rangeId<=0)
{
        
            add(parameterNormalRangesDTO,connection);

           }else
        {
            preparedStatement = connection.prepareStatement("UPDATE parameter_normal_ranges SET param_id=?,gender=?, min_age=?, max_age=?, age_type=?, normal_range=?, min_result_val=?, max_result_val=? WHERE range_id=?");
                   preparedStatement.setInt(1,paramId);
                   preparedStatement.setString(2,  String.valueOf(gender));
            preparedStatement.setInt(3, minAge);
            preparedStatement.setInt(4, maxAge);
            preparedStatement.setString(5, ageType);
            preparedStatement.setString(6, normalRange);
            
            if (parameterNormalRangesDTO.getMinRange() == null) preparedStatement.setNull(7, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(7, minRange);
            
            if (parameterNormalRangesDTO.getMaxRange() == null) preparedStatement.setNull(8, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(8,maxRange);
            
            preparedStatement.setInt(9, rangeId);
            preparedStatement.executeUpdate();
        }
            
            
        } catch (Exception exception) {
            exception.printStackTrace();
            throw new DAOException(exception.getMessage());
        } finally {
            try { DAOConnection.closeConnection(resultSet, preparedStatement, null); } 
            catch (Exception e) {}
        }
    }

    public void delete(int rangeId, Connection connection) throws DAOException {
        if (rangeId <= 0) throw new DAOException("Invalid Range ID: " + rangeId);

        PreparedStatement preparedStatement = null;
        try {
            if (!this.rangeIdExists(rangeId)) {
                throw new DAOException("Range ID " + rangeId + " does not exist.");
            }
            preparedStatement = connection.prepareStatement("DELETE FROM parameter_normal_ranges WHERE range_id=?");
            preparedStatement.setInt(1, rangeId);
            preparedStatement.executeUpdate();
        } catch (Exception exception) {
            throw new DAOException(exception.getMessage());
        } finally {
            try { DAOConnection.closeConnection(null, preparedStatement, null); } 
            catch (Exception e) {}
        }
    }

    // FIXED: Statement ko PreparedStatement se replace kar diya gaya hai
    public List<ParameterNormalRangesDTO> getAll() throws DAOException {
        List<ParameterNormalRangesDTO> rangesList = new LinkedList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null; 
        ResultSet resultSet = null;
        try {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM parameter_normal_ranges ORDER BY param_id, range_id");
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                rangesList.add(populateDTO(resultSet)); 
            }
        } catch (Exception exception) {
            throw new DAOException(exception.getMessage());
        } finally {
            try { DAOConnection.closeConnection(resultSet, preparedStatement, connection); } 
            catch (Exception e) {}
        }
        return rangesList;
    }

    public ParameterNormalRangesDTO getById(int rangeId) throws DAOException {
        if (rangeId <= 0) throw new DAOException("Invalid rangeId: " + rangeId);
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM parameter_normal_ranges WHERE range_id=?");
            preparedStatement.setInt(1, rangeId);
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return populateDTO(resultSet);
            } else {
                throw new DAOException("Range ID not found");
            }
        } catch (Exception exception) {
            throw new DAOException(exception.getMessage());
        } finally {
            try { DAOConnection.closeConnection(resultSet, preparedStatement, connection); } 
            catch (Exception e) {}
        }
    }

    public List<ParameterNormalRangesDTO> getByParamId(int paramId) throws DAOException {
        if (paramId <= 0) throw new DAOException("Invalid paramId: " + paramId);
        List<ParameterNormalRangesDTO> rangesList = new LinkedList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM parameter_normal_ranges WHERE param_id=?");
            preparedStatement.setInt(1, paramId);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                rangesList.add(populateDTO(resultSet));
            }
        } catch (Exception exception) {
            throw new DAOException(exception.getMessage());
        } finally {
            try { DAOConnection.closeConnection(resultSet, preparedStatement, connection); } 
            catch (Exception e) {}
        }
        return rangesList;
    }

    public boolean paramIdExists(int paramId) throws DAOException {
        boolean exists = false;
        try (Connection connection = DAOConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement("SELECT param_id FROM parameter_normal_ranges WHERE param_id=? LIMIT 1")) {
            ps.setInt(1, paramId);
            try (ResultSet rs = ps.executeQuery()) {
                exists = rs.next();
            }
        } catch (Exception exception) {
            throw new DAOException(exception.getMessage());
        }
        return exists;
    }

    public boolean rangeIdExists(int rangeId) throws DAOException {
        boolean exists = false;
        try (Connection connection = DAOConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement("SELECT range_id FROM parameter_normal_ranges WHERE range_id=? LIMIT 1")) {
            ps.setInt(1, rangeId);
            try (ResultSet rs = ps.executeQuery()) {
                exists = rs.next();
            }
        } catch (Exception exception) {
            throw new DAOException(exception.getMessage());
        }
        return exists;
    }

    // Helper Method
    private ParameterNormalRangesDTO populateDTO(ResultSet resultSet) throws SQLException {
        ParameterNormalRangesDTO dto = new ParameterNormalRangesDTOImpl(); 
        dto.setRangeId(resultSet.getInt("range_id"));
        dto.setParamId(resultSet.getInt("param_id"));
        dto.setGender(resultSet.getString("gender").charAt(0));
        dto.setMinAge(resultSet.getInt("min_age"));
        dto.setMaxAge(resultSet.getInt("max_age"));
        dto.setAgeType(resultSet.getString("age_type"));
        dto.setNormalRange(resultSet.getString("normal_range"));
        
        BigDecimal min = resultSet.getBigDecimal("min_result_val");
        if (!resultSet.wasNull()) dto.setMinRange(min);
        
        BigDecimal max = resultSet.getBigDecimal("max_result_val");
        if (!resultSet.wasNull()) dto.setMaxRange(max);
        
        return dto;
    }
}