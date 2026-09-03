package com.thinking.machines.hr.bl.manager;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import java.util.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;

public class TestGroupManagerImpl implements TestGroupManager
{
    private Map<Integer,TestGroup> groupIdWiseTestGroupMap=null;
    private Map<String,TestGroup> groupNameWiseTestGroupMap=null;
    private Set<TestGroup> groupSet=null;
    private static TestGroupManager testGroupManager=null;
    private List<TestGroupUpdateListener> listeners=null;
private TestGroupManagerImpl() throws BLException
{
    populateDataStructures();
}
public static TestGroupManager getTestGroupManager() throws BLException
{
    if(testGroupManager==null) testGroupManager=new TestGroupManagerImpl();
    return testGroupManager;
}

public void populateDataStructures() throws BLException
{
    listeners=new ArrayList<>();
    java.util.List<TestGroupDTO> testGroupDTOList=null;
groupNameWiseTestGroupMap=new HashMap<>();
groupIdWiseTestGroupMap=new HashMap<>();
groupSet=new TreeSet<>();
    try
    {
TestGroupDAO testGroupDAO=new TestGroupDAOImpl();
    testGroupDTOList=testGroupDAO.getAll();
    testGroupDTOList.forEach((testGroupDTO)->{
  TestGroup testGroup=new TestGroupImpl();
  testGroup.setGroupName(testGroupDTO.getGroupName());
  testGroup.setGroupId(testGroupDTO.getGroupId());
  testGroup.setCategory(testGroupDTO.getCategory());

groupIdWiseTestGroupMap.put(testGroup.getGroupId(),testGroup);
groupNameWiseTestGroupMap.put(testGroup.getGroupName(),testGroup);
groupSet.add(testGroup);
});

    }catch(DAOException daoException)
    {
        BLException blException=new BLException();
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }
}
    public void addTestGroup(TestGroup testGroup) throws BLException
    {

        BLException blException=new BLException();
        if(testGroup==null) 
        {
            blException.setGenericException("test group is null");
            throw blException;
        }
        int groupId=testGroup.getGroupId();
        if(groupId!=0)  blException.addException("groupId","groupId should be zero,it is auto generated");
    String groupName=testGroup.getGroupName();
    if(groupName==null) blException.addException("groupName","group Name cannot be null");
    groupName=groupName.trim();
    if(groupName.length()==0) blException.addException("groupName","group Name required");
    String category=testGroup.getCategory();
    if(category!=null)
    {
        category=category.trim();
        if(category.length()==0) category="Pathology";
    }
    else if(category==null) category="Pathology";
        testGroup.setCategory(category);
     if(blException.hasExceptions()) throw blException;
     try
    {
  TestGroupDTO testGroupDTO=new TestGroupDTOImpl();
  testGroupDTO.setGroupName(groupName);
  testGroupDTO.setCategory(category);

  TestGroupDAO testGroupDAO=new TestGroupDAOImpl();
  testGroupDAO.add(testGroupDTO);
  
  TestGroup dsTestGroup=new TestGroupImpl();
  dsTestGroup.setGroupName(groupName);
  dsTestGroup.setCategory(category);
  dsTestGroup.setGroupId(testGroupDTO.getGroupId());
testGroup.setGroupId(testGroupDTO.getGroupId());

  groupIdWiseTestGroupMap.put(dsTestGroup.getGroupId(),dsTestGroup);
  groupNameWiseTestGroupMap.put(dsTestGroup.getGroupName(),dsTestGroup);
  groupSet.add(dsTestGroup);
  for(TestGroupUpdateListener listener : listeners) {
        listener.onGroupUpdated();
    }

    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }      
           
    }
    public void updateTestGroup(TestGroup testGroup) throws BLException
    {
BLException blException=new BLException();
        if(testGroup==null) 
        {
            blException.setGenericException("test group is null");
            throw blException;
        }
        int groupId=testGroup.getGroupId();
        if(groupId==0)  blException.addException("groupId","groupId required");
    String groupName=testGroup.getGroupName();
    if(groupName==null) blException.addException("groupName","group Name cannot be null");
    groupName=groupName.trim();
    if(groupName.length()==0) blException.addException("groupName","group Name required");
    String category=testGroup.getCategory();
     TestGroup testGroupToRemove=groupIdWiseTestGroupMap.get(groupId);
     if(testGroupToRemove==null) blException.addException("testGroupToRemove","there is no group name against group Id "+groupId);
          if(blException.hasExceptions()) throw blException;
     try
    {
        
  TestGroupDTO testGroupDTO=new TestGroupDTOImpl();
  testGroupDTO.setGroupName(groupName);
  testGroupDTO.setCategory(category);
  testGroupDTO.setGroupId(groupId);

  TestGroupDAO testGroupDAO=new TestGroupDAOImpl();
  testGroupDAO.update(testGroupDTO);
  
  TestGroup dsTestGroup=new TestGroupImpl();
  dsTestGroup.setGroupName(groupName);
  dsTestGroup.setCategory(category);
  dsTestGroup.setGroupId(testGroupDTO.getGroupId());
groupIdWiseTestGroupMap.remove(testGroupToRemove.getGroupId());
groupNameWiseTestGroupMap.remove(testGroupToRemove.getGroupName());
groupNameWiseTestGroupMap.remove(testGroupToRemove);

  groupIdWiseTestGroupMap.put(dsTestGroup.getGroupId(),dsTestGroup);
  groupNameWiseTestGroupMap.put(dsTestGroup.getGroupName(),dsTestGroup);
  groupSet.add(dsTestGroup);

    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }      
    }

