package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;


import java.sql.*;
import java.math.*;
import java.util.*;

public class TestPackageDAOImpl implements TestPackageDAO
{
    public void addAll(TestPackageDTO testPackageDTO,java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOList) throws DAOException
    {
        if(testPackageDTO == null) throw new DAOException("Test Package DTO is null");
          if(testPackageDetailsDTOList==null || testPackageDetailsDTOList.size()==0) throw new DAOException("Test test name is required");        
        String title = testPackageDTO.getTitle();
        BigDecimal packageRate = testPackageDTO.getPackageRate();
        boolean isActive = testPackageDTO.getIsActive();

        if(title == null) throw new DAOException("Title is null");
        title = title.trim();
        if(title.length() == 0) throw new DAOException("Length of title is zero");
        
        if(packageRate == null) throw new DAOException("Package rate is required");
        if(packageRate.signum() == -1) throw new DAOException("Package rate cannot be negative");
Connection connection=null;
ResultSet resultSet=null;
PreparedStatement preparedStatement=null;
        try
        {
            connection = DAOConnection.getConnection();
            connection.setAutoCommit(false);
            connection.setAutoCommit(false);            
            preparedStatement = connection.prepareStatement("select code from test_package where title=?");
            preparedStatement.setString(1, title);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next())
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Package title : " + title + " already exists");
            }
            resultSet.close();
            preparedStatement.close();

            preparedStatement = connection.prepareStatement("insert into test_package(title, package_rate, is_active) values(?,?,?)", Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, title);
            preparedStatement.setBigDecimal(2, packageRate);
            preparedStatement.setBoolean(3, isActive);
    
            preparedStatement.executeUpdate();
            connection.commit();
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int code = resultSet.getInt(1);
            testPackageDTO.setCode(code);

TestPackageDetailsDAO testPackageDetailsDAO=new TestPackageDetailsDAOImpl();
for(TestPackageDetailsDTO testPackageDetailsDTO:testPackageDetailsDTOList)
{                                               
testPackageDetailsDTO.setPackageCode(testPackageDTO.getCode());
testPackageDetailsDAO.add(testPackageDetailsDTO,connection);
}

           resultSet.close();
            preparedStatement.close();
        }  catch(Exception exception) {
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
                if(connection!=null)connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                            
            }catch(SQLException sqlExcption)
            {
                
            }
        }
    }

public void updateAll(TestPackageDTO testPackageDTO,java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOListToAdd,java.util.List<TestPackageDetailsDTO> testPackageDetailsDTOListToDelete) throws DAOException
    {
        if(testPackageDTO == null) throw new DAOException("Test Package DTO is null");
        
        int code = testPackageDTO.getCode();
        String title = testPackageDTO.getTitle();
        BigDecimal packageRate = testPackageDTO.getPackageRate();
        boolean isActive = testPackageDTO.getIsActive();

        if(code <= 0) throw new DAOException("Invalid package code : " + code);
        if(title == null) throw new DAOException("Title is null");
        title = title.trim();
        if(title.length() == 0) throw new DAOException("Length of title is zero");
        

        if(packageRate.signum() == -1) throw new DAOException("Package rate cannot be negative");
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        try
        {
             connection = DAOConnection.getConnection();
           connection.setAutoCommit(false);
            preparedStatement = connection.prepareStatement("select * from test_package where code=?");
            preparedStatement.setInt(1, code);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Package code : " + code + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();

            preparedStatement = connection.prepareStatement("select code from test_package where title=? and code<>?");
            preparedStatement.setString(1, title);
            preparedStatement.setInt(2, code);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next())
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Package title : " + title + " already exists");
            }
            resultSet.close();
            preparedStatement.close();
            preparedStatement = connection.prepareStatement("update test_package set title=?, package_rate=?, is_active=? where code=?");
            preparedStatement.setString(1, title);
            preparedStatement.setBigDecimal(2, packageRate);
            preparedStatement.setBoolean(3, isActive);
            preparedStatement.setInt(4, code);
            preparedStatement.executeUpdate();

            TestPackageDetailsDAO testPackageDetailsDAO=new TestPackageDetailsDAOImpl();
  for(TestPackageDetailsDTO testPackageDetailsDTO:testPackageDetailsDTOListToAdd)
  { 
    testPackageDetailsDTO.setPackageCode(code);                                                
     testPackageDetailsDAO.add(testPackageDetailsDTO,connection);
  }

for(TestPackageDetailsDTO testPackageDetailsDTO:testPackageDetailsDTOListToDelete)
  {
        testPackageDetailsDTO.setPackageCode(code);                                                
    testPackageDetailsDAO.delete(testPackageDetailsDTO.getCode(),connection);
  }
connection.commit();
        }catch(Exception exception) {
           try
           {
            if(connection!=null && !connection.getAutoCommit()) 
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
                if(connection!=null)connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                              
            }catch(SQLException sqlExcption)
            {
                
            }
        }
    }
