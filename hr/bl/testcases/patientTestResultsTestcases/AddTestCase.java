import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
public class AddTestCase {
    public static void main(String[] args) {
        try {
            // 1. DTO ka object banaya

          PatientTestResultsDTO patientTestResultsDTO=new PatientTestResultsDTOImpl();
patientTestResultsDTO.setLabNo(101);
patientTestResultsDTO.setTestId(1);
patientTestResultsDTO.setParamId(1);
patientTestResultsDTO.setObservedValue("10 ml");
patientTestResultsDTO.setIsAbnormal(false);
PatientTestResultsDAO dao=new PatientTestResultsDAOImpl();	
            
dao.add(patientTestResultsDTO);
            
            System.out.println("Alhamdulillah! Patient Entry Save Ho Gayi. result Id: " +patientTestResultsDTO.getResultId());
            
        } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}