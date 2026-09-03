package com.thinking.machines.hr.dl.dao;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.util.*;
import java.sql.*;
public class TestGroupDAOImpl implements TestGroupDAO
{
public void add(TestGroupDTO testGroupDTO) throws DAOException
{
if(testGroupDTO==null) throw new DAOException("testGropDTO is null");
String groupName=testGroupDTO.getGroupName();
String category=testGroupDTO.getCategory();
if(groupName==null) throw new DAOException("Group name required");
groupName=groupName.trim();
if(groupName.length()==0) throw new DAOException("Length of group Name is zero");
if(category!=null)
{
category=category.trim();
}
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
connection = DAOConnection.getConnection();
connection.setAutoCommit(false);
preparedStatement=connection.prepareStatement("select group_id from test_group where group_name=?");
preparedStatement.setString(1,groupName);
 resultSet=preparedStatement.executeQuery();
if(resultSet.next())
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("group Name :"+groupName+" already exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("insert into test_group(group_name,category) values(?,?)",Statement.RETURN_GENERATED_KEYS);
preparedStatement.setString(1,groupName);
 preparedStatement.setString(2,category);

preparedStatement.executeUpdate();
resultSet=preparedStatement.getGeneratedKeys();
resultSet.next();
int groupId=resultSet.getInt(1);
testGroupDTO.setGroupId(groupId);
connection.commit();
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
public void update(TestGroupDTO testGroupDTO) throws DAOException
{
if(testGroupDTO==null) throw new DAOException("testGropDTO is null");
int groupId=testGroupDTO.getGroupId();
String groupName=testGroupDTO.getGroupName();
String category=testGroupDTO.getCategory();
if(groupId<=0) throw new DAOException("Invalid group Id :"+groupId);
if(groupName==null) throw new DAOException("Group name required");
groupName=groupName.trim();
if(groupName.length()==0) throw new DAOException("Length of group Name is zero");
if(category!=null)
{
category=category.trim();
}
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
connection = DAOConnection.getConnection();
connection.setAutoCommit(false);
preparedStatement=connection.prepareStatement("select group_name from test_group where group_name=? and group_id<>?");
preparedStatement.setString(1,groupName);
preparedStatement.setInt(2,groupId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next())
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("group Name :"+groupName+" already exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("update test_group set group_name=?, category=? where group_id=?");
preparedStatement.setString(1,groupName);
if(category==null || category.length()==0)preparedStatement.setNull(2,java.sql.Types.VARCHAR);
else preparedStatement.setString(2,category);
preparedStatement.setInt(3,groupId);
preparedStatement.executeUpdate();
preparedStatement.close();
connection.close();
}catch(SQLException sqlException)
{
throw new DAOException(sqlException.getMessage());
}
}
public void delete(int groupId) throws DAOException
{
if(groupId<=0) throw new DAOException("Invalid group Id :"+groupId);
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
connection = DAOConnection.getConnection();
connection.setAutoCommit(false);
preparedStatement=connection.prepareStatement("select group_name from test_group  where group_id=?");
preparedStatement.setInt(1,groupId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("group Id :"+groupId+" doesn't exists");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("select * from test_master where group_id=?");
preparedStatement.setInt(1,groupId);
resultSet=preparedStatement.executeQuery();
if(resultSet.next())
{
throw new DAOException("Group Name is linked with Test Master :"+resultSet.getString("test_name"));
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("delete from test_group  where group_id=?");
preparedStatement.setInt(1,groupId);
preparedStatement.executeUpdate();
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
public List<TestGroupDTO> getAll() throws DAOException
{
List<TestGroupDTO> testGroupDTOList=null;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
 connection=DAOConnection.getConnection();
preparedStatement=connection.prepareStatement("select * from test_group");
resultSet=preparedStatement.executeQuery();
TestGroupDTO testGroupDTO=null;
testGroupDTOList=new ArrayList<>();
while(resultSet.next())
{
testGroupDTO=new TestGroupDTOImpl();
testGroupDTO.setGroupId(resultSet.getInt("group_id"));
testGroupDTO.setGroupName(resultSet.getString("group_name"));
testGroupDTO.setCategory(resultSet.getString("category"));
testGroupDTOList.add(testGroupDTO);
}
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
      
return testGroupDTOList;
}
public TestGroupDTO getByGroupId(int groupId) throws DAOException
{
if(groupId<=0) throw new DAOException("Invalid group Id "+groupId);
TestGroupDTO testGroupDTO=null;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
 connection=DAOConnection.getConnection();
preparedStatement=connection.prepareStatement("select * from test_group where group_id=?");
preparedStatement.setInt(1,groupId);
 resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("group Id :"+groupId+" doesn't exists");
}
testGroupDTO=new TestGroupDTOImpl();
testGroupDTO.setGroupId(resultSet.getInt("group_id"));
testGroupDTO.setGroupName(resultSet.getString("group_name"));
testGroupDTO.setCategory(resultSet.getString("category"));
resultSet.close();
preparedStatement.close();
connection.close();
return testGroupDTO;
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
public TestGroupDTO getByGroupName(String groupName) throws DAOException
{
if(groupName==null) throw new DAOException("group name is null");
groupName=groupName.trim();
if(groupName.length()==0) throw new DAOException("length of group name is zero");
TestGroupDTO testGroupDTO=null;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
connection=DAOConnection.getConnection();
preparedStatement=connection.prepareStatement("select * from test_group where group_name=?");
preparedStatement.setString(1,groupName);
resultSet=preparedStatement.executeQuery();

if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
return null;
}
testGroupDTO=new TestGroupDTOImpl();
testGroupDTO.setGroupId(resultSet.getInt("group_id"));
testGroupDTO.setGroupName(resultSet.getString("group_name"));
testGroupDTO.setCategory(resultSet.getString("category"));
resultSet.close();
preparedStatement.close();
connection.close();
return testGroupDTO;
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
public List<TestGroupDTO> getByCategory(String category) throws DAOException
{
if(category==null) throw new DAOException("category is null");
category=category.trim();
if(category.length()==0) throw new DAOException("length of category is zero");
List<TestGroupDTO> testGroupDTOList=null;
Connection connection=null;
ResultSet resultSet=null;
PreparedStatement preparedStatement=null;
try
{
 connection=DAOConnection.getConnection();
preparedStatement=connection.prepareStatement("select * from test_group where category=?");
preparedStatement.setString(1,category);
resultSet=preparedStatement.executeQuery();
TestGroupDTO testGroupDTO=null;
testGroupDTOList=new ArrayList<>();
while(resultSet.next())
{
testGroupDTO=new TestGroupDTOImpl();
testGroupDTO.setGroupId(resultSet.getInt("group_id"));
testGroupDTO.setGroupName(resultSet.getString("group_name"));
testGroupDTO.setCategory(resultSet.getString("category"));
testGroupDTOList.add(testGroupDTO);
}
resultSet.close();
preparedStatement.close();
connection.close();
return testGroupDTOList;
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
public boolean groupIdExists(int groupId) throws DAOException
{
if(groupId<=0) throw new DAOException("invalid group Id :"+groupId);
boolean exists;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;
try
{
connection=DAOConnection.getConnection();
 preparedStatement=connection.prepareStatement("select group_name from test_group where group_Id=?");
preparedStatement.setInt(1,groupId);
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
public boolean groupNameExists(String groupName) throws DAOException
{
if(groupName==null) throw new DAOException("group name is null");
groupName=groupName.trim();
if(groupName.length()==0) throw new DAOException("length of group name is zero");
boolean exists;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;

try
{
 connection=DAOConnection.getConnection();
 preparedStatement=connection.prepareStatement("select group_id from test_group where group_name=?");
preparedStatement.setString(1,groupName);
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
public boolean categoryExists(String category) throws DAOException
{
if(category==null) throw new DAOException("category is null");
category=category.trim();
if(category.length()==0) throw new DAOException("length of category is zero");
boolean exists;
Connection connection=null;
PreparedStatement preparedStatement=null;
ResultSet resultSet=null;

try
{
 connection=DAOConnection.getConnection();
 preparedStatement=connection.prepareStatement("select group_name from test_group where category=?");
preparedStatement.setString(1,category);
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
}