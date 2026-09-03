package com.thinking.machines.hr.pl.model;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.image.*;

import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.io.*;
import java.math.*;
import java.text.*;
public class TestReportModel extends AbstractTableModel
{
    private java.util.List<PatientEntry> patientEntryList=new ArrayList<>();
    private String columnNames[]=new String[11];
 private ImageIcon editIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/edit.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));    
   private ImageIcon printerIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/printer.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));    
    private ImageIcon whatsappIcon=new ImageIcon(new ImageIcon(this.getClass().getResource("/icons/whatsapp.png")).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH));
    private DoctorMasterManager doctorMasterManager;
    private PatientEntryManager patientEntryManager;
    private SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");
    public TestReportModel(java.util.Date fromDate,java.util.Date toDate) throws BLException
    {
      patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
      doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
fetchDataInTable(fromDate,toDate,"Both");
        columnNames[0]="Date";
        columnNames[1]="Lab No.";
        columnNames[2]="Patient Name";
        columnNames[3]="Doctor Name";
        columnNames[4]="Mobile";
        columnNames[5]=" Net Bal.";
        columnNames[6]=" Advance";
        columnNames[7]=" Due Amt.";
        columnNames[8]="";
        columnNames[9]="";
        columnNames[10]="";
  }
  public void fetchDataInTable(java.util.Date fromDate,java.util.Date toDate,String mode) throws BLException
  {
    patientEntryList.clear();
      patientEntryList=patientEntryManager.DSGetByDateRange(fromDate,toDate,mode);
      fireTableDataChanged();
  }
  public int getRowCount()
  {
    return this.patientEntryList.size();
  }
  public int getColumnCount()
  {
    return columnNames.length;
  }
  public String getColumnName(int columnIndex)
  {
    return this.columnNames[columnIndex];
  }
  public Class getColumnClass(int columnIndex)
  {
    if(columnIndex==0) return String.class;
    if(columnIndex==1) return String.class;
    if(columnIndex==2 || columnIndex==3 || columnIndex==4) return String.class;
    if(columnIndex==5 || columnIndex==6 || columnIndex==7) return BigDecimal.class;
    if(columnIndex==8 || columnIndex==9 || columnIndex==10) return Icon.class;
    return null;
   }

   public Object getValueAt(int rowIndex,int columnIndex)
   {

    if(columnIndex==0) return  simpleDateFormat.format(patientEntryList.get(rowIndex).getCollectionDate());
    
    if(columnIndex==1) return String.valueOf(patientEntryList.get(rowIndex).getLabNo());
    if(columnIndex==2)
     {
      String patientName= patientEntryList.get(rowIndex).getPatientName();
      patientName=patientName+"  |  "+String.valueOf(patientEntryList.get(rowIndex).getAge())+"  |  "+(patientEntryList.get(rowIndex).getGender()).getDbValue();
      return patientName;
     }
     try
     {
     if(columnIndex==3) return (doctorMasterManager.DSGetByDoctorId((patientEntryList.get(rowIndex)).getDoctorId())).getDoctorName();
     }catch(BLException blException)
     {
      blException.printStackTrace();
     }
     if(columnIndex==4)return patientEntryList.get(rowIndex).getMobile();
    if(columnIndex==5) return patientEntryList.get(rowIndex).getNetPayable();
    if(columnIndex==6) return patientEntryList.get(rowIndex).getAdvance();
    if(columnIndex==7) return patientEntryList.get(rowIndex).getNetBalance();
if(columnIndex==8) return  editIcon;
if(columnIndex==9) return  printerIcon;
return whatsappIcon;
 }
public boolean isCellEditable(int rowIndex, int ColumnIndex)
{
  return false;
}
public PatientEntry getPatientAt(int rowIndex)throws BLException
{
  Iterator<PatientEntry> iterator= patientEntryList.iterator();
  PatientEntry patientEntry=null;
  int index=0;
  while(iterator.hasNext())
  {
    patientEntry=iterator.next();
    if(index==rowIndex) return patientEntry;
    index++;
  }
  BLException blException=new BLException();
  blException.setGenericException("Invalid row Index :"+rowIndex);
  throw blException;
}

 }