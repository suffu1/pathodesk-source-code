package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*; // Enum import kiya

import java.sql.*;
import java.math.*;
import java.util.*;

public  class PatientTestDetailsDAOImpl implements PatientTestDetailsDAO
{
    public void add(PatientTestDetailsDTO patientTestDetailsDTO,Connection connection) throws DAOException
    {
        if(patientTestDetailsDTO == null) throw new DAOException("PatientTestDetails DTO is null");    
        int labNo = patientTestDetailsDTO.getLabNo();
        int testId = patientTestDetailsDTO.getTestId();
        TEST_TYPE testType = patientTestDetailsDTO.getTestType();
        BigDecimal rate = patientTestDetailsDTO.getRate();

        if(labNo <= 0) throw new DAOException("Invalid Lab No : " + labNo);
        if(testId <= 0) throw new DAOException("Invalid Test Id : " + testId);
        if(testType == null) throw new DAOException("Test Type cannot be null");
        if(rate != null && rate.signum() == -1) throw new DAOException("Rate cannot be negative");

        // Enum ko Database String me convert karna (Sirf Database me insert karne ke liye)
ResultSet resultSet=null;
PreparedStatement preparedStatement=null;        
        try
        {
            // 1. Lab No Check
            preparedStatement = connection.prepareStatement("select lab_no from patient_entry where lab_no=?");
            preparedStatement.setInt(1, labNo);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                throw new DAOException("Lab No : " + labNo + " doesn't exist in Patient Entry");
            }
            resultSet.close();
            preparedStatement.close();

            // 2. Smart Validation with Enum (Direct Enum comparison - Fast & Secure!)
            if(testType == TEST_TYPE.SINGLE_TEST) {
                preparedStatement = connection.prepareStatement("select test_id from test_master where test_id=?");
                preparedStatement.setInt(1, testId);
                resultSet = preparedStatement.executeQuery();
                if(resultSet.next() == false) {
                    resultSet.close();
                    preparedStatement.close();
                    throw new DAOException("Single Test ID : " + testId + " doesn't exist in Test Master");
                }
                resultSet.close();
                preparedStatement.close();



preparedStatement = connection.prepareStatement("select test_id from patient_test_details where test_id=? and lab_no=?");
                preparedStatement.setInt(1, testId);
                preparedStatement.setInt(2, labNo);
                resultSet = preparedStatement.executeQuery();
                if(resultSet.next()) {
                    resultSet.close();
                    preparedStatement.close();
                    throw new DAOException("test_id  : " + testId + " already exist in Test Master");
                }
                resultSet.close();
                preparedStatement.close();




            } else if(testType == TEST_TYPE.PACKAGE) {
                preparedStatement = connection.prepareStatement("select code from test_package where code=?");
                preparedStatement.setInt(1, testId);
                resultSet = preparedStatement.executeQuery();
                if(resultSet.next() == false) {
                    resultSet.close();
                    preparedStatement.close();
                    throw new DAOException("Package Code : " + testId + " doesn't exist in Test Package");
                }
                resultSet.close();
                preparedStatement.close();

                preparedStatement = connection.prepareStatement("select code from patient_test_details where code=? and lab_no=?");
                preparedStatement.setInt(1, testId);
                preparedStatement.setInt(2, labNo);
                resultSet = preparedStatement.executeQuery();
                if(resultSet.next()) {
                    resultSet.close();
                    preparedStatement.close();
                    throw new DAOException("Package Code : " + testId + " already exist in Test Package");
                }
                resultSet.close();
                preparedStatement.close();
            }

            // 3. Insert into database
            preparedStatement = connection.prepareStatement(
                "insert into patient_test_details(lab_no, test_id, test_type, rate) values(?,?,?,?)", 
                Statement.RETURN_GENERATED_KEYS
            );
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2, testId);
            preparedStatement.setString(3, testType.getDbValue()); // DB wali string pass ki
            
            if(rate == null) preparedStatement.setNull(4, java.sql.Types.DECIMAL);
            else preparedStatement.setBigDecimal(4, rate);
            
