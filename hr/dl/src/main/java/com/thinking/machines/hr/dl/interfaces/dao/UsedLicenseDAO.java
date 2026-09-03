package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
public interface UsedLicenseDAO
{
    public void add(UsedLicenseDTO usedLicenseDTO) throws DAOException;
    public void update(UsedLicenseDTO usedLicenseDTO) throws DAOException;
    public Set<UsedLicenseDTO> getUsedLicense() throws DAOException;
}