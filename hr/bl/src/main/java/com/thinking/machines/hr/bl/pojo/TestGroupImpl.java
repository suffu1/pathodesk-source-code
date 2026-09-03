package com.thinking.machines.hr.bl.pojo;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
public class TestGroupImpl implements TestGroup
{
private int groupId;
private String groupName;
private String category;
public void setGroupId(int groupId)
{
this.groupId=groupId;
}
public int getGroupId()
{
return this.groupId;
}
public void setGroupName(String groupName)
{
this.groupName=groupName;
}
public String getGroupName()
{
return this.groupName;
}
public void setCategory(String category)
{
this.category=category;
}
public String getCategory()
{
return this.category;
}
public int compareTo(TestGroup testGroup)
{
return this.groupId-testGroup.getGroupId();
}
public boolean equals(Object other)
{
if(!(other instanceof TestGroup))return false;
TestGroup testGroup=(TestGroup) other;
return this.groupId==testGroup.getGroupId();
}
}