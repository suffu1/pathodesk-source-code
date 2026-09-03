package com.thinking.machines.hr.dl.dao;

import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;
import java.text.*;
import java.sql.*;
import java.math.*;
import java.util.*;

public class TransactionsDAOImpl implements TransactionsDAO
{
    public void add(TransactionsDTO transactionsDTO) throws DAOException
    {
        if(transactionsDTO == null) throw new DAOException("Transactions DTO is null");

        java.util.Date transDate = transactionsDTO.getTransDate();
        int labNo = transactionsDTO.getLabNo();
        int doctorId = transactionsDTO.getDoctorId();
        TRANS_TYPE transType = transactionsDTO.getTransType();
        BigDecimal amount = transactionsDTO.getAmount();
        PAY_MODE payMode = transactionsDTO.getPayMode();
        String remarks = transactionsDTO.getRemarks();

        // Validations
        if(transDate == null) throw new DAOException("Transaction Date is required");
        if(transType == null) throw new DAOException("Transaction Type is required");
        if(amount == null) throw new DAOException("Amount is required");
        if(amount.signum() == -1) throw new DAOException("Amount cannot be negative");

        // String conversion for DB Enums
        String dbTransType = transType.name().equalsIgnoreCase("RECEIPT") ? "Receipt" : "Payment";
        String dbPayMode = (payMode == null) ? "Cash" : payMode.name();
        
        // Capitalize first letter of payMode for exact DB match (e.g. "Bank", "Card")
        if(payMode != null) {
            dbPayMode = dbPayMode.substring(0, 1).toUpperCase() + dbPayMode.substring(1).toLowerCase();
            if(dbPayMode.equalsIgnoreCase("Upi")) dbPayMode = "UPI"; // Exception for UPI
        }
        Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
            connection.setAutoCommit(false);
             preparedStatement = connection.prepareStatement(
                "insert into transactions(trans_date, lab_no, doctor_id, trans_type, amount, pay_mode, remarks) values(?,?,?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );
SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
            preparedStatement.setString(1, simpleDateFormat.format(transDate.getTime()));            
            // Handle NULLs for lab_no and doctor_id
            if(labNo <= 0) preparedStatement.setNull(2, java.sql.Types.INTEGER);
            else preparedStatement.setInt(2, labNo);

            if(doctorId <= 0) preparedStatement.setNull(3, java.sql.Types.INTEGER);
            else preparedStatement.setInt(3, doctorId);

            preparedStatement.setString(4, dbTransType);
            preparedStatement.setBigDecimal(5, amount);
            preparedStatement.setString(6, dbPayMode);
            
            if(remarks == null || remarks.trim().length() == 0) preparedStatement.setNull(7, java.sql.Types.VARCHAR);
            else preparedStatement.setString(7, remarks.trim());

            preparedStatement.executeUpdate();
            
             resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int transId = resultSet.getInt(1);
            transactionsDTO.setTransId(transId);
            connection.commit();
            
        }catch(Exception exception) {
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

    public void update(TransactionsDTO transactionsDTO) throws DAOException
    {
        if(transactionsDTO == null) throw new DAOException("Transactions DTO is null");

        int transId = transactionsDTO.getTransId();
        java.util.Date transDate = transactionsDTO.getTransDate();
        int labNo = transactionsDTO.getLabNo();
        int doctorId = transactionsDTO.getDoctorId();
        TRANS_TYPE transType = transactionsDTO.getTransType();
        BigDecimal amount = transactionsDTO.getAmount();
        PAY_MODE payMode = transactionsDTO.getPayMode();
        String remarks = transactionsDTO.getRemarks();

        if(transId <= 0) throw new DAOException("Invalid Transaction Id: " + transId);
        if(transDate == null) throw new DAOException("Transaction Date is required");
        if(transType == null) throw new DAOException("Transaction Type is required");
        if(amount == null) throw new DAOException("Amount is required");
        if(amount.signum() == -1) throw new DAOException("Amount cannot be negative");

        // String conversion for DB Enums (Same logic as add method)
        String dbTransType = transType.name().equalsIgnoreCase("RECEIPT") ? "Receipt" : "Payment";
        String dbPayMode = (payMode == null) ? "Cash" : payMode.name();
        if(payMode != null) {
            dbPayMode = dbPayMode.substring(0, 1).toUpperCase() + dbPayMode.substring(1).toLowerCase();
            if(dbPayMode.equalsIgnoreCase("Upi")) dbPayMode = "UPI";
        }
Connection connection=null;
ResultSet resultSet=null;
PreparedStatement preparedStatement=null;
        try {
            connection = DAOConnection.getConnection();
            
            // Check if transaction exists
             preparedStatement = connection.prepareStatement("select trans_id from transactions where trans_id=?");
            preparedStatement.setInt(1, transId);
             resultSet = preparedStatement.executeQuery();
            if(!resultSet.next()) {
                resultSet.close(); preparedStatement.close(); connection.close();
                throw new DAOException("Transaction ID " + transId + " not found");
            }
            resultSet.close(); preparedStatement.close();

            // Update Query
            preparedStatement = connection.prepareStatement(
                "update transactions set trans_date=?, lab_no=?, doctor_id=?, trans_type=?, amount=?, pay_mode=?, remarks=? where trans_id=?"
            );
            SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
            preparedStatement.setString(1, simpleDateFormat.format(transDate.getTime()));
            
            if(labNo <= 0) preparedStatement.setNull(2, java.sql.Types.INTEGER);
            else preparedStatement.setInt(2, labNo);
            
            if(doctorId <= 0) preparedStatement.setNull(3, java.sql.Types.INTEGER);
            else preparedStatement.setInt(3, doctorId);
            
            preparedStatement.setString(4, dbTransType);
            preparedStatement.setBigDecimal(5, amount);
            preparedStatement.setString(6, dbPayMode);
            
            if(remarks == null || remarks.trim().length() == 0) preparedStatement.setNull(7, java.sql.Types.VARCHAR);
            else preparedStatement.setString(7, remarks.trim());
            
            preparedStatement.setInt(8, transId); // WHERE Clause

            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
            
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

    public void delete(int transId) throws DAOException
    {
        if(transId <= 0) throw new DAOException("Invalid transaction Id");
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        try {
             connection = DAOConnection.getConnection();
             connection.setAutoCommit(false);
             preparedStatement = connection.prepareStatement("delete from transactions where trans_id=?");
            preparedStatement.setInt(1, transId);
            int rows = preparedStatement.executeUpdate();
            connection.commit();
            if(rows == 0) {
                preparedStatement.close(); connection.close();
                throw new DAOException("Transaction Id " + transId + " doesn't exist");
            }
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
                DAOConnection.closeConnection(null,preparedStatement,connection);                              
            }catch(SQLException sqlExcption)
            {
                
            }
        }
    }

    public List<TransactionsDTO> getAll() throws DAOException
    {
        List<TransactionsDTO> list = new ArrayList<>();
        Connection connection=null;
        ResultSet resultSet=null;
        Statement statement=null;
        try {
             connection = DAOConnection.getConnection();
             statement = connection.createStatement();
                 resultSet = statement.executeQuery("select * from transactions order by trans_date desc, trans_id desc");
            
            while(resultSet.next()) {
                list.add(extractDTO(resultSet));
            }
            resultSet.close();
            statement.close();
            connection.close();
            return list;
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
    }

    public TransactionsDTO getByTransId(int transId) throws DAOException
    {
        if(transId <= 0) throw new DAOException("Invalid Transaction Id: " + transId);
        Connection connection=null;
        ResultSet resultSet=null;
        PreparedStatement preparedStatement=null;
        TransactionsDTO dto;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from transactions where trans_id=?");
            preparedStatement.setInt(1, transId);
             resultSet = preparedStatement.executeQuery();
            
            if(!resultSet.next()) {
                resultSet.close(); preparedStatement.close(); connection.close();
                throw new DAOException("Transaction ID " + transId + " not found");
            }
            
            dto = extractDTO(resultSet);
            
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
                    return dto;
    }

    public List<TransactionsDTO> getByLabNo(int labNo) throws DAOException
    {
        if(labNo <= 0) throw new DAOException("Invalid Lab No");
        List<TransactionsDTO> list = new ArrayList<>();
        Connection connection=null;
        ResultSet resultSet=null;
        PreparedStatement preparedStatement=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from transactions where lab_no=? order by trans_date desc, trans_id desc");
            preparedStatement.setInt(1, labNo);
             resultSet = preparedStatement.executeQuery();
            while(resultSet.next()) {
                list.add(extractDTO(resultSet));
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
return list;
    }
    public List<TransactionsDTO> getByDoctorId(int doctorId) throws DAOException
    {
        if(doctorId <= 0) throw new DAOException("Invalid Doctor Id");
        List<TransactionsDTO> list = new ArrayList<>();
       Connection connection=null;
       ResultSet resultSet=null;
       PreparedStatement preparedStatement=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from transactions where doctor_id=? order by trans_date desc, trans_id desc");
            preparedStatement.setInt(1, doctorId);
             resultSet = preparedStatement.executeQuery();
            while(resultSet.next()) {
                list.add(extractDTO(resultSet));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            
    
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
                    return list;
    }

    public List<TransactionsDTO> getByDateRange(java.util.Date fromDate, java.util.Date toDate) throws DAOException
    {
        if(fromDate == null || toDate == null) throw new DAOException("Dates cannot be null");
        if(fromDate.after(toDate)) throw new DAOException("From Date cannot be after To Date");
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
        List<TransactionsDTO> list = new ArrayList<>();
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from transactions where trans_date between ? and ? order by trans_date desc, trans_id desc");
            preparedStatement.setString(1, simpleDateFormat.format(fromDate.getTime()));
            preparedStatement.setString(2, simpleDateFormat.format(toDate.getTime()));
             resultSet = preparedStatement.executeQuery();
            while(resultSet.next()) {
                list.add(extractDTO(resultSet));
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

    // Helper Method to extract DTO
    private TransactionsDTO extractDTO(ResultSet resultSet) throws SQLException
    {
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
        TransactionsDTO dto = new TransactionsDTOImpl();
        dto.setTransId(resultSet.getInt("trans_id"));
        try
        {
        dto.setTransDate(simpleDateFormat.parse(resultSet.getString("trans_date")));
        }catch(ParseException parseException)
        {
            throw new SQLException(parseException.getMessage());
        }
        int labNo = resultSet.getInt("lab_no");
        if(!resultSet.wasNull()) dto.setLabNo(labNo);
        
        int doctorId = resultSet.getInt("doctor_id");
        if(!resultSet.wasNull()) dto.setDoctorId(doctorId);

        String tType = resultSet.getString("trans_type");
        dto.setTransType(tType.equalsIgnoreCase("Receipt") ? TRANS_TYPE.RECEIPT : TRANS_TYPE.PAYMENT);

        dto.setAmount(resultSet.getBigDecimal("amount"));

        String pMode = resultSet.getString("pay_mode");
        if(pMode != null) dto.setPayMode(PAY_MODE.valueOf(pMode.toUpperCase()));

        dto.setRemarks(resultSet.getString("remarks"));
        
        return dto;
    }
}