
package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import java.util.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;


public interface TestPackageDetailsManager
{
    public void addTestPackageDetails(TestPackageDetails testPackageDetails) throws BLException;
    public void updateTestPackageDetails(TestPackageDetails testPackageDetails) throws BLException;
    public void deleteTestPackageDetails(int code) throws BLException;
    
    // Naya aur zaroori method: Ek package ke saare tests ek sath delete karne ke liye
    public void deleteByPackageCode(int packageCode) throws BLException;
    
    public List<TestPackageDetails> DSGetAll() throws BLException;
    public TestPackageDetails DSGetByCode(int code) throws BLException;
    
    // Sabse important: Ek package ke andar kaun-kaun se tests hain, wo nikalne ke liye
    public List<TestPackageDetails> DSGetByPackageCode(int packageCode) throws BLException;
}