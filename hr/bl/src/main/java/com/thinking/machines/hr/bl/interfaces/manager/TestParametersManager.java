package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import java.util.*;
import com.thinking.machines.hr.bl.exceptions.*;
public interface TestParametersManager
{
    public void addTestParameters(TestParameters testParameters) throws BLException;
    public void updateTestParameters(TestParameters testParameters) throws BLException;
    public void deleteTestParameters(int paramId,int testId) throws BLException;
    public void deleteTestParametersByTestId(int testId) throws BLException;
   public TestParameters getByParamId(int paramId) throws BLException;    
   public TestParameters getByParamName(String paramName) throws BLException;
   public List<TestParameters> DSGetAll() throws BLException;
    public List<TestParameters> DSGetByTestId(int testId ) throws BLException;
   
       public boolean DSParamIdExists(int paramId) throws BLException;
       public boolean DSParamNameExists(String paramName) throws BLException;
public boolean DSTestIdExists(int testId) throws BLException;

}