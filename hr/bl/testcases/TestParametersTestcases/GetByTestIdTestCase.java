import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;



import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class GetByTestIdTestCase {
    public static void main(String[] args) {      
int testId=Integer.parseInt(args[0]);
List<TestParameters> testParametersList;
try
{
TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
 testParametersList=testParametersManager.DSGetByTestId(testId);
testParametersList.forEach((testParameters)->{
System.out.println("Param Id :"+testParameters.getParamId());
System.out.println("Test Id :"+testParameters.getTestId());
System.out.println("Unit :"+testParameters.getUnit());
System.out.println("Default value :"+testParameters.getDefaultValue());	
System.out.println("Normal Range :"+testParameters.getNormalRange());
System.out.println("Minimum Range :"+testParameters.getMinRange());
System.out.println("Maximum Range :"+testParameters.getMaxRange());
System.out.println("Test Method :"+testParameters.getTestMethod());
System.out.println("Test Notes :"+testParameters.getTestNotes());
System.out.println("Machine keywords  :"+testParameters.getMachinesKeyword());
System.out.println("-------------------------------------------");
});
      } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}