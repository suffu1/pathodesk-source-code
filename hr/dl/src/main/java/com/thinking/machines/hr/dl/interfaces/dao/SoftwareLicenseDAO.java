package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
public interface SoftwareLicenseDAO
{
public void add(SoftwareLicenseDTO softwareLicenseDTO) throws DAOException;
public void update(SoftwareLicenseDTO softwareLicenseDTO) throws DAOException;
public void updateLRDate(Date date) throws DAOException;
public boolean licenseExists() throws DAOException;
public SoftwareLicenseDTO getLicense() throws DAOException;
public boolean isPlanActive() throws DAOException;
}