            preparedStatement.executeUpdate();
            
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int id = resultSet.getInt(1);
            patientTestDetailsDTO.setId(id);
        }  catch(Exception exception) {
           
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

    public void update(PatientTestDetailsDTO patientTestDetailsDTO) throws DAOException
    {
        throw new DAOException("It is not required to call");
    }

public void deleteByLabNoAndTestId(int labNo,int testId,Connection connection) throws DAOException
{

       if(labNo<=0) throw new DAOException ("invalid lab No "+labNo);
        if(testId <= 0) throw new DAOException("Invalid Test ID : " + testId);
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
             preparedStatement = connection.prepareStatement("select id from patient_test_details where test_id =?");
            preparedStatement.setInt(1, testId);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("ID : " + testId+ " doesn't exist");
            }
            preparedStatement.close();
            resultSet.close();
             preparedStatement = connection.prepareStatement("select id from patient_test_details where lab_no =?");
            preparedStatement.setInt(1, labNo);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("lab No : " + labNo+ " doesn't exist");
            }
            preparedStatement.close();
            preparedStatement = connection.prepareStatement("delete from patient_test_details where test_id=? and lab_no=?");
            preparedStatement.setInt(1, testId);
            preparedStatement.setInt(2, labNo);
            preparedStatement.executeUpdate();
        }  catch(Exception exception) {
           try
           {
            if(connection!=null) 
            {
                connection.rollback();
            }
            exception.printStackTrace();
            throw new DAOException(exception.getMessage());
           }catch(SQLException sqlException)
           {
           }
           exception.printStackTrace();
            throw new DAOException(exception.getMessage());
        }finally
        {
            
            
                DAOConnection.closeConnection(resultSet,preparedStatement,null);
                  
                        }
    }

    public void delete(int id,Connection connection) throws DAOException
    {
        if(id <= 0) throw new DAOException("Invalid ID : " + id);
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
             preparedStatement = connection.prepareStatement("select id from patient_test_details where id=?");
            preparedStatement.setInt(1, id);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("ID : " + id + " doesn't exist");
            }
            preparedStatement.close();
            preparedStatement = connection.prepareStatement("delete from patient_test_details where id=?");
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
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
           exception.printStackTrace();
            throw new DAOException(exception.getMessage());
        }finally
        {
            
            
                DAOConnection.closeConnection(resultSet,preparedStatement,null);
                  
                        }
    }

    public void deleteByLabNo(int labNo) throws DAOException
    {
        if(labNo <= 0) throw new DAOException("Invalid Lab No : " + labNo);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        try
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("delete from patient_test_details where lab_no=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.executeUpdate();
            
            preparedStatement.close();
            connection.close();
        }catch(Exception exception) {
            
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

    public List<PatientTestDetailsDTO> getAll() throws DAOException
{
     List<PatientTestDetailsDTO> patientTestDetailsDTOList=new ArrayList<>();
     Connection connection=null;
     PreparedStatement preparedStatement=null;
     ResultSet resultSet=null;
     try
     {
 connection=DAOConnection.getConnection();
  preparedStatement=connection.prepareStatement("select * from patient_test_details");
 resultSet=preparedStatement.executeQuery();
PatientTestDetailsDTO patientTestDetailsDTO=null;
while(resultSet.next())
{
patientTestDetailsDTO=new PatientTestDetailsDTOImpl();
patientTestDetailsDTO.setId(resultSet.getInt("id"));
patientTestDetailsDTO.setLabNo(resultSet.getInt("lab_no")); //lab_no, test_id, test_type, rate
patientTestDetailsDTO.setTestId(resultSet.getInt("test_id"));
if(resultSet.getString("test_type")!=null)
{
if(resultSet.getString("test_type").equalsIgnoreCase("single Test")) patientTestDetailsDTO.setTestType(TEST_TYPE.SINGLE_TEST);
else  patientTestDetailsDTO.setTestType(TEST_TYPE.PACKAGE);
}
patientTestDetailsDTO.setRate(resultSet.getBigDecimal("rate"));
patientTestDetailsDTOList.add(patientTestDetailsDTO);
}
     }catch(Exception exception) {
            
             throw new DAOException(exception.getMessage());
         }finally
         {
             try
             {
                 DAOConnection.closeConnection(resultSet,preparedStatement,connection);
             }catch(Exception sqlException)
             {
                 throw new DAOException(sqlException.getMessage()); 
             }
         }
         return patientTestDetailsDTOList;
    }

    public PatientTestDetailsDTO getById(int id) throws DAOException
    {
        throw new DAOException("Not yet implemented");
    }

    // Ek patient (LabNo) ke saare tests laane ke liye (With DB String to Java Enum Conversion)
    public List<PatientTestDetailsDTO> getByLabNo(int labNo) throws DAOException
    {
        if(labNo <= 0) throw new DAOException("Invalid Lab No : " + labNo);
        List<PatientTestDetailsDTO> list = null;
Connection connection=null;
ResultSet resultSet=null;
PreparedStatement preparedStatement=null;
        try
        {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_test_details where lab_no=?");
            preparedStatement.setInt(1, labNo);
            resultSet = preparedStatement.executeQuery();
            
            list = new ArrayList<>();
            while(resultSet.next())
            {
                PatientTestDetailsDTO dto = new PatientTestDetailsDTOImpl();
                dto.setId(resultSet.getInt("id"));
                dto.setLabNo(resultSet.getInt("lab_no"));
                dto.setTestId(resultSet.getInt("test_id"));
                
                // DB se String nikali aur Enum me convert ki
                String dbType = resultSet.getString("test_type");
                if(dbType.equalsIgnoreCase("Single Test")) {
                    dto.setTestType(TEST_TYPE.SINGLE_TEST);
                } else {
                    dto.setTestType(TEST_TYPE.PACKAGE);
                }
                
                dto.setRate(resultSet.getBigDecimal("rate"));
                list.add(dto);

            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            
    
            return list;
            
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
}