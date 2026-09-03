package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.sql.*;
import java.util.*;
import java.math.*;

public class DoctorMasterDAOImpl implements DoctorMasterDAO
{
    // --- 1. ADD DOCTOR ---
    public void add(DoctorMasterDTO doctorMasterDTO) throws DAOException
    {
        if(doctorMasterDTO == null) throw new DAOException("DoctorMasterDTO is null");
        String doctorName = doctorMasterDTO.getDoctorName();
        String degree = doctorMasterDTO.getDegree();
        String address1 = doctorMasterDTO.getAddress1();
        String address2 = doctorMasterDTO.getAddress2();
        String emailId = doctorMasterDTO.getEmailId();
        String city = doctorMasterDTO.getCity();
        String contactNo = doctorMasterDTO.getContactNo();
        BigDecimal commissionPercentage = doctorMasterDTO.getCommissionPercentage();

        // Validations
        if(doctorName == null || doctorName.trim().length() == 0) throw new DAOException("Doctor Name is required");
        
        // contact_no Validation (10 digits check)
        if(contactNo != null)
{
if( contactNo.trim().length() != 10) throw new DAOException("Contact number must be exactly 10 digits");
        for(int i=0; i<contactNo.length(); i++) {
            if(!Character.isDigit(contactNo.charAt(i))) throw new DAOException("Contact number must contain only digits");
        }
}
Connection connection=null;
ResultSet resultSet=null;
PreparedStatement preparedStatement=null;
        try {
          connection = DAOConnection.getConnection();  
          connection.setAutoCommit(false);
       preparedStatement=null;
             resultSet=null; 
if(contactNo!=null)
{

            // Check if contact already exists
preparedStatement = connection.prepareStatement("select doctor_id from doctor_master where contact_no=?");
            preparedStatement.setString(1, contactNo);
resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Contact Number " + contactNo + " already exists");
            }
            resultSet.close();
            preparedStatement.close();

}
            // Insert Query with NEW FIELDS
            preparedStatement = connection.prepareStatement("insert into doctor_master(doctor_name, degree, address1, address2, email_id, city, contact_no, commission_percentage) values(?,?,?,?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );
            preparedStatement.setString(1, doctorName.trim());
            
            if(degree == null) preparedStatement.setNull(2, Types.VARCHAR);
            else preparedStatement.setString(2, degree.trim());
            
            if(address1 == null) preparedStatement.setNull(3, Types.VARCHAR);
            else preparedStatement.setString(3, address1.trim());
            
            if(address2 == null) preparedStatement.setNull(4, Types.VARCHAR);
            else preparedStatement.setString(4, address2.trim());
            
            if(emailId == null) preparedStatement.setNull(5, Types.VARCHAR);
            else preparedStatement.setString(5, emailId.trim());
            
            if(city==null) preparedStatement.setNull(6,java.sql.Types.VARCHAR);
            else preparedStatement.setString(6, city.trim());

            if(contactNo==null) preparedStatement.setNull(7,java.sql.Types.VARCHAR);
            else  preparedStatement.setString(7, contactNo);
            
            if(commissionPercentage == null) preparedStatement.setNull(8, Types.DECIMAL);
            else preparedStatement.setBigDecimal(8, commissionPercentage);

            preparedStatement.executeUpdate();
            
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int doctorId = resultSet.getInt(1);
            doctorMasterDTO.setDoctorId(doctorId);
            connection.commit();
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
                if(connection!=null)connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                              
            }catch(SQLException sqlExcption)
            {
                
            }
        }
    }

    // --- 2. UPDATE DOCTOR ---
    public void update(DoctorMasterDTO doctorMasterDTO) throws DAOException
    {
        if(doctorMasterDTO == null) throw new DAOException("DoctorMasterDTO is null");
        int doctorId = doctorMasterDTO.getDoctorId();

        String doctorName=doctorMasterDTO.getDoctorName();
        String degree = doctorMasterDTO.getDegree();
        String address1 = doctorMasterDTO.getAddress1();
        String address2 = doctorMasterDTO.getAddress2();
        String emailId = doctorMasterDTO.getEmailId();
        String city = doctorMasterDTO.getCity();
        String contactNo = doctorMasterDTO.getContactNo();
        BigDecimal commissionPercentage = doctorMasterDTO.getCommissionPercentage();


        if(doctorId <= 0) throw new DAOException("Invalid Doctor ID : " + doctorId);
        if(doctorName == null) throw new DAOException("doctor Name is required");
doctorName=doctorName.trim();
if(doctorName.length() == 0) throw new DAOException("Doctor Name is required");      
        
        // contact_no Validation (10 digits check)
        if(contactNo != null)
{
if( contactNo.trim().length() != 10) throw new DAOException("Contact number must be exactly 10 digits");
        for(int i=0; i<contactNo.length(); i++) {
            if(!Character.isDigit(contactNo.charAt(i))) throw new DAOException("Contact number must contain only digits");
        }
}

          Connection connection=null;
          PreparedStatement preparedStatement=null;
          ResultSet resultSet=null;
          try {
            connection = DAOConnection.getConnection();
            connection.setAutoCommit(false);
            
            // Verify doctor exists
            preparedStatement = connection.prepareStatement("select doctor_id from doctor_master where doctor_id=?");
            preparedStatement.setInt(1, doctorId);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Doctor ID " + doctorId + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();

            preparedStatement = connection.prepareStatement(
                "update doctor_master set doctor_name=?, degree=?, address1=?, address2=?, email_id=?, city=?, contact_no=?, commission_percentage=? where doctor_id=?"
            );
            preparedStatement.setString(1, doctorName.trim());
            
            if(degree == null) preparedStatement.setNull(2, Types.VARCHAR);
            else preparedStatement.setString(2, degree.trim());
            
            if(address1 == null) preparedStatement.setNull(3, Types.VARCHAR);
            else preparedStatement.setString(3, address1.trim());
            
            if(address2 == null) preparedStatement.setNull(4, Types.VARCHAR);
            else preparedStatement.setString(4, address2.trim());
            
            if(emailId == null) preparedStatement.setNull(5, Types.VARCHAR);
            else preparedStatement.setString(5, emailId.trim());
            
            if(city==null) preparedStatement.setNull(6,java.sql.Types.VARCHAR);
            else preparedStatement.setString(6, city.trim());

            if(contactNo==null) preparedStatement.setNull(7,java.sql.Types.VARCHAR);
            else  preparedStatement.setString(7, contactNo);
            
            if(commissionPercentage == null) preparedStatement.setNull(8, Types.DECIMAL);
            else preparedStatement.setBigDecimal(8, commissionPercentage);

            preparedStatement.setInt(9, doctorId);
            preparedStatement.executeUpdate();
            connection.commit();
        } catch(Exception exception) {
            try
            {
                if(connection!=null) connection.rollback();
            }catch(SQLException sqlException)
            {
            }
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

    // --- 3. DELETE DOCTOR ---
    public void delete(int doctorId) throws DAOException
    {
        if(doctorId <= 0) throw new DAOException("Invalid Doctor ID : " + doctorId);
        Connection connection =null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
             connection = DAOConnection.getConnection();
             connection.setAutoCommit(false);
            preparedStatement = connection.prepareStatement("delete from doctor_master where doctor_id=?");
            preparedStatement.setInt(1, doctorId);
            int rowsDeleted = preparedStatement.executeUpdate();

            if(rowsDeleted == 0) {
                preparedStatement.close();
                connection.close();
                throw new DAOException("Doctor ID " + doctorId + " doesn't exist");
            }
             connection.commit();            
            preparedStatement.close();
            connection.close();
        }catch(Exception exception) {
            try
            {
                if(connection!=null) connection.rollback();
            }catch(SQLException sqlException)
            {
            }
            throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                if(connection!=null) connection.setAutoCommit(true);
                DAOConnection.closeConnection(null,preparedStatement,connection);
            }catch(SQLException sqlException)
            {
                throw new DAOException(sqlException.getMessage()); 
            }
        }
    }

    // --- 4. GET ALL DOCTORS ---
    public List<DoctorMasterDTO> getAll() throws DAOException
    {
        List<DoctorMasterDTO> doctors = new ArrayList<>();
        Connection connection=null;
        Statement statement=null;
        ResultSet resultSet=null;
        
        try {
            connection = DAOConnection.getConnection();
            statement = connection.createStatement();
             resultSet = statement.executeQuery("select * from doctor_master order by doctor_name");
            while(resultSet.next()) {
                doctors.add(extractDTO(resultSet));
            }
        }  catch(Exception exception) {
            
            throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                if(connection!=null) connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,null,connection);
                statement.close();
            }catch(SQLException sqlException)
            {
                throw new DAOException(sqlException.getMessage()); 
            }
        }
         return doctors;
    }

    // --- 5. GET BY ID ---
    public DoctorMasterDTO getById(int doctorId) throws DAOException
    {
        if(doctorId <= 0) throw new DAOException("Invalid Doctor ID : " + doctorId);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
             connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("select * from doctor_master where doctor_id=?");
            preparedStatement.setInt(1, doctorId);
             resultSet = preparedStatement.executeQuery();
        if(resultSet.next()==false)
        {
            resultSet.close();
            preparedStatement.close();
            connection.close();
            throw new DAOException("Invalid doctor Id :"+doctorId);
        }
            DoctorMasterDTO dto = extractDTO(resultSet);
        
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return dto;
        }  catch(Exception exception) {
            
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

    public boolean contactNoExists(String contactNo) throws DAOException
    {
        if(contactNo == null || contactNo.trim().length() == 0) return false;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select doctor_id from doctor_master where contact_no=?");
            preparedStatement.setString(1, contactNo);
             resultSet = preparedStatement.executeQuery();
            boolean exists = resultSet.next();
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return exists;
        }  catch(Exception exception) {
            
            throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
  
            }catch(DAOException daoException)
            {
                throw new DAOException(daoException.getMessage()); 
            }
        }
  
    }
