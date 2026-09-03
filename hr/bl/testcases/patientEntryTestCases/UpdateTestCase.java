import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class UpdateTestCase {
    public static void main(String[] args) {
        try {
            // 1. DTO ka object banaya
            PatientEntryDTO dto = new PatientEntryDTOImpl();
            
            // 2. Normal Strings aur int aese assign honge
            dto.setLabNo(102);
            dto.setPatientName("Javed Khan");
            dto.setAge(25);
            dto.setMobile("9348833434");
            dto.setDoctorId(2); // Agar doctor nahi hai toh 0 dijiye
            
            // ==========================================
            // 3. ENUMS aese assign hote hain (The Magic)
            // ==========================================
            dto.setTitle(TITLE.MR);                // EnumKaNaam.VALUE
            dto.setGender(GENDER.MALE);
            dto.setAgeType(AGE_TYPE.YEARS);
            dto.setSampleType(SAMPLE_TYPE.BLOOD);
            
            // 4. Dates aese set hongi (Jaisa humne pehle discuss kiya tha)
     SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-dd-MM");
 java.util.Date todayDate=null;
try
{
 todayDate=simpleDateFormat.parse("2026-5-26");
}catch(ParseException pe)
{
System.out.println(pe.getMessage());
//do nothing
}
dto.setCollectionDate(todayDate); // Aaj ki date
            
            // 5. BigDecimal aese set hoga
            dto.setTotalAmount(new java.math.BigDecimal("2000.00"));
            dto.setTotalDiscount(new java.math.BigDecimal("500.00"));
            dto.setNetPayable(new java.math.BigDecimal("1500.00"));
            
            // 6. DAO ko call karke DTO pass kar diya
            PatientEntryDAO dao = new PatientEntryDAOImpl();
            dao.update(dto);
            
            System.out.println("Alhamdulillah! Patient Entry Save Ho Gayi. Lab No: " + dto.getLabNo());
            
        } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}