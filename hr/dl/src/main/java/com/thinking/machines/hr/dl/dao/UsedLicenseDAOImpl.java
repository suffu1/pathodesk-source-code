package com.thinking.machines.hr.dl.dao;
import  com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.dto.*;
import java.util.*;
import java.sql.*;
public class UsedLicenseDAOImpl implements UsedLicenseDAO
{
    public void add(UsedLicenseDTO usedLicenseDTO) throws DAOException
    {
        if(usedLicenseDTO==null) throw new DAOException("Used licenseDTO is null");
        String usedLicense=usedLicenseDTO.getLicenseKey();
        if(usedLicense==null) throw new DAOException("used License is null");
        usedLicense=usedLicense.trim();
        if(usedLicense.length()==0) throw new DAOException("length of used license is zero");
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
connection=DAOConnection.getConnection();
connection.setAutoCommit(false);
preparedStatement=connection.prepareStatement("Select id from used_license where license_key=?");
preparedStatement.setString(1,usedLicense);
resultSet=preparedStatement.executeQuery();
if(resultSet.next())
{
    throw new DAOException("This license is already used, please use another");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("Insert into used_license (license_key) values(?)",Statement.RETURN_GENERATED_KEYS);
preparedStatement.setString(1,usedLicense);
preparedStatement.executeUpdate();
resultSet=preparedStatement.getGeneratedKeys();
resultSet.next();
int id=resultSet.getInt(1);
usedLicenseDTO.setId(id);
connection.commit();
    }catch(Exception exception)
    {
try
{
    if(connection!=null) connection.rollback();
}catch(SQLException sqlException)
{
    throw new DAOException(sqlException.getMessage());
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
            throw new DAOException(sqlException.getMessage());
        }
    }
    }
    public void update(UsedLicenseDTO usedLicenseDTO) throws DAOException
    {
        throw new DAOException("not yet Implemented");
    }
    public Set<UsedLicenseDTO> getUsedLicense() throws DAOException
    {
       Connection connection=null;
       PreparedStatement preparedStatement=null;
       ResultSet resultSet=null;
       try
       {
        connection=DAOConnection.getConnection();
        preparedStatement=connection.prepareStatement("Select * from used_license");
        resultSet=preparedStatement.executeQuery();
        UsedLicenseDTO usedLicenseDTO=null;
        Set<UsedLicenseDTO> usedLicenseDTOSet=new TreeSet<>();
        while(resultSet.next())
        {
            usedLicenseDTO=new UsedLicenseDTOImpl();
            int id=resultSet.getInt("id");
            String usedLicense=resultSet.getString("license_key");
            usedLicenseDTO.setId(id);
            usedLicenseDTO.setLicenseKey(usedLicense);
            usedLicenseDTOSet.add(usedLicenseDTO);
        }

resultSet.close();
preparedStatement.close();
connection.close();
       return usedLicenseDTOSet;
       }catch(Exception exception)
       {
       throw new DAOException(exception.getMessage());
       }finally
       {
        DAOConnection.closeConnection(resultSet,preparedStatement,connection);
       }


    }
}