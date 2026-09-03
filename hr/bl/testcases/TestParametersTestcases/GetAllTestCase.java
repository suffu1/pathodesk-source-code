import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class GetAllTestCase {
    public static void main(String[] args) {      
List<TestParametersDTO> testParametersDTOList;
try
{
TestParametersDAO dao=new TestParametersDAOImpl();
 testParametersDTOList=dao.getAll();
testParametersDTOList.forEach((dto)->{
System.out.println("Param Id :"+dto.getParamId());
System.out.println("Test Id :"+dto.getTestId());
System.out.println("Unit :"+dto.getUnit());
System.out.println("Default value :"+dto.getDefaultValue());	
System.out.println("Normal Range :"+dto.getNormalRange());
System.out.println("Minimum Range :"+dto.getMinRange());
System.out.println("Maximum Range :"+dto.getMaxRange());
System.out.println("Test Method :"+dto.getTestMethod());
System.out.println("Test Notes :"+dto.getTestNotes());
System.out.println("Machine keywords  :"+dto.getMachinesKeyword());
System.out.println("-------------------------------------------");
});
      } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}