public void softDelete(int code) throws DAOException
{
        if(code <= 0) throw new DAOException("Invalid package code : " + code);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
             connection = DAOConnection.getConnection();
            connection.setAutoCommit(false);
            preparedStatement = connection.prepareStatement("select * from test_package where code=?");
            preparedStatement.setInt(1, code);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Package code : " + code + " doesn't exist");
            }
            resultSet.close();
                preparedStatement.close();
                // SOFT DELETE: Hum row delete nahi kar rahe, sirf is_active = false kar rahe hain
                preparedStatement = connection.prepareStatement("update test_package set is_active=false where code=?");
            preparedStatement.setInt(1, code);
            preparedStatement.executeUpdate();
           connection.commit();
        }   catch(Exception exception) {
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
                if(connection!=null)connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                              
            }catch(SQLException sqlExcption)
            {
                
            }
        }
}
    public void deleteAll(int code) throws DAOException
    {
     if(code<=0) throw new DAOException("Invalid  code "+code);
     Connection connection=null;
     ResultSet resultSet=null;
     PreparedStatement preparedStatement=null;
     try
     {
        connection=DAOConnection.getConnection();
       connection.setAutoCommit(false);
       preparedStatement=connection.prepareStatement("select id from patient_test_details where test_type='package' and test_id=?");
       preparedStatement.setInt(1,code);
       resultSet=preparedStatement.executeQuery();
     if(resultSet.next())
     {
        throw new DAOException("Cannot Hard Delete! This package is billed to patients. Please uncheck 'Is Active' to disable it.");
     }
     resultSet.close();
     preparedStatement.close();
     preparedStatement=connection.prepareStatement("delete from test_package_details where package_code=?");
     preparedStatement.setInt(1,code);
     preparedStatement.executeUpdate();
     
     resultSet.close();
     preparedStatement.close();
     preparedStatement=connection.prepareStatement("delete from test_package where code=?");
     preparedStatement.setInt(1,code);
     preparedStatement.executeUpdate();
     connection.commit();
     }catch(Exception exception)
     {
        try
        {
        if(connection!=null) connection.rollback();
        }catch(SQLException sqlException)
        {}
        throw new DAOException(exception.getMessage());
     }finally
     {
        try
        {
            if(connection!=null) connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
        }catch(SQLException sqlException)
        {
            throw new DAOException(sqlException.getMessage());
        }
     }
    }

    public List<TestPackageDTO> getAll() throws DAOException
    {
        List<TestPackageDTO> testPackageDTOList = null;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from test_package");
             resultSet = preparedStatement.executeQuery();
            
            testPackageDTOList = new ArrayList<>();
            TestPackageDTO testPackageDTO;
            while(resultSet.next())
            {
                testPackageDTO = new TestPackageDTOImpl();
                testPackageDTO.setCode(resultSet.getInt("code"));
                testPackageDTO.setTitle(resultSet.getString("title"));
                testPackageDTO.setPackageRate(resultSet.getBigDecimal("package_rate"));
                testPackageDTO.setIsActive(resultSet.getBoolean("is_active"));
                testPackageDTOList.add(testPackageDTO);
            }
            resultSet.close();
            
            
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
            return testPackageDTOList;
    }

    public TestPackageDTO getByCode(int code) throws DAOException
    {
        if(code <= 0) throw new DAOException("Invalid package code : " + code);
        TestPackageDTO testPackageDTO = null;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from test_package where code=?");
            preparedStatement.setInt(1, code);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Package code : " + code + " doesn't exist");
            }
            testPackageDTO = new TestPackageDTOImpl();
            testPackageDTO.setCode(resultSet.getInt("code"));
            testPackageDTO.setTitle(resultSet.getString("title"));
            testPackageDTO.setPackageRate(resultSet.getBigDecimal("package_rate"));
            testPackageDTO.setIsActive(resultSet.getBoolean("is_active"));
            
            resultSet.close();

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
            return testPackageDTO;
          
    }

    public TestPackageDTO getByTitle(String title) throws DAOException
    {
        if(title == null) throw new DAOException("Title is null");
        title = title.trim();
        if(title.length() == 0) throw new DAOException("Length of title is zero");
        
        TestPackageDTO testPackageDTO = null;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from test_package where title=?");
            preparedStatement.setString(1, title);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                return null;
            }
            testPackageDTO = new TestPackageDTOImpl();
            testPackageDTO.setCode(resultSet.getInt("code"));
            testPackageDTO.setTitle(resultSet.getString("title"));
            testPackageDTO.setPackageRate(resultSet.getBigDecimal("package_rate"));
            testPackageDTO.setIsActive(resultSet.getBoolean("is_active"));
            
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return testPackageDTO;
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

    public boolean codeExists(int code) throws DAOException
    {
        if(code <= 0) throw new DAOException("Invalid package code : " + code);
        boolean exists;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
             connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select code from test_package where code=?");
            preparedStatement.setInt(1, code);
             resultSet = preparedStatement.executeQuery();
            exists = resultSet.next();
            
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

    public boolean titleExists(String title) throws DAOException
    {
        if(title == null) throw new DAOException("Title is null");
        title = title.trim();
        if(title.length() == 0) throw new DAOException("Length of title is zero");
        Connection connection=null;
        ResultSet resultSet=null;
        PreparedStatement preparedStatement=null;
        boolean exists=false;
        try
        {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("select code from test_package where title=?");
            preparedStatement.setString(1, title);
             resultSet = preparedStatement.executeQuery();
            exists = resultSet.next();
            
            resultSet.close();
          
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
            return exists;
    }
}