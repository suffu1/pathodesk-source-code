    package com.thinking.machines.hr.dl.dao;
    import com.thinking.machines.hr.dl.dto.*;
    import com.thinking.machines.hr.dl.interfaces.dao.*;
    import com.thinking.machines.hr.dl.exceptions.*;
    import com.thinking.machines.hr.dl.interfaces.dto.*;
    import java.util.*;
    import java.math.*;
    import java.sql.*;
    public class TestMasterDAOImpl implements TestMasterDAO 
    {
    public void addAll(TestMasterDTO testMasterDTO,java.util.List<TestParametersDTO> testParametersDTOList) throws DAOException
    {
    if(testMasterDTO==null) throw new DAOException("test m  aster is null");
    int groupId=testMasterDTO.getGroupId();
    String testName=testMasterDTO.getTestName();
    String printHeadingName=testMasterDTO.getPrintHeadingName();
    String shortName=testMasterDTO.getShortName();
    BigDecimal mrp=testMasterDTO.getMRP();
    BigDecimal cost=testMasterDTO.getCost();
    String method =testMasterDTO.getMethod();
    String comments=testMasterDTO.getComments();
    if(groupId<=0) throw new DAOException("Invalid group Id :"+groupId);
    if(testName==null) throw new DAOException("test name is null");
    testName=testName.trim();
    if(testName.length()==0) throw new DAOException("length of test name is zero");
    if(printHeadingName!=null) 
    {
    printHeadingName=printHeadingName.trim();
    if(printHeadingName.length()==0) printHeadingName=null;
    }
    if(shortName!=null)
    {
    shortName=shortName.trim();
    if(shortName.length()==0) shortName=null;
    }
    if(mrp!=null && mrp.signum()==-1) throw new DAOException("mrp should not be negative");
    if(cost!=null && cost.signum()==-1)throw new DAOException("cost shuld not be negative");
    if(method!=null)
    {
    method=method.trim();
    if(method.length()==0) method=null;
    }
    if(comments!=null)
    {
    comments=comments.trim();
    if(comments.length()==0) comments=null;
    }
    Connection connection=null;
    ResultSet resultSet=null;
    PreparedStatement preparedStatement=null;
    try
    {
    connection=DAOConnection.getConnection();
    connection.setAutoCommit(false);
    preparedStatement=connection.prepareStatement("select * from test_group where group_id=?");
    preparedStatement.setInt(1,groupId);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next()==false)
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("Invalid group Id, group Id doesn't exists :"+groupId);
    }
    resultSet.close();
    preparedStatement.close();
    preparedStatement=connection.prepareStatement("select * from test_master where test_name=?");
    preparedStatement.setString(1,testName);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next())
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("test Name :"+testName+" already exists");
    }
    resultSet.close();
    preparedStatement.close();
    preparedStatement=connection.prepareStatement("insert into test_master(group_id,test_name,print_heading_name,short_name,mrp,cost,method,comments) values(?,?,?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS);
    preparedStatement.setInt(1,groupId);
    preparedStatement.setString(2,testName);
    if(printHeadingName==null) preparedStatement.setNull(3,java.sql.Types.VARCHAR);
    else preparedStatement.setString(3,printHeadingName);
    if(shortName==null) preparedStatement.setNull(4,java.sql.Types.VARCHAR);
    else preparedStatement.setString(4,shortName);
    if(mrp==null) preparedStatement.setNull(5,java.sql.Types.DECIMAL);
    else preparedStatement.setBigDecimal(5,mrp);
    if(cost==null) preparedStatement.setNull(6,java.sql.Types.DECIMAL);
    else preparedStatement.setBigDecimal(6,cost);
    if(method==null) preparedStatement.setNull(7,java.sql.Types.VARCHAR);
    else preparedStatement.setString(7,method);
    if(comments==null) preparedStatement.setNull(8,java.sql.Types.LONGVARCHAR);
    else preparedStatement.setString(8,comments);
    preparedStatement.executeUpdate();

    resultSet=preparedStatement.getGeneratedKeys();
    resultSet.next();
    int testId=resultSet.getInt(1);
    testMasterDTO.setTestId(testId);


    TestParametersDAO testParametersDAO=new TestParametersDAOImpl();
    for(TestParametersDTO testParametersDTO: testParametersDTOList)
    {
    testParametersDTO.setTestId(testId);
    testParametersDAO.add(testParametersDTO,connection);
    }
    connection.commit();

            }  catch(Exception exception) {
            try
            {
                exception.printStackTrace();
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
        
    public void updateAll(TestMasterDTO testMasterDTO,java.util.List<TestParametersDTO> testParametersDTOListToAdd,java.util.List<TestParametersDTO> testParametersDTOList,java.util.List<TestParametersDTO> testParametersDTOListToDelete) throws DAOException
    {
    if(testMasterDTO==null) throw new DAOException("test master is null");
    int testId=testMasterDTO.getTestId();
    int groupId=testMasterDTO.getGroupId();
    String testName=testMasterDTO.getTestName();
    String printHeadingName=testMasterDTO.getPrintHeadingName();
    String shortName=testMasterDTO.getShortName();
    BigDecimal mrp=testMasterDTO.getMRP();
    BigDecimal cost=testMasterDTO.getCost();
    String method =testMasterDTO.getMethod();
    String comments=testMasterDTO.getComments();
    
    if(testId<=0) throw new DAOException("Invalid test Id :"+testId);
    if(groupId<=0) throw new DAOException("Invalid group Id :"+groupId);
    if(testName==null) throw new DAOException("test name is null");
    testName=testName.trim();
    if(testName.length()==0) throw new DAOException("length of test name is zero");
    if(printHeadingName!=null) 
    {
    printHeadingName=printHeadingName.trim();
    if(printHeadingName.length()==0) printHeadingName=null;
    }
    if(shortName!=null)
    {
    shortName=shortName.trim();
    if(shortName.length()==0) shortName=null;
    }
    if(mrp!=null && mrp.signum()==-1) throw new DAOException("mrp should not be negative");
    if(cost!=null && cost.signum()==-1)throw new DAOException("cost shuld not be negative");
    if(method!=null)
    {
    method=method.trim();
    if(method.length()==0) method=null;
    }
    if(comments!=null)
    {
    comments=comments.trim();
    if(comments.length()==0) comments=null;
    }
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
    connection=DAOConnection.getConnection();
    connection.setAutoCommit(false);

    preparedStatement=connection.prepareStatement("select test_name from test_master where test_id=?");
    preparedStatement.setInt(1,testId);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next()==false)
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("test id :"+testId+" doesn't exists");
    }
    resultSet.close();
    preparedStatement.close();
    preparedStatement=connection.prepareStatement("select test_id from test_master where test_name=? and test_id<>?");
    preparedStatement.setString(1,testName);
    preparedStatement.setInt(2,testId);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next())
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("test name :"+testName+" already exists");
    }
    resultSet.close();
    preparedStatement.close();
    preparedStatement=connection.prepareStatement("select * from test_group where group_id=?");
    preparedStatement.setInt(1,groupId);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next()==false)
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("Invalid group Id, group Id doesn't exists :"+groupId);
    }
    resultSet.close();
    preparedStatement.close();
    preparedStatement=connection.prepareStatement("update test_master set group_id=?,test_name=?,print_heading_name=?,short_name=?,mrp=?,cost=?,method=?,comments=? where test_id=?");
    preparedStatement.setInt(1,groupId);
    preparedStatement.setString(2,testName);
    if(printHeadingName==null) preparedStatement.setNull(3,java.sql.Types.VARCHAR);
    else preparedStatement.setString(3,printHeadingName);
    if(shortName==null) preparedStatement.setNull(4,java.sql.Types.VARCHAR);
    else preparedStatement.setString(4,shortName);
    if(mrp==null) preparedStatement.setNull(5,java.sql.Types.DECIMAL);
    else preparedStatement.setBigDecimal(5,mrp);
    if(cost==null) preparedStatement.setNull(6,java.sql.Types.DECIMAL);
    else preparedStatement.setBigDecimal(6,cost);
    if(method==null) preparedStatement.setNull(7,java.sql.Types.VARCHAR);
    else preparedStatement.setString(7,method);
    if(comments==null) preparedStatement.setNull(8,java.sql.Types.LONGVARCHAR);
    else preparedStatement.setString(8,comments);

    preparedStatement.setInt(9,testId);
    preparedStatement.executeUpdate();
    TestParametersDAO testParametersDAO=new TestParametersDAOImpl();
    // testParametersDTOList testParametersDTOListToDelete
    for(TestParametersDTO testParametersDTO:testParametersDTOListToAdd)
    {
        testParametersDTO.setTestId(testId);
        testParametersDAO.add(testParametersDTO,connection);
    }
    for(TestParametersDTO testParametersDTO:testParametersDTOList)
    {
    testParametersDTO.setTestId(testId);   
    testParametersDAO.update(testParametersDTO,connection);    
    }
    for(TestParametersDTO testParametersDTO:testParametersDTOListToDelete)
    {
    testParametersDTO.setTestId(testId);
    testParametersDAO.delete(testParametersDTO.getParamId(),connection);    
    }
    connection.commit();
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
                    if(connection!=null)connection.setAutoCommit(true);
                    DAOConnection.closeConnection(resultSet,preparedStatement,connection);
                                
                }catch(SQLException sqlExcption)
                {
                    
                }
            }


    }
    public void delete(int testId) throws DAOException
    {
    if(testId<=0) throw new DAOException("Invalid test Id :"+testId);
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    try
    {
    connection=DAOConnection.getConnection();
    connection.setAutoCommit(false);
    TestParametersDAO testParametersDAO=new TestParametersDAOImpl();
    testParametersDAO.deleteByTestId(testId,connection);
    preparedStatement=connection.prepareStatement("delete  from test_master where test_id=?");
    preparedStatement.setInt(1,testId);
    preparedStatement.executeUpdate();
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
    public List<TestMasterDTO> getAll() throws DAOException
    {
    List<TestMasterDTO> testMasterDTOList=null;
    TestMasterDTO testMasterDTO=null;
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master");
    resultSet=preparedStatement.executeQuery();
    testMasterDTOList=new ArrayList<>();
    while(resultSet.next())
    {
    testMasterDTO=new TestMasterDTOImpl();
    testMasterDTO.setTestId(resultSet.getInt("test_id"));
    testMasterDTO.setGroupId(resultSet.getInt("group_id"));
    testMasterDTO.setTestName(resultSet.getString("test_name"));
    testMasterDTO.setPrintHeadingName(resultSet.getString("print_heading_name"));
    testMasterDTO.setShortName(resultSet.getString("short_name"));
    testMasterDTO.setMRP(resultSet.getBigDecimal("mrp"));
    testMasterDTO.setCost(resultSet.getBigDecimal("cost"));
    testMasterDTO.setMethod(resultSet.getString("method"));
    testMasterDTO.setComments(resultSet.getString("comments"));
    testMasterDTOList.add(testMasterDTO);
    }
    return testMasterDTOList;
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
    public TestMasterDTO getByTestId(int testId) throws DAOException
    {
    if(testId<=0) throw new DAOException("Invalid test Id :"+testId);
    TestMasterDTO testMasterDTO;
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master where test_id=?");
    preparedStatement.setInt(1,testId);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next()==false)
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("Test Id :"+testId+" doesn't exists");
    }
    testMasterDTO=new TestMasterDTOImpl();
    testMasterDTO.setTestId(resultSet.getInt("test_id"));
    testMasterDTO.setGroupId(resultSet.getInt("group_id"));
    testMasterDTO.setTestName(resultSet.getString("test_name"));
    testMasterDTO.setPrintHeadingName(resultSet.getString("print_heading_name"));
    testMasterDTO.setShortName(resultSet.getString("short_name"));
    testMasterDTO.setMRP(resultSet.getBigDecimal("mrp"));
    testMasterDTO.setCost(resultSet.getBigDecimal("cost"));
    testMasterDTO.setMethod(resultSet.getString("method"));
    testMasterDTO.setComments(resultSet.getString("comments"));
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return testMasterDTO;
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
    public TestMasterDTO getByTestName(String testName) throws DAOException
    {
    if(testName==null) throw new DAOException("testName==null");
    testName=testName.trim();
    if(testName.length()==0) throw new DAOException("length of test name is zero");
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    TestMasterDTO testMasterDTO;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master where test_name=?");
    preparedStatement.setString(1,testName);
    resultSet=preparedStatement.executeQuery();
    if(resultSet.next()==false)
    {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return null;
    }
    testMasterDTO=new TestMasterDTOImpl();
    testMasterDTO.setTestId(resultSet.getInt("test_id"));
    testMasterDTO.setGroupId(resultSet.getInt("group_id"));
    testMasterDTO.setTestName(resultSet.getString("test_name"));
    testMasterDTO.setPrintHeadingName(resultSet.getString("print_heading_name"));
    testMasterDTO.setShortName(resultSet.getString("short_name"));
    testMasterDTO.setMRP(resultSet.getBigDecimal("mrp"));
    testMasterDTO.setCost(resultSet.getBigDecimal("cost"));
    testMasterDTO.setMethod(resultSet.getString("method"));
    testMasterDTO.setComments(resultSet.getString("comments"));
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return testMasterDTO;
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
    public List<TestMasterDTO> getByGroupId(int groupId) throws DAOException
    {
    if(groupId<=0) throw new DAOException("Invalid group Id :"+groupId);
    List<TestMasterDTO> testMasterDTOList=null;
    TestMasterDTO testMasterDTO=null;
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master where group_id=?");
    preparedStatement.setInt(1,groupId);
    resultSet=preparedStatement.executeQuery();
    testMasterDTOList=new ArrayList<>();
    while(resultSet.next())
    {
    testMasterDTO=new TestMasterDTOImpl();
    testMasterDTO.setTestId(resultSet.getInt("test_id"));
    testMasterDTO.setGroupId(resultSet.getInt("group_id"));
    testMasterDTO.setTestName(resultSet.getString("test_name"));
    testMasterDTO.setPrintHeadingName(resultSet.getString("print_heading_name"));
    testMasterDTO.setShortName(resultSet.getString("short_name"));
    testMasterDTO.setMRP(resultSet.getBigDecimal("mrp"));
    testMasterDTO.setCost(resultSet.getBigDecimal("cost"));
    testMasterDTO.setMethod(resultSet.getString("method"));
    testMasterDTO.setComments(resultSet.getString("comments"));
    testMasterDTOList.add(testMasterDTO);
    }
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return testMasterDTOList;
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
    public boolean testIdExists(int testId) throws DAOException
    {
    if(testId<=0) throw new DAOException("Invalid test Id :"+testId);
    boolean exists=false;
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master where test_id=?");
    preparedStatement.setInt(1,testId); 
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
                    DAOConnection.closeConnection(null,preparedStatement,connection);
                }catch(Exception exception)
                {
                    throw new DAOException(exception.getMessage()); 
                }
            }
    return exists;
    }
    public boolean testNameExists(String testName) throws DAOException
    {
    if(testName==null) throw new DAOException("test name is null");
    testName=testName.trim();
    if(testName.length()==0) throw new DAOException("length of test name is zero");
    boolean exists=false;
    Connection connection=null;
    PreparedStatement preparedStatement=null;
    ResultSet resultSet=null;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master where test_name=?");
    preparedStatement.setString(1,testName); 
    resultSet=preparedStatement.executeQuery();
    exists=resultSet.next();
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
    
    return exists;
    }
    public boolean groupIdExists(int groupId) throws DAOException
    {
    if(groupId<=0) throw new DAOException("Invalid test Id :"+groupId);
    boolean exists=false;
    Connection  connection=null;
    ResultSet resultSet=null;
    PreparedStatement preparedStatement=null;
    try
    {
    connection=DAOConnection.getConnection();
    preparedStatement=connection.prepareStatement("select * from test_master where group_id=?");
    preparedStatement.setInt(1,groupId); 
    resultSet=preparedStatement.executeQuery();
    exists=resultSet.next();
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return exists;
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

    }