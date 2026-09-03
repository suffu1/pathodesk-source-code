import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class GetAllTestCase {
    public static void main(String[] args) {      
List<TestGroupDTO> testGroupDTOList;
try { 
      TestGroupDAO testGroupDAO=new TestGroupDAOImpl();
   testGroupDTOList=  testGroupDAO.getAll();
testGroupDTOList.forEach((testGroupDTO)->{
System.out.println("Group Id :"+testGroupDTO.getGroupId());
System.out.println("Group name :"+testGroupDTO.getGroupName());
System.out.println("Category :"+testGroupDTO.getCategory());
System.out.println("_____________________________________________________");
});
       } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}