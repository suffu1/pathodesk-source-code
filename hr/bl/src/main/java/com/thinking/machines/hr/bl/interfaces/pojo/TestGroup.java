package com.thinking.machines.hr.bl.interfaces.pojo;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public interface TestGroup extends java.io.Serializable,Comparable<TestGroup>
{
public void setGroupId(int groupId);
public int getGroupId();
public void setGroupName(String groupName);
public String getGroupName();
public void setCategory(String category);
public String getCategory();
}