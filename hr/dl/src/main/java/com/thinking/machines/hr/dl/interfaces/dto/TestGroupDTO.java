package com.thinking.machines.hr.dl.interfaces.dto;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public interface TestGroupDTO extends java.io.Serializable,Comparable<TestGroupDTO>
{
public void setGroupId(int groupId);
public int getGroupId();
public void setGroupName(String groupName);
public String getGroupName();
public void setCategory(String category);
public String getCategory();
}