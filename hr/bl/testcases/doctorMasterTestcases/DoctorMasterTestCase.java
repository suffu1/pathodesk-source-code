import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;
import java.math.*;
import java.util.*;
public class DoctorMasterTestCase
{
public static void main(String gg[])
{
List<DoctorMasterDTO> doctorMasterDTOList;
try
{
DoctorMasterDAO doctorMasterDAO=new DoctorMasterDAOImpl();
doctorMasterDTOList=doctorMasterDAO.getAll();
doctorMasterDTOList.forEach((n)->{
System.out.println("Doctor Id :"+n.getDoctorId());
System.out.println("Doctor Name :"+n.getDoctorName());
System.out.println("Degree :"+n.getDegree());
System.out.println("Mobile :"+n.getMobile());
System.out.println("Commision percent :"+n.getCommisionPer());
System.out.println("_______________________________________________");
});
}catch(DAOException daoException)
{
System.out.println(daoException.getMessage());
}
}
}