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
public class GetAllTestCase
{
public static void main(String gg[])
{
List<DoctorMaster> doctorMasterList;
try
{
DoctorMasterManager doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
doctorMasterList=doctorMasterManager.DSGetAll();
doctorMasterList.forEach((doctorMaster)->{System.out.println("Doctor Id :"+doctorMaster.getDoctorId());
System.out.println("Doctor Name :"+doctorMaster.getDoctorName());
System.out.println("Degree :"+doctorMaster.getDegree());
System.out.println("Mobile :"+doctorMaster.getContactNo());
System.out.println("Commision percent :"+doctorMaster.getCommissionPercentage());
System.out.println("------------------------------------------------------------");
});
}catch(BLException blException)
{
if(blException.hasGenericException()) System.out.println(blException.getGenericException());
if(blException.hasExceptions());
{
    List<String> properties=blException.getExceptions();
    properties.forEach((property)->{
        System.out.println(blException.getException(property));
        });
}
}
}
}