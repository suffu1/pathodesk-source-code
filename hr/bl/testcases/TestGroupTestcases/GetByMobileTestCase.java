import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.text.*;

public class GetByMobileTestCase{
    public static void main(String[] args) {      
String mobile=args[0];
List<PatientEntryDTO> patientEntryDTOList;
SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-dd-MM");
try { 
      PatientEntryDAO patientEntryDAO=new PatientEntryDAOImpl();
   patientEntryDTOList=  patientEntryDAO.getByMobile(mobile);
patientEntryDTOList.forEach((patientEntryDTO)->{
System.out.print("Lab NO   :"+patientEntryDTO.getLabNo()+" | ");
System.out.print("Title    :"+patientEntryDTO.getTitle()+" | ");
System.out.print("Patient Name   :"+patientEntryDTO.getPatientName()+" | ");
System.out.print("Age   :"+patientEntryDTO.getAge()+" | ");
System.out.print("Age_Type  :"+patientEntryDTO.getAgeType()+" | ");
System.out.print("Gender   :"+patientEntryDTO.getGender()+" | ");
System.out.print("Mobile    :"+patientEntryDTO.getMobile()+" | ");
/*System.out.print("Doctor Id    :"+patientEntryDTO.getDoctorId()+" | ");
System.out.print("Collection Date    :"+simpleDateFormat.format(patientEntryDTO.getCollectionDate())+" | ");
System.out.print("Received Date     :"+simpleDateFormat.format(patientEntryDTO.getReceivedDate())+" | ");
if(patientEntryDTO.getReportingDate()==null) System.out.print("Reporint Date  : null"+" | ");
else System.out.println("Reporting Date       :"+simpleDateFormat.format(patientEntryDTO.getReportingDate())+" | ");
System.out.print("Sample type    :"+patientEntryDTO.getSampleType()+" | ");
System.out.print("Total amount    :"+patientEntryDTO.getTotalAmount()+" | ");
System.out.print("Total discount  :"+patientEntryDTO.getTotalDiscount()+" | ");
System.out.print("Net payable    :"+patientEntryDTO.getNetPayable()+" | ");*/
System.out.println("\n");
});
       } catch (Exception e) {
            System.out.println("Kahin galti ho gayi: " + e.getMessage());
            e.printStackTrace();
        }

    }
}