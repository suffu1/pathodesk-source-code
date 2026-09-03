import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;
public class GetByGroupNameTestCase {
    public static void main(String[] args) {      
String groupName=args[0];
TestGroupDTO testGroupDTO;
try{ 
     TestGroupDAO testGroupDAO=new TestGroupDAOImpl();
testGroupDTO=testGroupDAO.getByGroupName(groupName);
System.out.println("Group Id :"+testGroupDTO.getGroupId());
System.out.println("Group name :"+testGroupDTO.getGroupName());
System.out.println("Category :"+testGroupDTO.getCategory());	
       } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}