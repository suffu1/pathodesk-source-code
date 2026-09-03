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
public class ContactNoExistsTestCase
{
public static void main(String gg[])
{
int doctorId=Integer.parseInt(gg[0]);
try
{
DoctorMasterManager doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
System.out.println(doctorMasterManager.DSDoctorIdExists(doctorId));
}catch(BLException blException)
{
    if(blException.hasGenericException())System.out.println(blException.getGenericException());
    if(blException.hasExceptions())
    {
   List<String> properties=blException.getExceptions();
   properties.forEach((property)->{
System.out.println(blException.getException(property));
   });
    }
}
}
}