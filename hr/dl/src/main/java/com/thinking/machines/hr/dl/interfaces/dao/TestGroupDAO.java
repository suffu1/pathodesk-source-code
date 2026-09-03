package com.thinking.machines.hr.dl.interfaces.dao;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import java.util.*;
public interface TestGroupDAO
{
public void add(TestGroupDTO testGroupDTO) throws DAOException;
public void update(TestGroupDTO testGroupDTO) throws DAOException;
public void delete(int groupId) throws DAOException;
public List<TestGroupDTO> getAll() throws DAOException;
public TestGroupDTO getByGroupId(int groupId) throws DAOException;
public TestGroupDTO getByGroupName(String groupName) throws DAOException;
public List<TestGroupDTO> getByCategory(String category) throws DAOException;
public boolean groupIdExists(int groupId) throws DAOException;
public boolean groupNameExists(String groupName) throws DAOException;
public boolean categoryExists(String category) throws DAOException;
}