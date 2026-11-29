package com.thinking.machines.hr.dl.dao;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;
import java.text.*;
public class SoftwareLicenseDAOImpl implements SoftwareLicenseDAO
{
public void add(SoftwareLicenseDTO softwareLicenseDTO) throws DAOException
{
    if(softwareLicenseDTO==null) throw new DAOException("softwareLicenseDTO is null");
    String licenseKey=softwareLicenseDTO.getLicenseKey();
    String planType=softwareLicenseDTO.getPlanType();
    java.util.Date expiryDate=softwareLicenseDTO.getExpiryDate();
    java.util.Date activationDate=softwareLicenseDTO.getActivationDate();
    java.util.Date lastRecordedDate=softwareLicenseDTO.getLastRecordedDate();
if(licenseKey==null) throw new DAOException("license Key is null");
    licenseKey=licenseKey.trim();
    if(licenseKey.length()==0) throw new DAOException("license key required");

    if(planType==null) throw new DAOException("plan Type is null");
    planType=planType.trim();
    if(planType.length()==0) throw new DAOException("Plan Type required");
    
    if(activationDate==null) throw new DAOException("Activation Date required");
    if(expiryDate==null) throw new DAOException("Expiry Date required");
    if(lastRecordedDate==null) throw new DAOException("Last recorded Date required");
 Connection connection=null;
 ResultSet resultSet=null;
 SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
 PreparedStatement preparedStatement=null;
 try
 {
connection=DAOConnection.getConnection();
connection.setAutoCommit(false);
preparedStatement=connection.prepareStatement("Insert into software_license (license_key,plan_type,activation_date,expiry_date,last_recorded_date) values(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS);
preparedStatement.setString(1,licenseKey);
preparedStatement.setString(2,planType);
String stringDate=simpleDateFormat.format(activationDate);
preparedStatement.setString(3,stringDate);
stringDate=simpleDateFormat.format(expiryDate);
preparedStatement.setString(4,stringDate);
stringDate=simpleDateFormat.format(lastRecordedDate);
preparedStatement.setString(5,stringDate);
preparedStatement.executeUpdate();
resultSet=preparedStatement.getGeneratedKeys();
int id=resultSet.getInt(1);
softwareLicenseDTO.setId(id);
connection.commit();
}catch(Exception exception)
 {
try
{
       if(connection!=null) connection.rollback();
throw new DAOException(exception.getMessage());   
}catch(SQLException sqlException)
{

}
 }finally
 {
        try
        {
              
if(connection!=null)
{
        connection.setAutoCommit(true);
} 
        DAOConnection.closeConnection(resultSet,preparedStatement,connection);
        }catch(SQLException sqlException)
        {
              
                throw new DAOException(sqlException.getMessage());
        }
 }
}
public void update(SoftwareLicenseDTO softwareLicenseDTO) throws DAOException
{

    if(softwareLicenseDTO==null) throw new DAOException("softwareLicenseDTO is null");
int id=softwareLicenseDTO.getId();
    String licenseKey=softwareLicenseDTO.getLicenseKey();
    String planType=softwareLicenseDTO.getPlanType();
    java.util.Date expiryDate=softwareLicenseDTO.getExpiryDate();
    java.util.Date activationDate=softwareLicenseDTO.getActivationDate();
    java.util.Date lastRecordedDate=softwareLicenseDTO.getLastRecordedDate();

if(licenseKey==null) throw new DAOException("license Key is null");
    licenseKey=licenseKey.trim();
    if(licenseKey.length()==0) throw new DAOException("license key required");

    if(planType==null) throw new DAOException("plan Type is null");
    planType=planType.trim();
    if(planType.length()==0) throw new DAOException("Plan Type required");
    
    if(activationDate==null) throw new DAOException("Activation Date required");
    if(expiryDate==null) throw new DAOException("Expiry Date required");
    if(lastRecordedDate==null) throw new DAOException("Last recorded Date required");
 Connection connection=null;
 ResultSet resultSet=null;
 SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
 PreparedStatement preparedStatement=null;
 try
 {
connection=DAOConnection.getConnection();
connection.setAutoCommit(false);
preparedStatement=connection.prepareStatement("update  software_license set license_key=?,plan_type=?,activation_date=?,expiry_date=?,last_recorded_date=? where id=?");

preparedStatement.setString(1,licenseKey);
preparedStatement.setString(2,planType);
String stringDate=simpleDateFormat.format(activationDate);
preparedStatement.setString(3,stringDate);
stringDate=simpleDateFormat.format(expiryDate);
preparedStatement.setString(4,stringDate);
stringDate=simpleDateFormat.format(lastRecordedDate);
preparedStatement.setString(5,stringDate);
preparedStatement.setInt(6,1);
preparedStatement.executeUpdate();
connection.commit();
}catch(Exception exception)
 {
try
{
if(connection!=null)
{
        connection.rollback();
} 
throw new DAOException(exception.getMessage());   
}catch(SQLException sqlException)
{

}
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
public boolean licenseExists() throws DAOException
{
       boolean licenceExists=false;
        Connection connection=null;
 PreparedStatement preparedStatement=null;
 ResultSet resultSet=null;
 try
 {
        connection=DAOConnection.getConnection();
        preparedStatement= connection.prepareStatement("Select * from software_license");
        resultSet=preparedStatement.executeQuery();      
        return resultSet.next();
        
 }catch(SQLException sqlException)
 {
        throw new DAOException(sqlException.getMessage());
 }finally
 {
        DAOConnection.closeConnection(resultSet,preparedStatement,connection);
 }
}
public void updateLRDate(java.util.Date date) throws DAOException
{
       Connection connection=null;
       PreparedStatement preparedStatement=null;
       ResultSet resultSet=null;
       SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
       try
       {
              connection=DAOConnection.getConnection();
              connection.setAutoCommit(false);
              preparedStatement=connection.prepareStatement("Update software_license set last_recorded_date=? where id=?");
              preparedStatement.setString(1,simpleDateFormat.format(date));
              preparedStatement.setInt(2,1);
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
public SoftwareLicenseDTO getLicense() throws DAOException
{
  SoftwareLicenseDTO softwareLicenseDTO=new SoftwareLicenseDTOImpl();
 Connection connection=null;
 PreparedStatement preparedStatement=null;
 ResultSet resultSet=null;
 try
 {
        connection=DAOConnection.getConnection();
        preparedStatement= connection.prepareStatement("Select * from software_license");
        
        resultSet=preparedStatement.executeQuery();
        int id=0;
        String licenseKey="";
        String planType="";
        String aDate="";
        String eDate="";
        String lrDate="";
        if(resultSet.next()==false)
        {
            return softwareLicenseDTO;
        }
        id=resultSet.getInt("id");
        licenseKey=resultSet.getString("license_key");
             planType=resultSet.getString("plan_type");
             aDate=resultSet.getString("activation_date");
             eDate=resultSet.getString("expiry_date");
             lrDate=resultSet.getString("last_recorded_date");

        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
        resultSet.close();
        preparedStatement.close();  
        connection.close();
        
        softwareLicenseDTO.setId(id);
        softwareLicenseDTO.setPlanType(planType);
        
        java.util.Date activationDate=null;
        java.util.Date expiryDate=null;
        java.util.Date lastRecordedDate=null;

try
{
        activationDate=simpleDateFormat.parse(aDate);
         expiryDate=simpleDateFormat.parse(eDate);
         lastRecordedDate=simpleDateFormat.parse(lrDate);
       }catch(ParseException parseException)
       {
        throw new DAOException(parseException.getMessage());
       }
 softwareLicenseDTO.setLicenseKey(licenseKey);
              softwareLicenseDTO.setActivationDate(activationDate);
        softwareLicenseDTO.setExpiryDate(expiryDate);
        softwareLicenseDTO.setLastRecordedDate(lastRecordedDate);
        
 }catch(SQLException sqlException)
 {
        throw new DAOException(sqlException.getMessage());
 }finally
 {
        DAOConnection.closeConnection(resultSet,preparedStatement,connection);
 }
 return softwareLicenseDTO;
}
public boolean isPlanActive() throws DAOException
{
       Connection connection=null;
       PreparedStatement preparedStatement=null;
       ResultSet resultSet=null;
       boolean isPlanActive=false;
       try
       {
              connection=DAOConnection.getConnection();
              preparedStatement =connection.prepareStatement("Select expiry_date from software_license where id=?");
              preparedStatement.setInt(1,1);
              resultSet=preparedStatement.executeQuery();
              if(resultSet.next()==false)
              {
              resultSet.close();
              preparedStatement.close();
              connection.close();
              return false;       
              }
              SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy/MM/dd");
                          
                          String expiryDateString=resultSet.getString("expiry_date");
                          
                          String todayDateString=simpleDateFormat.format(new java.util.Date());
                          
                          java.util.Date expiryDate=null;   
                          java.util.Date todayDate=null;
                          
                          try
                          {
                           expiryDate=simpleDateFormat.parse(expiryDateString);
                          todayDate=simpleDateFormat.parse(todayDateString);
                          }catch(ParseException parseException)
                          {
                            System.out.println(parseException.getMessage());
                            throw new DAOException(parseException.getMessage());
                          }
                          if(todayDate.before(expiryDate)) isPlanActive =  true;
                               else isPlanActive=false;

       }catch(SQLException sqlException)
       {
       System.out.println(sqlException.getMessage()+" sql exception aya he ");
          throw new DAOException(sqlException.getMessage());
       }finally
{
       DAOConnection.closeConnection(resultSet,preparedStatement,connection);
}
return isPlanActive;
}
}