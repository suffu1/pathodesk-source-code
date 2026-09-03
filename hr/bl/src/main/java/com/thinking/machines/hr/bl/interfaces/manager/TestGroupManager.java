package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import java.util.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
public interface TestGroupManager
{
    public void addTestGroup(TestGroup testGroup) throws BLException;
    public void updateTestGroup(TestGroup testGroup) throws BLException;
    public void deleteTestGroup(int groupId) throws BLException;

   public TestGroup getByGroupId(int groupId)throws BLException;
   public boolean groupNameExists(String groupName) throws BLException;
    public List<TestGroup> DSGetAll()throws BLException;
       public boolean DSGroupIdExists(int groupId)throws BLException;
         public TestGroup getByGroupName(String groupName) throws BLException;
        public void addTestUpdateListeners(TestGroupUpdateListener listener);
}