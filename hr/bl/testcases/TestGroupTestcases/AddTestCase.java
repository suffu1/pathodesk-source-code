import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;

import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import java.math.*;
import java.util.*;
public class AddTestCase
{
public static void main(String gg[])
{
TestGroup testGroup=new TestGroupImpl();
testGroup.setGroupName("new Test Group 4");
try
{
    TestGroupManager testGroupManager=TestGroupManagerImpl.getTestGroupManager();
    testGroupManager.addTestGroup(testGroup);
    System.out.println("test group is added with group id :"+testGroup.getGroupId());

}catch(BLException blException)
{
if(blException.hasGenericException()) System.out.println(blException.getGenericException());
if(blException.hasExceptions())
{
List<String> properties=blException.getExceptions();
properties.forEach((e)->{System.out.println(blException.getException(e));});
}
}
}
}