// --- 7. GET BY CONTACT NO ---
    public DoctorMasterDTO getByContactNo(String contactNo) throws DAOException
    {
        if(contactNo == null || contactNo.trim().length() == 0) throw new DAOException("Contact Number is required");
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("select * from doctor_master where contact_no=?");
            preparedStatement.setString(1, contactNo.trim());
            
            resultSet = preparedStatement.executeQuery();
            

            DoctorMasterDTO dto = extractDTO(resultSet);
            
            return dto;
            
        }catch(Exception exception) {
            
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
        }    }

    public boolean doctorIdExists(int doctorId) throws DAOException
    {
    if(doctorId<=0) return false;
        boolean exists=false;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
            connection=DAOConnection.getConnection();
             preparedStatement=connection.prepareStatement("select * from doctor_master where doctor_id=?");
            preparedStatement.setInt(1,doctorId);
            resultSet=preparedStatement.executeQuery();
            exists=resultSet.next();
            resultSet.close();
            preparedStatement.close();
            connection.close();
        }catch(Exception exception) {
            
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
return exists;
    }
    // Helper Method (The Factory Machine)
    private DoctorMasterDTO extractDTO(ResultSet resultSet) throws SQLException
    {
        DoctorMasterDTO dto = new DoctorMasterDTOImpl();
        dto.setDoctorId(resultSet.getInt("doctor_id"));
        dto.setDoctorName(resultSet.getString("doctor_name"));
        dto.setDegree(resultSet.getString("degree"));
        dto.setAddress1(resultSet.getString("address1"));
        dto.setAddress2(resultSet.getString("address2"));
        dto.setEmailId(resultSet.getString("email_id"));
        dto.setCity(resultSet.getString("city"));
        dto.setContactNo(resultSet.getString("contact_no"));
        dto.setCommissionPercentage(resultSet.getBigDecimal("commission_percentage"));
        return dto;
    }
    
}