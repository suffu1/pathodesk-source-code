    package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.notifications.*;
    import com.thinking.machines.hr.bl.interfaces.pojo.*;
    import com.thinking.machines.hr.bl.pojo.*;
        import java.util.*;
    import com.thinking.machines.hr.bl.exceptions.*;
    public interface TestMasterManager
    {
        public void addTestMaster(TestMaster testMaster,List<TestParameters> testParametersList) throws BLException;
        public void updateTestMaster(TestMaster testMaster,List<TestParameters> testParametersListToAdd,List<TestParameters> testParametersList ,List<TestParameters> testParametersListToDelete) throws BLException;
        public void deleteTestMaster(int testId) throws BLException;

        public TestMaster DSGetByTestId(int testId) throws BLException;    
        public List<TestMaster> DSGetAll() throws BLException;
        public TestMaster  DSGetByTestName(String testName) throws BLException;
        public boolean DSTestNameExists(String testName) throws BLException;
    public boolean DSTestIdExists(int testId) throws BLException;
    public void setTestMasterAddListener(TestMasterAddListener listener);
    }