package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;

import java.sql.*;
import java.util.*;

public class TestPackageDetailsDAOImpl implements TestPackageDetailsDAO
{
    public void add(TestPackageDetailsDTO testPackageDetailsDTO,Connection connection) throws DAOException
    {
        if(testPackageDetailsDTO == null) throw new DAOException("Test Package Details DTO is null");
        
        int packageCode = testPackageDetailsDTO.getPackageCode();
        int testMasterId = testPackageDetailsDTO.getTestMasterId();

        if(packageCode <= 0) throw new DAOException("Invalid package code : " + packageCode);
        if(testMasterId <= 0) throw new DAOException("Invalid test master id : " + testMasterId);
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
        try
        {
           connection.setAutoCommit(false);            
            // 1. Check if Package Code exists
            preparedStatement = connection.prepareStatement("select code from test_package where code=?");
            preparedStatement.setInt(1, packageCode);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                throw new DAOException("Package code : " + packageCode + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();

            // 2. Check if Test Master ID exists
            preparedStatement = connection.prepareStatement("select test_id from test_master where test_id=?");
            preparedStatement.setInt(1, testMasterId);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                throw new DAOException("Test Master ID : " + testMasterId + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();

            // 3. Prevent Duplicate (Ek package mein ek test dobara nahi aana chahiye)
            preparedStatement = connection.prepareStatement("select code from test_package_details where package_code=? and test_master_id=?");
            preparedStatement.setInt(1, packageCode);
            preparedStatement.setInt(2, testMasterId);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                resultSet.close();
                preparedStatement.close();
                throw new DAOException("This Test Master ID is already added to this Package");
            }
            resultSet.close();
            preparedStatement.close();

            // 4. Finally Insert
            preparedStatement = connection.prepareStatement("insert into test_package_details(package_code, test_master_id) values(?,?)", Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setInt(1, packageCode);
            preparedStatement.setInt(2, testMasterId);
            
            preparedStatement.executeUpdate();
            
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int code = resultSet.getInt(1);
            testPackageDetailsDTO.setCode(code);
            
            resultSet.close();
            preparedStatement.close();
        } catch(Exception exception) {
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

    public void update(TestPackageDetailsDTO testPackageDetailsDTO) throws DAOException
    {
       // Mapping table mein usually update nahi karte. UI se purana delete karke naya add karte hain.
       // Par interface follow karne ke liye yahan exception chhod dete hain.
       throw new DAOException("Update not required for Mapping Table. Delete and Add anew.");
    }

    public void delete(int code,Connection connection) throws DAOException
    {
        if(code <= 0) throw new DAOException("Invalid code : " + code);
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
             preparedStatement = connection.prepareStatement("select * from test_package_details where code=?");
            preparedStatement.setInt(1, code);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Code : " + code + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();

            preparedStatement = connection.prepareStatement("delete from test_package_details where code=?");
            preparedStatement.setInt(1, code);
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
                  
            }catch(Exception sqlExcption)
            {
                
            }
        }
    }
    }
    // --- PRO LEVEL METHOD ---
    public void deleteByPackageCode(int packageCode) throws DAOException
    {

        Connection connection=null;
        PreparedStatement preparedStatement=null;
        if(packageCode <= 0) throw new DAOException("Invalid package code : " + packageCode);
        try
        {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("delete from test_package_details where package_code=?");
            preparedStatement.setInt(1, packageCode);
            preparedStatement.executeUpdate(); // Ye ek baar mein us package ke saare tests uda dega!
            
        } catch(Exception exception) {
                        
                        throw new DAOException(exception.getMessage());
            }finally
                    {
                        try
                        {
                            DAOConnection.closeConnection(null,preparedStatement,connection);
                        }catch(Exception exception)
                        {
                            throw new DAOException(exception.getMessage()); 
                        }
                    }
        
    }

    public List<TestPackageDetailsDTO> getAll() throws DAOException
    {
List<TestPackageDetailsDTO> testPackageDetailsDTOList = new ArrayList<>();
       Connection connection=null;
       Statement statement=null;
       ResultSet resultSet=null;
        try
        {
             connection = DAOConnection.getConnection();
             statement = connection.createStatement();
             resultSet = statement.executeQuery("select * from test_package_details");
            
            while(resultSet.next())
            {
                TestPackageDetailsDTO testPackageDetailsDTO = new TestPackageDetailsDTOImpl();
                testPackageDetailsDTO.setCode(resultSet.getInt("code"));
                testPackageDetailsDTO.setPackageCode(resultSet.getInt("package_code"));
                testPackageDetailsDTO.setTestMasterId(resultSet.getInt("test_master_id"));
                
                testPackageDetailsDTOList.add(testPackageDetailsDTO);
            }
            
            resultSet.close();
            statement.close();
            connection.close();
            
        } catch(Exception exception) {
                        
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
        
        
        return testPackageDetailsDTOList;
    }

    public TestPackageDetailsDTO getByCode(int code) throws DAOException
    {
        throw new DAOException("Not yet implemented");
    }

    // --- SABSE ZAROORI METHOD ---
    public List<TestPackageDetailsDTO> getByPackageCode(int packageCode) throws DAOException
    {
        if(packageCode <= 0) throw new DAOException("Invalid package code : " + packageCode);
        List<TestPackageDetailsDTO> list = null;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        boolean found = false;
        try
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from test_package_details where package_code=?");
            preparedStatement.setInt(1, packageCode);
             resultSet = preparedStatement.executeQuery();
            
            list = new ArrayList<>();
            while(resultSet.next())
            {
                TestPackageDetailsDTO dto = new TestPackageDetailsDTOImpl();
                dto.setCode(resultSet.getInt("code"));
                dto.setPackageCode(resultSet.getInt("package_code"));
                dto.setTestMasterId(resultSet.getInt("test_master_id"));
                list.add(dto);
                found = true;
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            
            if(found == false) throw new DAOException("No tests found for package code : " + packageCode);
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
}