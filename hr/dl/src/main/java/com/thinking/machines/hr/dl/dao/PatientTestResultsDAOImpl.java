package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;

import java.sql.*;
import java.util.*;

public class PatientTestResultsDAOImpl implements PatientTestResultsDAO
{
    // --- 1. ADD METHOD ---
    public void add(PatientTestResultsDTO patientTestResultsDTO,Connection connection) throws DAOException
    {
        if(patientTestResultsDTO == null) throw new DAOException("patientTestResultsDTO is null");
        
        int labNo = patientTestResultsDTO.getLabNo();
        int testId = patientTestResultsDTO.getTestId();
        int paramId = patientTestResultsDTO.getParamId();
        String observedValue = patientTestResultsDTO.getObservedValue();
        boolean isAbnormal = patientTestResultsDTO.getIsAbnormal();

        // Validations
        if(labNo <= 0) throw new DAOException("Invalid lab No: " + labNo);
        if(testId <= 0) throw new DAOException("Invalid test Id: " + testId);
        if(paramId <= 0) throw new DAOException("Invalid parameter Id: " + paramId);
        
        if(observedValue != null) {
            observedValue = observedValue.trim();
            if(observedValue.length() == 0) observedValue = null;
        }
            PreparedStatement preparedStatement=null;
            ResultSet resultSet=null;
        try {
                    
            // Note: Hum yahan labNo, testId aur paramId ke foreign key checks skip kar rahe hain 
            // kiyonki UI se humesha valid data hi aayega (UI dropdowns/lists se).
            
            preparedStatement = connection.prepareStatement(
                "insert into patient_test_results(lab_no, test_id, param_id, observed_value, is_abnormal) values(?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );
            
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2, testId);
            preparedStatement.setInt(3, paramId);
            
            if(observedValue == null) preparedStatement.setNull(4, java.sql.Types.VARCHAR);
            else preparedStatement.setString(4, observedValue);
            
            preparedStatement.setBoolean(5, isAbnormal);

            preparedStatement.executeUpdate();
            
             resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int resultId = resultSet.getInt(1);
            patientTestResultsDTO.setResultId(resultId);
                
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
                DAOConnection.closeConnection(resultSet,preparedStatement,null);
                              
            }catch(Exception exception)
            {
                throw new DAOException(exception.getMessage());
            }
        }
    }

    // --- 2. UPDATE METHOD ---
    public void update(PatientTestResultsDTO patientTestResultsDTO,Connection connection) throws DAOException
    {
        if(patientTestResultsDTO == null) throw new DAOException("patientTestResultsDTO is null");
        
        int resultId = patientTestResultsDTO.getResultId();
        int labNo = patientTestResultsDTO.getLabNo();
        int testId = patientTestResultsDTO.getTestId();
        int paramId = patientTestResultsDTO.getParamId();
        String observedValue = patientTestResultsDTO.getObservedValue();
        boolean isAbnormal = patientTestResultsDTO.getIsAbnormal();

        if(resultId <= 0) throw new DAOException("Invalid result Id: " + resultId);
        if(labNo <= 0) throw new DAOException("Invalid lab No: " + labNo);
        if(testId <= 0) throw new DAOException("Invalid test Id: " + testId);
        if(paramId <= 0) throw new DAOException("Invalid parameter Id: " + paramId);
        
        if(observedValue != null) {
            observedValue = observedValue.trim();
            if(observedValue.length() == 0) observedValue = null;
        }
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        try {
             preparedStatement = connection.prepareStatement("select result_id from patient_test_results where result_id=?");
            preparedStatement.setInt(1, resultId);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Result Id : " + resultId + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();

            preparedStatement = connection.prepareStatement(
                "update patient_test_results set lab_no=?, test_id=?, param_id=?, observed_value=?, is_abnormal=? where result_id=?"
            );
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2, testId);
            preparedStatement.setInt(3, paramId);
            
            if(observedValue == null) preparedStatement.setNull(4, java.sql.Types.VARCHAR);
            else preparedStatement.setString(4, observedValue);
            
            preparedStatement.setBoolean(5, isAbnormal);
            preparedStatement.setInt(6, resultId);
            
            preparedStatement.executeUpdate();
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
            
                DAOConnection.closeConnection(resultSet,preparedStatement,null);


        }
    }


   public void deleteByLabNoAndParamId(int labNo,int paramId) throws DAOException
   {
    System.out.println("Param id  is:"+paramId);
if(labNo<=0)  throw new DAOException("Invalid lab No: " + labNo);
if(labNo<=0)  throw new DAOException("Invalid parameter Id: " + paramId);

        PreparedStatement preparedStatement=null;
        Connection connection=null;
        ResultSet resultSet=null;
        try {
            connection=DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_test_results where lab_no=? and param_id=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2,paramId);
            
            resultSet= preparedStatement.executeQuery();
            
            if(resultSet.next()==false)
            {
                throw new DAOException("Invalid LabNo or parameter Name");
            }

             preparedStatement = connection.prepareStatement("delete from patient_test_results where lab_no=? and param_id=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2,paramId);
            
            int rowsDeleted= preparedStatement.executeUpdate();
            
            
            if(rowsDeleted == 0) {
                preparedStatement.close();
                connection.close();
                throw new DAOException("Invalid lab No or parameter Name");
            }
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
            try
            {
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                              
            }catch(Exception sqlExcption)
            {
                
            }
        }
   }
   public void deleteByLabNoAndTestId(int labNo,int testId) throws DAOException
   {

if(labNo<=0)  throw new DAOException("Invalid lab No: " + labNo);
if(testId<=0)  throw new DAOException("Invalid test Id: " + testId);

        PreparedStatement preparedStatement=null;
        Connection connection=null;
        ResultSet resultSet=null;
        try {
            connection=DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_test_results where lab_no=? and test_id=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2,testId);
            
            resultSet= preparedStatement.executeQuery();
            
            if(resultSet.next()==false)
            {
                throw new DAOException("Invalid LabNo or testId");
            }

            connection=DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("delete from patient_test_results where lab_no=? and test_id=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2,testId);
            
            int rowsDeleted= preparedStatement.executeUpdate();
            
            
            if(rowsDeleted == 0) {
                preparedStatement.close();
                connection.close();
                throw new DAOException("Invalid invalid test name or lab no");
            }
        }  catch(Exception exception) {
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
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                              
            }catch(Exception sqlExcption)
            {
                
            }
        }

   }

    // --- 3. NORMAL DELETE METHOD ---
    public void delete(int resultId,Connection connection) throws DAOException
    {
        if(resultId <= 0) throw new DAOException("Invalid result Id: " + resultId);
        PreparedStatement preparedStatement=null;
        try {
            
             preparedStatement = connection.prepareStatement("delete from patient_test_results where result_id=?");
            preparedStatement.setInt(1, resultId);
            int rowsDeleted = preparedStatement.executeUpdate();
            
            if(rowsDeleted == 0) {
                preparedStatement.close();
                connection.close();
                throw new DAOException("Result Id : " + resultId + " doesn't exist");
            }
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
                DAOConnection.closeConnection(null,preparedStatement,null);
                              
            }catch(Exception sqlExcption)
            {
                
            }
        }
    }

    // --- 4. GET BY LAB NO (Poore bill ke liye) ---
    public List<PatientTestResultsDTO> getByLabNo(int labNo) throws DAOException
    {

        if(labNo <= 0) throw new DAOException("Invalid lab No: " + labNo);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        List<PatientTestResultsDTO> list = new ArrayList<>();
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_test_results where lab_no=?");
            preparedStatement.setInt(1, labNo);
             resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) {
                PatientTestResultsDTO dto = new PatientTestResultsDTOImpl();
                dto.setResultId(resultSet.getInt("result_id"));
                dto.setLabNo(resultSet.getInt("lab_no"));
                dto.setTestId(resultSet.getInt("test_id"));
                dto.setParamId(resultSet.getInt("param_id"));
                dto.setObservedValue(resultSet.getString("observed_value"));
                dto.setIsAbnormal(resultSet.getBoolean("is_abnormal"));
                list.add(dto);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            
        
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

    // --- 5. GET BY LAB NO AND TEST ID (Specific test print karne ke liye) ---
    public List<PatientTestResultsDTO> getByLabNoAndTestId(int labNo, int testId) throws DAOException
    {
        if(labNo <= 0) throw new DAOException("Invalid lab No: " + labNo);
        if(testId <= 0) throw new DAOException("Invalid test Id: " + testId);
        
        List<PatientTestResultsDTO> list = new ArrayList<>();
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_test_results where lab_no=? and test_id=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.setInt(2, testId);
            resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) {
                PatientTestResultsDTO dto = new PatientTestResultsDTOImpl();
                dto.setResultId(resultSet.getInt("result_id"));
                dto.setLabNo(resultSet.getInt("lab_no"));
                dto.setTestId(resultSet.getInt("test_id"));
                dto.setParamId(resultSet.getInt("param_id"));
                dto.setObservedValue(resultSet.getString("observed_value"));
                dto.setIsAbnormal(resultSet.getBoolean("is_abnormal"));
                list.add(dto);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            
        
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
// --- 6. AAPKA SPECIAL METHOD (Isme aapko apna jadoo dikhana hai!) --- 
public void deleteByLabNoAndTestId(int labNo, int testId,Connection connection) throws DAOException
{
if(labNo<=0) throw new DAOException("Invalid lab NO");
if(testId<=0) throw new DAOException("Invalid test Id");
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
preparedStatement=connection.prepareStatement("select * from patient_entry where lab_no=?");
preparedStatement.setInt(1,labNo);
 resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
throw new DAOException("lab NO :"+labNo+" doesn't exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("select * from test_master where test_id=?");
preparedStatement.setInt(1,testId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
throw new DAOException("test Id :"+testId+" doesn't exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("delete from patient_test_results where lab_no=? and test_id=?");
preparedStatement.setInt(1,labNo);
preparedStatement.setInt(2,testId);
preparedStatement.executeUpdate();
}catch(Exception exception) {
            
             throw new DAOException(exception.getMessage());
  }finally
         {
             try
             {
                 DAOConnection.closeConnection(resultSet,preparedStatement,null);
            }catch(Exception exception)
             {
                 throw new DAOException(exception.getMessage()); 
             }
         }
      
  }






 
public void deleteByLabNoAndParamId(int labNo, int paramId,Connection connection) throws DAOException
{
if(labNo<=0) throw new DAOException("Invalid lab NO");
if(paramId<=0) throw new DAOException("Invalid param Id");
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
preparedStatement=connection.prepareStatement("select * from patient_entry where lab_no=?");
preparedStatement.setInt(1,labNo);
 resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
throw new DAOException("lab NO :"+labNo+" doesn't exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("select * from test_parameters where  param_id=?");
preparedStatement.setInt(1,paramId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
throw new DAOException("pram Id :"+paramId+" doesn't exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("delete from patient_test_results where lab_no=? and param_id=?");
preparedStatement.setInt(1,labNo);
preparedStatement.setInt(2,paramId);
preparedStatement.executeUpdate();
}catch(Exception exception) {
            
             throw new DAOException(exception.getMessage());
  }finally
         {
             try
             {
                 DAOConnection.closeConnection(resultSet,preparedStatement,null);
            }catch(Exception exception)
             {
                 throw new DAOException(exception.getMessage()); 
             }
         }
      
  }


    // --- 7. DELETE BY LAB NO (Poore patient ka saara result udane ke liye) ---
    public void deleteByLabNo(int labNo) throws DAOException
    {
        if(labNo <= 0) throw new DAOException("Invalid lab No: " + labNo);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        try {
             connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("delete from patient_test_results where lab_no=?");
            preparedStatement.setInt(1, labNo);
            preparedStatement.executeUpdate();
            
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
}