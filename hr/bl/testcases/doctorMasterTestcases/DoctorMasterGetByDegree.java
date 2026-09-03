import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;
import java.math.*;
import java.util.*;
public class DoctorMasterGetByDegree
{
public static void main(String gg[])
{
String name=gg[0];
List<DoctorMasterDTO> doctorMasterDTOList;
try
{
DoctorMasterDAO doctorMasterDAO=new DoctorMasterDAOImpl();
doctorMasterDTOList=doctorMasterDAO.getByName(name);
doctorMasterDTOList.forEach((doctorMasterDTO)->{System.out.println("Doctor Id :"+doctorMasterDTO.getDoctorId());
System.out.println("Doctor Name :"+doctorMasterDTO.getDoctorName());
System.out.println("Degree :"+doctorMasterDTO.getDegree());
System.out.println("Mobile :"+doctorMasterDTO.getMobile());
System.out.println("Commision percent :"+doctorMasterDTO.getCommisionPer());
System.out.println("------------------------------------------------------------");
});
}catch(DAOException daoException)
{
System.out.println(daoException.getMessage());
}
}
}