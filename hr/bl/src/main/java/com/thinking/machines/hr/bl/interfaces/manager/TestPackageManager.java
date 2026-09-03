package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;


public interface TestPackageManager
{
     public void addTestPackageUpdateListener(TestPackageUpdateListener listener);
    public void addPackage(TestPackage testPackage,java.util.List<TestPackageDetails> testPackageDetailsList) throws BLException;
    public void updatePackage(TestPackage testPackage,java.util.List<TestPackageDetails> testPackageDetailsListToAdd,java.util.List<TestPackageDetails> testPackageDetailsListToDelete) throws BLException;
    public void deletePackage(int code) throws BLException;
    public void softDeletePackage(int code) throws BLException;
    
    public List<TestPackage> DSGetAll() throws BLException;
    public TestPackage DSGetByCode(int code) throws BLException;
    public TestPackage DSGetByTitle(String title) throws BLException;

    public boolean codeExists(int code) throws BLException;
    public boolean titleExists(String title) throws BLException;
}