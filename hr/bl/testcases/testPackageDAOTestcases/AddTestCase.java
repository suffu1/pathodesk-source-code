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
            TestPackageDTO dto = new TestPackageDTOImpl();
            dto.setTitle("Thyoroid profile");
            dto.setPackageRate(new BigDecimal(2000));
            TestPackageDAO dao = new TestPackageDAOImpl();
            dao.add(dto);
            
            System.out.println("Alhamdulillah! Patient Entry Save Ho Gayi. code: " + dto.getCode());
            
        } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}