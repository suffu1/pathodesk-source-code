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

public class PatientEntryDAOImpl implements PatientEntryDAO
{
    public void add(PatientEntryDTO patientEntryDTO,java.util.List<PatientTestDetailsDTO> patientTestDetailsDTOList,java.util.List<PatientTestResultsDTO> patientTestResultsDTOList) throws DAOException
    {
        if(patientEntryDTO == null) throw new DAOException("PatientEntry DTO is null");
if(patientTestDetailsDTOList==null || patientTestDetailsDTOList.size()==0) throw new DAOException("Test to perform data is required");
        TITLE title = patientEntryDTO.getTitle();
        String patientName = patientEntryDTO.getPatientName();
        int age = patientEntryDTO.getAge();
        AGE_TYPE ageType = patientEntryDTO.getAgeType();
        GENDER gender = patientEntryDTO.getGender();
        String mobile = patientEntryDTO.getMobile();
        int doctorId = patientEntryDTO.getDoctorId();
        
        java.util.Date collectionDate = patientEntryDTO.getCollectionDate();
        java.util.Date receivedDate = patientEntryDTO.getReceivedDate();
        java.util.Date reportingDate = patientEntryDTO.getReportingDate();
        
        String sampleType = patientEntryDTO.getSampleType();

        BigDecimal totalCost=patientEntryDTO.getTotalCost();
        BigDecimal extraCharges=patientEntryDTO.getExtraCharges();
        int discountPercentage=patientEntryDTO.getDiscountPercentage();
        BigDecimal  discountAmount=patientEntryDTO.getDiscountAmount();
        BigDecimal netPayable=patientEntryDTO.getNetPayable();
        BigDecimal advance=patientEntryDTO.getAdvance();
        BigDecimal netBalance=patientEntryDTO.getNetBalance();
        
        // Validations
        if(title == null) throw new DAOException("Title is required");
        if(patientName == null) throw new DAOException("Patient Name is required");
        patientName = patientName.trim();
        if(patientName.length() == 0) throw new DAOException("Patient Name cannot be empty");
        
        if(age <= 0) throw new DAOException("Invalid Age: " + age);
        if(ageType == null) throw new DAOException("Age Type is required");
        if(gender == null) throw new DAOException("Gender is required");
        // --- BULLETPROOF MOBILE VALIDATION ---
        if(mobile != null) {
            mobile = mobile.trim();
            if(mobile.length() == 0) {
                mobile = null;
            } else if(mobile.length() != 10) {
                throw new DAOException("Mobile number must be exactly 10 digits");
            } else {
                // Check if it contains only numbers
                for(int i = 0; i < mobile.length(); i++) {
                    char c = mobile.charAt(i);
                    if(c < '0' || c > '9') {
                        throw new DAOException("Mobile number must contain only digits (0-9)");
                    }
                }
            }
        }
        if(doctorId <= 0) throw new DAOException("Invalid Doctor ID: " + doctorId);
 
       if(collectionDate == null) throw new DAOException("Collection Date is required");
        if(sampleType == null) throw new DAOException("Sample Type is required");
        sampleType=sampleType.trim();
        if(sampleType.length()==0) throw new DAOException("sample type required");
if(totalCost!=null && totalCost.signum()==-1) throw new DAOException("total cost cannot be negative");
if(extraCharges!=null && extraCharges.signum()==-1) throw new DAOException("extra charges cannot be negative ");
if(discountPercentage<0) throw new DAOException("discount Percentage cannot be negative");
if(discountAmount!=null && discountAmount.signum()==-1) throw new DAOException("discount amount cannot be negative");
if(netPayable!=null && netPayable.signum()==-1) throw new DAOException("net payable cannot be negative");
if(advance!=null && advance.signum()==-1) throw new DAOException("advance cannot be null");
if(netBalance!=null && netBalance.signum()==-1) throw new DAOException("net Balance cannot be negatvie");
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
    try
        {
             connection = DAOConnection.getConnection();
             connection.setAutoCommit(false);
            
            preparedStatement=connection.prepareStatement("select * from doctor_master where doctor_id=?");
preparedStatement.setInt(1,doctorId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
throw new DAOException("doctor id :"+doctorId+" cannot exists");
}
resultSet.close();
preparedStatement.close();
            
            preparedStatement = connection.prepareStatement(
                "insert into patient_entry(title, patient_name, age, age_type, gender, mobile, doctor_id, collection_date, received_date, reporting_date, sample_type,total_cost,extra_charges,discount_percentage,discount_amount,net_payable,advance,net_balance ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            // Mapping Enums to String (using .name() or .toString() based on your DB)
            preparedStatement.setString(1, title.getDbValue());
            preparedStatement.setString(2, patientName);
            preparedStatement.setInt(3, age);
            preparedStatement.setString(4, ageType.getDbValue());
            preparedStatement.setString(5, gender.getDbValue());
            
            if(mobile == null) preparedStatement.setNull(6, java.sql.Types.VARCHAR);
            else preparedStatement.setString(6, mobile);
            
            preparedStatement.setInt(7, doctorId);
            SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
            String collectionDateString=simpleDateFormat.format(collectionDate);
            // Converting java.util.Date to java.sql.Date
            preparedStatement.setString(8,collectionDateString);
            String receivedDateString=simpleDateFormat.format(receivedDate);
             preparedStatement.setString(9, receivedDateString);
            
            if(reportingDate == null) preparedStatement.setNull(10, java.sql.Types.DATE);
            else preparedStatement.setDate(10, new java.sql.Date(reportingDate.getTime()));
            
            preparedStatement.setString(11, sampleType);
            
          if(totalCost==null) preparedStatement.setNull(12,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(12,totalCost);

          if(extraCharges==null) preparedStatement.setNull(13,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(13,extraCharges);

         preparedStatement.setInt(14,discountPercentage);
          
          if(discountAmount==null) preparedStatement.setNull(15,java.sql.Types.INTEGER);
          else preparedStatement.setBigDecimal(15,discountAmount);

          if(netPayable==null) preparedStatement.setNull(16,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(16,netPayable);

          if(advance==null) preparedStatement.setNull(17,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(17,advance);

          if(netBalance==null) preparedStatement.setNull(18,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(18,netBalance);
          
            preparedStatement.executeUpdate();
            
            resultSet = preparedStatement.getGeneratedKeys();
            resultSet.next();
            int labNo = resultSet.getInt(1);
            patientEntryDTO.setLabNo(labNo);
            PatientTestDetailsDAO patientTestDetailsDAO=new PatientTestDetailsDAOImpl();
for(PatientTestDetailsDTO patientTestDetailsDTO:patientTestDetailsDTOList)
{
  patientTestDetailsDTO.setLabNo(labNo);
    patientTestDetailsDAO.add(patientTestDetailsDTO,connection);
}
PatientTestResultsDAO patientTestResultsDAO=new PatientTestResultsDAOImpl();
for(PatientTestResultsDTO patientTestResultsDTO:patientTestResultsDTOList)
{
    patientTestResultsDTO.setLabNo(labNo);
    patientTestResultsDAO.add(patientTestResultsDTO,connection);
}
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
           exception.printStackTrace();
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

    public void update(PatientEntryDTO patientEntryDTO,Connection connection) throws DAOException
    {
        if(patientEntryDTO == null) throw new DAOException("PatientEntry DTO is null");

        int labNo = patientEntryDTO.getLabNo();
        if(labNo <= 0) throw new DAOException("Invalid Lab No: " + labNo);

        // Baaki validations add() jaise same rahenge
        TITLE title = patientEntryDTO.getTitle();
        String patientName = patientEntryDTO.getPatientName();
        int age = patientEntryDTO.getAge();
        AGE_TYPE ageType = patientEntryDTO.getAgeType();
        GENDER gender = patientEntryDTO.getGender();
        String mobile = patientEntryDTO.getMobile();
        int doctorId = patientEntryDTO.getDoctorId();
        
        java.util.Date collectionDate = patientEntryDTO.getCollectionDate();
        java.util.Date receivedDate = patientEntryDTO.getReceivedDate();
        java.util.Date reportingDate = new java.util.Date();
        String sampleType = patientEntryDTO.getSampleType();

        BigDecimal totalCost=patientEntryDTO.getTotalCost();
        BigDecimal extraCharges=patientEntryDTO.getExtraCharges();
        int discountPercentage=patientEntryDTO.getDiscountPercentage();
        BigDecimal  discountAmount=patientEntryDTO.getDiscountAmount();
        BigDecimal netPayable=patientEntryDTO.getNetPayable();
        BigDecimal advance=patientEntryDTO.getAdvance();
        BigDecimal netBalance=patientEntryDTO.getNetBalance();

        if(title == null) throw new DAOException("Title is required");
        if(patientName == null) throw new DAOException("Patient Name is required");
        patientName = patientName.trim();
        if(patientName.length() == 0) throw new DAOException("Patient Name cannot be empty");
        if(age <= 0) throw new DAOException("Invalid Age");
        if(ageType == null) throw new DAOException("Age Type is required");
        if(gender == null) throw new DAOException("Gender is required");
        if(doctorId <= 0) throw new DAOException("Invalid Doctor ID");
        if(collectionDate == null) throw new DAOException("Collection Date is required");
if(sampleType!=null)sampleType=sampleType.trim();
if(totalCost!=null && totalCost.signum()==-1) throw new DAOException("total cost cannot be negative");
if(extraCharges!=null && extraCharges.signum()==-1) throw new DAOException("extra charges cannot be negative ");
if(discountPercentage<0) throw new DAOException("discount Percentage cannot be negative");
if(discountAmount!=null && discountAmount.signum()==-1) throw new DAOException("discount amount cannot be null");
if(netPayable!=null && netPayable.signum()==-1) throw new DAOException("net payable cannot be negative");
if(advance!=null && advance.signum()==-1) throw new DAOException("advance cannot be null");
if(netBalance!=null && netBalance.signum()==-1) throw new DAOException("net Balance cannot be negatvie");
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
        try
        {
            
            preparedStatement = connection.prepareStatement("select lab_no from patient_entry where lab_no=?");
            preparedStatement.setInt(1, labNo);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next() == false) {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Lab No : " + labNo + " doesn't exist");
            }
            resultSet.close();
            preparedStatement.close();


            
            preparedStatement=connection.prepareStatement("select * from doctor_master where doctor_id=?");
preparedStatement.setInt(1,doctorId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("doctor id :"+doctorId+" cannot exists");
}
resultSet.close();
preparedStatement.close();

preparedStatement = connection.prepareStatement(
                "update patient_entry set title=?, patient_name=?, age=?, age_type=?, gender=?, mobile=?, doctor_id=?, collection_date=?, received_date=?, reporting_date=?, total_cost=?,extra_charges=?,discount_percentage=?,discount_amount=?,net_payable=?,advance=?,net_balance=?  where lab_no=?"
            );

            preparedStatement.setString(1, title.getDbValue());
            preparedStatement.setString(2, patientName);
            preparedStatement.setInt(3, age);
            preparedStatement.setString(4, ageType.getDbValue());
            preparedStatement.setString(5, gender.getDbValue());
            
            if(mobile == null) preparedStatement.setNull(6, java.sql.Types.VARCHAR);
            else preparedStatement.setString(6, mobile);
            
            preparedStatement.setInt(7, doctorId);
            SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
            String collectionDateString=simpleDateFormat.format(collectionDate);
            preparedStatement.setString(8, collectionDateString);
            if(receivedDate == null) preparedStatement.setNull(9, java.sql.Types.DATE);
              else
              {
                String receivedDateString=simpleDateFormat.format(receivedDate);
             preparedStatement.setString(9, receivedDateString);
              }
            reportingDate=new java.util.Date();
            String reportingDateString=simpleDateFormat.format(reportingDate);
             preparedStatement.setString(10, reportingDateString);
            
            

          if(totalCost==null) preparedStatement.setNull(11,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(11,totalCost);

          if(extraCharges==null) preparedStatement.setNull(12,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(12,extraCharges);
          

          if(discountPercentage==0) preparedStatement.setInt(13,0);
          else preparedStatement.setInt(13,discountPercentage);
          
          if(discountAmount==null) preparedStatement.setNull(14,java.sql.Types.INTEGER);
          else preparedStatement.setBigDecimal(14,discountAmount);

          if(netPayable==null) preparedStatement.setNull(15,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(15,netPayable);

          if(advance==null) preparedStatement.setNull(16,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(16,advance);

          if(netBalance==null) preparedStatement.setNull(17,java.sql.Types.DECIMAL);
          else preparedStatement.setBigDecimal(17,netBalance);
          

            preparedStatement.setInt(18, labNo);

            preparedStatement.executeUpdate();
            
;
        }catch(Exception exception) {
           
          exception.printStackTrace();
            throw new DAOException(exception.getMessage());
        }finally
        {


                DAOConnection.closeConnection(resultSet,preparedStatement,null);

            
        }
    }

    public List<PatientEntryDTO> getAll() 
    {
        List<PatientEntryDTO> list = new ArrayList<>();
     Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
            connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("select * from patient_entry order by lab_no desc");
             resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next())
            {
                list.add(extractDTOFromResultSet(resultSet));
            }
        }catch(Exception exception) {
            exception.printStackTrace();
              throw new DAOException(exception.getMessage());
        }finally
        {
            try
            {
                DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                              
            }catch(Exception exception)
            {
                exception.printStackTrace();
            throw new DAOException(exception.getMessage());    
            }
        }
        return list;
    }

    public PatientEntryDTO getByLabNo(int labNo) 
    {
        if(labNo <= 0) throw new DAOException("Invalid Lab No : " + labNo);
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try
        {
             connection = DAOConnection.getConnection();
            preparedStatement = connection.prepareStatement("select * from patient_entry where lab_no=?");
            preparedStatement.setInt(1, labNo);
             resultSet = preparedStatement.executeQuery();
            if(resultSet.next()==false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
                throw new DAOException("Invalid lab No :"+labNo);   
            }
            
            PatientEntryDTO dto = extractDTOFromResultSet(resultSet);
            
            resultSet.close();
            preparedStatement.close();
            connection.close();
            
            return dto;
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

    public boolean labNoExists(int labNo) 
    {
        if(labNo <= 0) return false;
        boolean exists = false;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select lab_no from patient_entry where lab_no=?");
            preparedStatement.setInt(1, labNo);
             resultSet = preparedStatement.executeQuery();
            exists = resultSet.next();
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
        return exists;
    }

    public List<PatientEntryDTO> getByName(String name) 
    {
        if(name == null || name.trim().length() == 0) throw new DAOException("Name cannot be empty");
        List<PatientEntryDTO> list = new ArrayList<>();
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
             connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_entry where patient_name like ?");
            preparedStatement.setString(1, "%" + name.trim() + "%");
            resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) {
                list.add(extractDTOFromResultSet(resultSet));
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

    public List<PatientEntryDTO> getByMobile(String mobile) 
    {
        if(mobile == null || mobile.trim().length() == 0) throw new DAOException("Mobile cannot be empty");
        List<PatientEntryDTO> list = new ArrayList<>();
        Connection connection =null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_entry where mobile=?");
            preparedStatement.setString(1, mobile.trim());
             resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) {
                list.add(extractDTOFromResultSet(resultSet));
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
public int getLastLabNo()
{
    int lastLabNo=0;
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
connection=DAOConnection.getConnection();
 preparedStatement=connection.prepareStatement("select max(lab_no) from patient_entry");
 resultSet=preparedStatement.executeQuery();
if(resultSet.next())
{
lastLabNo=resultSet.getInt(1);
}
resultSet.close();
connection.close();
preparedStatement.close();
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
    return lastLabNo+1;
}
    public boolean mobileExists(String mobile) 
    {
        if(mobile == null || mobile.trim().length() == 0) return false;
        boolean exists = false;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select lab_no from patient_entry where mobile=?");
            preparedStatement.setString(1, mobile.trim());
             resultSet = preparedStatement.executeQuery();
            exists = resultSet.next();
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
        return exists;
    }

    public List<PatientEntryDTO> getByDateRange(java.util.Date fromDate, java.util.Date toDate,String mode) 
    {

        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
        if(fromDate == null || toDate == null) throw new DAOException("Dates cannot be null");
        List<PatientEntryDTO> list = new ArrayList<>();
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
            if(mode.equalsIgnoreCase("both"))
            {
             preparedStatement = connection.prepareStatement("SELECT * FROM patient_entry WHERE date(collection_date) BETWEEN ? AND ?");
            }
            else
            if(mode.equalsIgnoreCase("pending"))
            {
             preparedStatement = connection.prepareStatement("SELECT * FROM patient_entry WHERE date(collection_date) BETWEEN ? AND ? And reporting_date IS NULL");
            }
            else
            if(mode.equalsIgnoreCase("complete"))
            {
             preparedStatement = connection.prepareStatement("SELECT * FROM patient_entry WHERE date(collection_date) BETWEEN ? AND ? And reporting_date IS NOT NULL");
            }
            // preparedStatement.setDate(1,new  java.sql.Date(fromDate.getTime()));
            // preparedStatement.setDate(2, new java.sql.Date(toDate.getTime()));


preparedStatement.setString(1, simpleDateFormat.format(fromDate));
            preparedStatement.setString(2, simpleDateFormat.format(toDate));

             resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) {
                list.add(extractDTOFromResultSet(resultSet));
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

    public List<PatientEntryDTO> getByDoctorId(int doctorId) 
    {
        if(doctorId <= 0) throw new DAOException("Invalid Doctor ID: " + doctorId);
        List<PatientEntryDTO> list = new ArrayList<>();
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
             connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select * from patient_entry where doctor_id=?");
            preparedStatement.setInt(1, doctorId);
             resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()) {
                list.add(extractDTOFromResultSet(resultSet));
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

    public boolean doctorIdExists(int doctorId) throws DAOException
    {
        if(doctorId <= 0) return false;
        boolean exists = false;
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        ResultSet resultSet=null;
        try {
            connection = DAOConnection.getConnection();
             preparedStatement = connection.prepareStatement("select lab_no from patient_entry where doctor_id=?");
            preparedStatement.setInt(1, doctorId);
           resultSet = preparedStatement.executeQuery();
            exists = resultSet.next();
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
        return exists;
    }

    // --- Helper Method to keep code clean and avoid repetition ---
    private PatientEntryDTO extractDTOFromResultSet(ResultSet resultSet) throws DAOException 
    {
        
        try
{
        PatientEntryDTO dto = new PatientEntryDTOImpl();
        dto.setLabNo(resultSet.getInt("lab_no"));
        
        // --- SAFE ENUM EXTRACTION ---
        String titleStr = resultSet.getString("title");
        if(titleStr != null) dto.setTitle(TITLE.valueOf(titleStr.toUpperCase()));

        dto.setPatientName(resultSet.getString("patient_name"));
        dto.setAge(resultSet.getInt("age"));

        String ageTypeStr = resultSet.getString("age_type");
        if(ageTypeStr != null) dto.setAgeType(AGE_TYPE.valueOf(ageTypeStr.toUpperCase()));

        String genderStr = resultSet.getString("gender");
        if(genderStr != null) dto.setGender(GENDER.valueOf(genderStr.toUpperCase()));

        dto.setMobile(resultSet.getString("mobile"));
        dto.setDoctorId(resultSet.getInt("doctor_id"));
        
        // Dates (SQL Date to Util Date)
         String cDate = resultSet.getString("collection_date");
         try
         {
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
        if(cDate != null) dto.setCollectionDate(simpleDateFormat.parse(cDate));
        
String recDate = resultSet.getString("received_date");
        if(recDate != null) dto.setReceivedDate(simpleDateFormat.parse(recDate));
        
        String repDate = resultSet.getString("reporting_date");
        if(repDate != null) dto.setReportingDate(simpleDateFormat.parse(repDate));
        
        String sampleTypeStr = resultSet.getString("sample_type");
        if(sampleTypeStr != null) dto.setSampleType(sampleTypeStr);
         }catch(ParseException parseException)
         {
            parseException.printStackTrace();
            throw new DAOException(parseException.getMessage());
         }
         
        // Billing Fields
        dto.setTotalCost(resultSet.getBigDecimal("total_cost"));
        dto.setExtraCharges(resultSet.getBigDecimal("extra_charges"));
        dto.setDiscountPercentage(resultSet.getInt("discount_percentage"));
        dto.setDiscountAmount(resultSet.getBigDecimal("discount_amount"));
        dto.setNetPayable(resultSet.getBigDecimal("net_payable"));
        dto.setAdvance(resultSet.getBigDecimal("advance"));
        dto.setNetBalance(resultSet.getBigDecimal("net_balance"));

        return dto;
   }catch(SQLException sqlException)
   {
    throw new DAOException(sqlException.getMessage());
   }
      }
}