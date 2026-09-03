import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class GetByTitleTestCase {
    public static void main(String[] args) {      
String title = args[0];
TestPackageDTO testPackageDTO=new TestPackageDTOImpl();
try
{
TestPackageDAO testPackageDAO=new TestPackageDAOImpl();
testPackageDTO=testPackageDAO.getByTitle(title);
System.out.println("Code :"+testPackageDTO.getCode());
System.out.println("Title :"+testPackageDTO.getTitle());
System.out.println("Package rate :"+testPackageDTO.getPackageRate());
System.out.println("is active :"+testPackageDTO.getIsActive());
       } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}