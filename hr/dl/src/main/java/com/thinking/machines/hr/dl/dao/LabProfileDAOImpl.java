package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;

import java.sql.*;

public class LabProfileDAOImpl implements LabProfileDAO 
{
public void add(LabProfileDTO dto) throws DAOException 
    {
        if(dto == null) throw new DAOException("Lab Profile DTO is null");
        
        // 100% Strict Validation - Koi bhi field khali nahi chalegi!
        if(dto.getLabName() == null || dto.getLabName().trim().length() == 0) throw new DAOException("Lab Name is required");
        if(dto.getAddress() == null || dto.getAddress().trim().length() == 0) throw new DAOException("Address is required");
        if(dto.getCity() == null || dto.getCity().trim().length() == 0) throw new DAOException("City is required");
        if(dto.getState() == null || dto.getState().trim().length() == 0) throw new DAOException("State is required");
        if(dto.getMobile1() == null || dto.getMobile1().trim().length() == 0) throw new DAOException("Mobile 1 is required");
        if(dto.getMobile2()==null) throw new DAOException("Mobile 2 is null");
         if(dto.getMobile2().trim().length()!=0 && dto.getMobile2().trim().length()!=10) throw new DAOException("Mobile 2 should of 10 digit number");
        if(dto.getEmail()==null || dto.getEmail().trim().length()==0) throw new DAOException("email is required");
        if(dto.getEmail().contains("@")==false)  throw new DAOException("Invalid email address");
        if(dto.getOwnerName() == null || dto.getOwnerName().trim().length() == 0) throw new DAOException("Owner Name is required");
        if(dto.getUserName() == null || dto.getUserName().trim().length() == 0) throw new DAOException("Username is required");
        if(dto.getPassword() == null || dto.getPassword().trim().length() == 0) throw new DAOException("Password is required");
 
  Connection connection=null;
  PreparedStatement preparedStatement=null;
  ResultSet resultSet=null;
        try 
         {
             if(isProfileExists()) {
                 throw new DAOException("Profile already exists! You can only update it.");
}
                 
 connection = DAOConnection.getConnection();
 connection.setAutoCommit(false);
             preparedStatement = connection.prepareStatement(
                "insert into lab_profile(lab_name, address, city,state, mobile1,mobile2,email,owner_name, user_name, password) values(?,?,?,?,?,?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            // Ab koi 'null ? ""' wali bewakufi nahi, direct trim() karke daalenge kiyonki upar validate ho chuka hai
            preparedStatement.setString(1, dto.getLabName().trim());
            preparedStatement.setString(2, dto.getAddress().trim());
            preparedStatement.setString(3, dto.getCity().trim());
            preparedStatement.setString(4, dto.getState().trim());
            preparedStatement.setString(5, dto.getMobile1().trim());
            preparedStatement.setString(6, dto.getMobile2().trim());
            preparedStatement.setString(7,dto.getEmail().trim());
            preparedStatement.setString(8, dto.getOwnerName().trim());
            preparedStatement.setString(9, dto.getUserName().trim());
            preparedStatement.setBoolean(10,dto.getIsTrialUsed());
            preparedStatement.setString(10, dto.getPassword().trim());
            preparedStatement.executeUpdate();
            
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int id = resultSet.getInt(1);
            dto.setId(id);
            
            connection.commit();
        } catch(SQLException sqlException) {
            try
            {
            if(connection!=null) connection.rollback();

            }catch(Exception exception)
            {}
            sqlException.printStackTrace();
            throw new DAOException(sqlException.getMessage());
        }finally
        {
            try
            { 
              if(connection!=null) connection.setAutoCommit(true);
              DAOConnection.closeConnection(resultSet,preparedStatement,connection);
            }catch(Exception e)
            {}
        }
    }

    public void update(LabProfileDTO dto) throws DAOException 
    {
        if(dto == null) throw new DAOException("Lab Profile DTO is null");
        if(dto.getId() <= 0) throw new DAOException("Invalid Profile ID");
        
        // 100% Strict Validation here too
        if(dto.getLabName() == null || dto.getLabName().trim().length() == 0) throw new DAOException("Lab Name is required");
        if(dto.getAddress() == null || dto.getAddress().trim().length() == 0) throw new DAOException("Address is required");
        if(dto.getCity() == null || dto.getCity().trim().length() == 0) throw new DAOException("City is required");
        if(dto.getState() == null || dto.getState().trim().length() == 0) throw new DAOException("State is required");
        if(dto.getMobile1() == null ||  dto.getMobile1().trim().length() == 0 ) throw new DAOException("Mobile 1 is required");
        if(dto.getMobile1().length()!=10) throw new DAOException("Mobile 1 should be of 10 digit");
        if(dto.getMobile2()==null) dto.setMobile2("");
        if(dto.getMobile2().trim().length()!=0 && dto.getMobile2().trim().length()!=10) throw new DAOException("Mobile 2 should be of 10 digit");
        if(dto.getOwnerName() == null || dto.getOwnerName().trim().length() == 0) throw new DAOException("Owner Name is required");
        if(dto.getUserName() == null || dto.getUserName().trim().length() == 0) throw new DAOException("Username is required");
        if(dto.getPassword() == null || dto.getPassword().trim().length() == 0) throw new DAOException("Password is required");

     PreparedStatement preparedStatement=null;
     ResultSet resultSet=null;
     Connection connection=null;
        
        try 
        {
            connection = DAOConnection.getConnection();
            connection.setAutoCommit(false);
            // --- AAPKA LOGIC: Pehle check karo data exists karta hai ya nahi ---
             preparedStatement= connection.prepareStatement("select * from lab_profile where id=?");
            preparedStatement.setInt(1, dto.getId());
            resultSet = preparedStatement.executeQuery();
            
            if(resultSet.next() == false) {
                // Agar data nahi mila, toh connection close karo aur error phek d

                throw new DAOException("Profile not found! Please register first.");
            }
            resultSet.close();
            preparedStatement.close();
            // ------------------------------------------------------------------

            // Agar upar wala check pass ho gaya (matlab true aaya), toh hi UPDATE chalega
             preparedStatement = connection.prepareStatement(
                "update lab_profile set lab_name=?,  address=?, city=?,state=?, mobile1=?,mobile2=?,email=?,owner_name=?, user_name=?, password=? where id=?"
            );

            preparedStatement.setString(1, dto.getLabName().trim());
            preparedStatement.setString(2, dto.getAddress().trim());
            preparedStatement.setString(3, dto.getCity().trim());
            preparedStatement.setString(4, dto.getState().trim());
            preparedStatement.setString(5, dto.getMobile1().trim());
            preparedStatement.setString(6, dto.getMobile2().trim());
            preparedStatement.setString(7, dto.getEmail().trim());
            preparedStatement.setString(8, dto.getOwnerName().trim());
            preparedStatement.setString(9, dto.getUserName().trim());
            preparedStatement.setString(10, dto.getPassword().trim());

            preparedStatement.setInt(11, dto.getId());
            preparedStatement.executeUpdate();
            
        } catch(SQLException sqlException) {
            try
            {
            if(connection!=null) connection.rollback();
            }catch(Exception exception)
            {}
            sqlException.printStackTrace();
            throw new DAOException(sqlException.getMessage());
        }finally
        {
            try
            { 
              if(connection!=null) connection.setAutoCommit(true);
              DAOConnection.closeConnection(resultSet,preparedStatement,connection);
            }catch(Exception e)
            {}
        }
    }

        public void changePassword(String currentPassword,String newPassword) throws DAOException
        {
            if(currentPassword==null) throw new DAOException("Current password is null");
            currentPassword = currentPassword.trim();
            if(currentPassword.length()==0) throw new DAOException("Length of current password is zero");
            
            if(newPassword==null)   throw new DAOException("new Password is null");
            newPassword=newPassword.trim();
            if(newPassword.length()==0) throw new DAOException("Length of new password is zero");

            Connection connection=null;
            PreparedStatement preparedStatement=null;
            ResultSet resultSet=null;
            try
            {
                connection=DAOConnection.getConnection();
                connection.setAutoCommit(false);
                preparedStatement=connection.prepareStatement("Select id from lab_profile where Password=? and id=?");
                preparedStatement.setString(1,currentPassword);
                preparedStatement.setInt(2,1);
                resultSet=preparedStatement.executeQuery();
                if(resultSet.next()==false)
                {
                    throw new DAOException("Current password is Invalid, Please write correct password");
                }
                resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("Update lab_profile set password=?");
preparedStatement.setString(1,newPassword);
preparedStatement.executeUpdate();
connection.commit();
            }catch(Exception exception)
        {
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
                connection.setAutoCommit(true);
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
            }catch(SQLException sqlException)
            {

            }
        }
        }    
    public LabProfileDTO getProfile() throws DAOException 
    {
        ResultSet resultSet=null;
        Connection connection=null;
        LabProfileDTO dto=null;
        try {
             connection = DAOConnection.getConnection();
            // Sirf ek hi record hoga, toh limit 1 laga kar nikal lenge
            Statement statement = connection.createStatement();
            resultSet = statement.executeQuery("select * from lab_profile limit 1");
        
           dto = new LabProfileDTOImpl();
            dto.setId(resultSet.getInt("id"));
            dto.setLabName(resultSet.getString("lab_name"));
            dto.setAddress(resultSet.getString("address"));
            dto.setCity(resultSet.getString("city"));
            dto.setState(resultSet.getString("state"));
            dto.setMobile1(resultSet.getString("mobile1"));
            dto.setMobile2(resultSet.getString("mobile2"));
            dto.setEmail(resultSet.getString("email"));           
            dto.setOwnerName(resultSet.getString("owner_name"));
            dto.setUserName(resultSet.getString("user_name"));
            dto.setPassword(resultSet.getString("password"));

            statement.close();
        
        } catch(SQLException sqlException) {
            try
            {
            if(connection!=null) connection.rollback();
            }catch(SQLException sqe)
            {}
                        throw new DAOException(sqlException.getMessage());
        }finally
        {
            try
            { 
              DAOConnection.closeConnection(resultSet,null,connection);
            }catch(Exception e)
            {}
        }
        return dto;    
    }

public boolean isUserNameExists(String userName) throws DAOException
{
if(userName==null) return false;
userName=userName.trim();
if(userName.length()==0) return false;
      Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        boolean userNameExists=false;
        try
        {
            connection=DAOConnection.getConnection();
            preparedStatement=connection.prepareStatement("select id from lab_profile where user_name=?");
            preparedStatement.setString(1,userName);
            resultSet=preparedStatement.executeQuery();
             userNameExists=resultSet.next();

        }catch(SQLException sqlException)
        {
            throw new DAOException(sqlException.getMessage());
        }finally{
            DAOConnection.closeConnection(resultSet,preparedStatement,connection);
        }
        return userNameExists;
    
}
public void updateTrialUsed(boolean trialUsed) throws DAOException
{
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    try
    {
        connection=DAOConnection.getConnection();
        connection.setAutoCommit(false);
        preparedStatement=connection.prepareStatement("Update lab_profile set is_trial_used=?");

        preparedStatement.setInt(1,1);
        preparedStatement.executeUpdate();
        connection.commit();
    }catch(Exception exception)
{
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
    connection.setAutoCommit(true);
    DAOConnection.closeConnection(null,preparedStatement,connection);
    }catch(SQLException sqlException)
    {
    }
}
}
public boolean isTrialUsed() throws DAOException
{
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    boolean isTrialUsed=false;
    try
    {
        connection=DAOConnection.getConnection();
        preparedStatement=connection.prepareStatement("select is_trial_used from lab_profile");
        resultSet=preparedStatement.executeQuery();
        if(resultSet.next()==false)
        {
            resultSet.close();
            preparedStatement.close();
            connection.close();
            throw new DAOException("Profile May not exists please create profile first");
        }
        isTrialUsed=resultSet.getBoolean("is_trial_used");
        resultSet.close();
        preparedStatement.close();
        connection.close();
        return isTrialUsed;
    }catch(SQLException sqlException)
    {
        throw new DAOException(sqlException.getMessage());
    }

}
    public boolean isProfileExists() throws DAOException 
    {
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        boolean profileExists=false;
        try
        {
            connection=DAOConnection.getConnection();
            preparedStatement=connection.prepareStatement("select id from lab_profile");
            resultSet=preparedStatement.executeQuery();
            profileExists=resultSet.next();

        }catch(SQLException sqlException)
        {
            throw new DAOException(sqlException.getMessage());
        }finally{
            DAOConnection.closeConnection(resultSet,preparedStatement,connection);
        }
        return profileExists;
    }

    public boolean authenticate(String userName, String password) throws DAOException 
    {
        if(userName == null || password == null) return false;
        userName=userName.trim();
        if(userName.length()==0) return false;
        password=password.trim();
        if(password.length()==0) return false;
        Connection connection=null;
        ResultSet resultSet=null;
        PreparedStatement preparedStatement =null;
        boolean isValid=false;
         try {
              connection = DAOConnection.getConnection();
              preparedStatement = connection.prepareStatement(
                 "select id from lab_profile where user_name=? and password=?"
             );
             preparedStatement.setString(1, userName.trim());
             preparedStatement.setString(2, password.trim());
            
        
              resultSet = preparedStatement.executeQuery();
              isValid = resultSet.next();
             System.out.println(isValid);
            
            
     } catch(SQLException sqlException) {
             throw new DAOException(sqlException.getMessage());
         }finally
                    {DAOConnection.closeConnection(resultSet,preparedStatement,connection);}
    return isValid;
    }
     
}