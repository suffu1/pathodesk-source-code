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
public class DoctorMasterUpdateTestCase
{
public static void main(String gg[])
{
DoctorMaster doctorMaster=new DoctorMasterImpl();
doctorMaster.setDoctorId(2);
doctorMaster.setDoctorName("dr khalid nagori");
doctorMaster.setDegree("M.D");
doctorMaster.setContactNo("1231231231");
doctorMaster.setCommissionPercentage(new BigDecimal(10));
try
{
DoctorMasterManager doctorMasterManager=new DoctorMasterManagerImpl();
doctorMasterManager.updateDoctorMaster(doctorMaster);
System.out.println("doctor updated");
}catch(BLException blException)
{
if(blException.hasGenericException())System.out.println(blException.getGenericException());
if(blException.hasExceptions())
{
    List<String> properties=blException.getExceptions();
    properties.forEach((property)->{System.out.println(blException.getException(property));});
}
}
}
}