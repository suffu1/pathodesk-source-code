package com.thinking.machines.hr.dl.dto;
import com.thinking.machines.hr.dl.interfaces.dto.*;
public class TestGroupDTOImpl implements TestGroupDTO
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
public int compareTo(TestGroupDTO testGroupDTO)
{
return this.groupId-testGroupDTO.getGroupId();
}
public boolean equals(Object other)
{
if(!(other instanceof TestGroupDTO))return false;
TestGroupDTO testGroupDTO=(TestGroupDTO) other;
return this.groupId==testGroupDTO.getGroupId();
}
}