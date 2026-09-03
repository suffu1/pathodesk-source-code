import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;

import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import java.math.*;
import java.util.*;
public class AddTestCase
{
public static void main(String gg[])
{
    System.out.println("AddTestCase class ke andr hu me");
DoctorMaster doctorMaster=new DoctorMasterImpl();
doctorMaster.setDoctorName("dr sufiyan nagori");
doctorMaster.setDegree("MBBS");
doctorMaster.setAddress1("Nagori colory dashera maidan ke samne");
doctorMaster.setCity("Mahidpur");
doctorMaster.setEmailId("Sufiyannagori@gmail.com");
doctorMaster.setCommissionPercentage(new BigDecimal(10));
try
{
DoctorMasterManager doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
doctorMasterManager.addDoctorMaster(doctorMaster);
System.out.println("doctor is added with dr id :"+doctorMaster.getDoctorId());
}catch(BLException blException)
{
if(blException.hasGenericException()) System.out.println(blException.getGenericException());
if(blException.hasExceptions())
{
    List<String> properties=blException.getExceptions();
properties.forEach((e)->{System.out.println(blException.getException(e));});
}
}
}
}