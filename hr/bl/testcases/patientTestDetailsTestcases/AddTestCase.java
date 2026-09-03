import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public class AddTestCase {
    public static void main(String[] args) {
        try {
            // 1. DTO ka object banaya
   PatientTestDetailsDTO dto = new PatientTestDetailsDTOImpl();
            dto.setLabNo(104);
             dto.setTestId(2);
dto.setTestType(TEST_TYPE.PACKAGE);
dto.setRate(new BigDecimal(200));
            // 2. Normal Strings aur int aese assign honge
            
            PatientTestDetailsDAO dao = new PatientTestDetailsDAOImpl();
            dao.add(dto);
            
            System.out.println("Alhamdulillah! Patient Entry Save Ho Gayi. Lab No: " + dto.getLabNo());
            
        } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}