    public void deleteTestGroup(int groupId) throws BLException
{
        BLException blException=new BLException();
        if(groupId==0)  blException.addException("groupId","groupId required");
     
         TestGroup testGroupToRemove=groupIdWiseTestGroupMap.get(groupId);
         if(testGroupToRemove==null) blException.addException("testGroupToRemove","there is no group name against group Id "+groupId);
          if(blException.hasExceptions()) throw blException;
     try
    {
  TestGroupDAO testGroupDAO=new TestGroupDAOImpl();
  testGroupDAO.delete(groupId);

 groupIdWiseTestGroupMap.remove(testGroupToRemove.getGroupId());
 groupNameWiseTestGroupMap.remove(testGroupToRemove.getGroupName());
 groupSet.remove(testGroupToRemove);
    }catch(DAOException daoException)
    {
        blException.setGenericException(daoException.getMessage());
        throw blException;
    }      
    }
    
   public TestGroup getByGroupId(int groupId) throws BLException
   {
return groupIdWiseTestGroupMap.get(groupId);
  }
  public TestGroup getByGroupName(String groupName) throws BLException
  {
    return this.groupNameWiseTestGroupMap.get(groupName);
  }
     public List<TestGroup> DSGetAll()throws BLException
    {
        List<TestGroup> testGroupList=new ArrayList<>();
        try
        {
       this.groupSet.forEach((dsTestGroup)->{
TestGroup testGroup=new TestGroupImpl();
testGroup.setGroupId(dsTestGroup.getGroupId());
testGroup.setGroupName(dsTestGroup.getGroupName());
testGroup.setCategory(dsTestGroup.getCategory());
testGroupList.add(testGroup);      
       });
       return testGroupList;
        }catch(DAOException daoException)
    {
BLException blException=new BLException();
blException.setGenericException(daoException.getMessage());
throw blException;
    }
        }
       public boolean DSGroupIdExists(int groupId)throws BLException
    {
    return groupIdWiseTestGroupMap.containsKey(groupId);
    }
    public boolean groupNameExists(String groupName) throws BLException
    {
        return groupNameWiseTestGroupMap.containsKey(groupName);
    }
public void addTestUpdateListeners(TestGroupUpdateListener listener)
{
    this.listeners.add(listener);
}
}