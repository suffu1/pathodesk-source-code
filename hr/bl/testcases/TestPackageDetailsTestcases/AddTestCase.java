import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
public class AddTestCase {
    public static void main(String[] args) {
TestPackageDetailsDTO dto=new TestPackageDetailsDTOImpl();
dto.setPackageCode(1);
dto.setTestMasterId(2);
        try { 
  
     TestPackageDetailsDAO dao=new TestPackageDetailsDAOImpl();
            dao.add(dto);
            System.out.println("Alhamdulillah! Patient Entry Save Ho Gayi. code :" + dto.getCode());
            
        } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}