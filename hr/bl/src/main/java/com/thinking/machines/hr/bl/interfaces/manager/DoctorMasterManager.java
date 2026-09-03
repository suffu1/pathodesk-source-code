package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.interfaces.notification.*;
import java.util.*;
import com.thinking.machines.hr.bl.exceptions.*;
public interface DoctorMasterManager 
{
    public void addDoctorMaster(DoctorMaster doctorMaster) throws BLException;
    public void updateDoctorMaster(DoctorMaster doctorMaster) throws BLException;
    public void deleteDoctorMaster(int doctorId) throws BLException;

   public DoctorMaster getByContactNo(String contactNo) throws BLException;    
    public List<DoctorMaster> DSGetAll() throws BLException;
    public DoctorMaster  DSGetByDoctorId(int doctorId) throws BLException;
       public boolean DSContactNoExists(String contactNo) throws BLException;
public boolean DSDoctorIdExists(int doctorId) throws BLException;
public void addDoctorUpdateListener(DoctorMasterUpdateListener listener);
}