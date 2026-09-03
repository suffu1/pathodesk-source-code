import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;

public class GetByLabNoTestCase {
    public static void main(String[] args) {      
int labNo=Integer.parseInt(args[0]);
try { 
PatientTestDetailsDTO patientTestDetailsDTO;
PatientTestDetailsDAO patientTestDetailsDAO=new PatientTestDetailsDAOImpl();
patientTestDetailsDTO=patientTestDetailsDAO.getByLabNo(labNo);
System.out.println(patientTestDetailsDTO.getId());
System.out.println(patientTestDetailsDTO.getLabNo());
System.out.println(patientTestDetailsDTO.getTestId());
System.out.println(patientTestDetailsDTO.getTestType());
System.out.println(patientTestDetailsDTO.getRate());

       } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}