package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
public class DoctorMasterModel //extends AbstractTableModel
{
    private java.util.List<DoctorMaster>  doctorMasterList=null;
    private DoctorMasterManager doctorMasterManager=null;

public DoctorMasterModel() throws BLException
{
    doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
    doctorMasterList=doctorMasterManager.DSGetAll();
}
public java.util.List<DoctorMaster> getDoctorMaster()
{
    return this.doctorMasterList;
}

//Application specific methods
public void add(DoctorMaster doctorMaster) throws BLException
{
    doctorMasterManager.addDoctorMaster(doctorMaster);
    doctorMasterList.add(doctorMaster);
}
}