import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
public class AddTestCase {
    public static void main(String[] args) {
        try {
TestMasterDTO testMasterDTO=new TestMasterDTOImpl();
testMasterDTO.setGroupName(2);
testMasterDTO.setTestName("xyz");
testMasterDTO.setPrintHeadingName("Some headings");
testMasterDTO.setShortName("some short name 2");
testMasterDTO.setMrp(new BigDecimal(200));
TestGroupDAO dao=new TestGroupDAOImpl();
            dao.add(dto);
            
            System.out.println("Alhamdulillah! Patient Entry Save Ho Gayi. Lab No: " + dto.getLabNo());
            
        } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}