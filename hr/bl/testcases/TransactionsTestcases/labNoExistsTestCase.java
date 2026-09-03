import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class labNoExistsTestCase {
    public static void main(String[] args) {      
int labNo=Integer.parseInt(args[0]);
PatientEntryDTO patientEntryDTO;
try { 
     PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
System.out.println("patient Exists:"+patientEntryDAO.labNoExists(labNo));
       } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}