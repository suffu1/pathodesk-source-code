package com.thinking.machines.hr.pl.util;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.io.image.*;
import com.itextpdf.kernel.font.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.io.font.constants.*;
import com.itextpdf.layout.borders.*;
import com.itextpdf.layout.property.*;
import com.itextpdf.kernel.colors.*;

import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;
import java.io.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.hr.pl.ui.*;
import com.thinking.machines.hr.pl.model.*;
import java.awt.*;
import java.math.*;
import java.text.*;
public class ReceiptPrinterUtility
{
    private static Cell setMarginCell(String text,PdfFont font,String position)
     {

        Paragraph p=new Paragraph(text).setFontSize(8f).setFont(font).setMargin(0f);
         
        if(position.equalsIgnoreCase("LEFT"))
        {
            p.setTextAlignment(TextAlignment.LEFT);
        }
        else if(position.equalsIgnoreCase("CENTER"))
          {
     p.setTextAlignment(TextAlignment.CENTER);
          }
          else if(position.equalsIgnoreCase("RIGHT"))
          {
    p.setTextAlignment(TextAlignment.RIGHT);
          }
          Cell cell=new Cell().add(p);
        cell.setPadding(0f);
        
        return cell;
    }

        private static Cell setMarginCell(String text,PdfFont font)
    {
        Paragraph p=new Paragraph(text).setFontSize(10f).setFont(font).setMargin(0f);
        
          Cell cell=new Cell().add(p);
        cell.setPadding(0f);
        
        return cell;
    }

    public static void generateAndPrintReceipt(PatientEntry patientEntry,java.util.List<PatientTestDetails> patientTestDetailsList) throws BLException
    {
        LabProfileManager labProfileManager=LabProfileManagerImpl.getLabProfileManager();
LabProfile labProfile=labProfileManager.getProfile();
String labName=labProfile.getLabName().toUpperCase();
String address=labProfile.getAddress();
String city=labProfile.getCity();
String mobile=labProfile.getMobile1();
String amountInWords="";
if(labProfile.getMobile2().length()!=0) mobile=mobile+","+labProfile.getMobile2();

        if(patientEntry==null) 
        {
            BLException blException=new BLException();
            blException.setGenericException("patientEntry is null");
            throw blException;
        }
        if(patientTestDetailsList==null) 
        {
            BLException blException=new BLException();
            blException.setGenericException("patientTestDetails List is null");
            throw blException;
        }
        String labNo=String.valueOf(patientEntry.getLabNo());
        String patientName=patientEntry.getPatientName();
        String age=String.valueOf(patientEntry.getAge());
        String ageType=patientEntry.getAgeType().getDbValue();
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");
        String date=simpleDateFormat.format(new Date());
        String gender=patientEntry.getGender().getDbValue();
    
   
        DoctorMasterManager doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
        String doctorName=(doctorMasterManager.DSGetByDoctorId(patientEntry.getDoctorId())).getDoctorName();

        String totalCost=String.valueOf(patientEntry.getTotalCost());
        String extraCharges=String.valueOf(patientEntry.getExtraCharges());
        String discountPercentage=String.valueOf(patientEntry.getDiscountPercentage());
        String discountRs=String.valueOf(patientEntry.getDiscountAmount());
        String netBalance=String.valueOf(patientEntry.getNetPayable());
        String advance=String.valueOf(patientEntry.getAdvance());
        String dueAmount=String.valueOf(patientEntry.getNetBalance());
                amountInWords=NumberToWordsConverter.convertDoubleToWords(patientEntry.getNetBalance());
        
    try
    {

    String tempDir=System.getProperty("java.io.tmpdir");
File pdfFile=new File(tempDir,"receipt.pdf");
PdfWriter pdfWriter=new PdfWriter(pdfFile);
PdfDocument pdfDocument=new PdfDocument(pdfWriter);
Document doc=new Document(pdfDocument);

//header paragraphs start's here
Paragraph slipLabelPara=new Paragraph();
slipLabelPara.add("RECEIPT SLIP");
slipLabelPara.setMargin(0f);
slipLabelPara.setFontColor(new DeviceRgb(70,70,70));
slipLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
slipLabelPara.setFontSize(10f);

Paragraph labNamePara=new Paragraph().setMargin(0f);
labNamePara.add(labName);
PdfFont labNameParaFont=PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
labNamePara.setFontColor(ColorConstants.RED);
labNamePara.setFont(labNameParaFont);
labNamePara.setFontSize(14);

Paragraph addressPara=new Paragraph();
addressPara.add(address+"\n"+city+"\n"+mobile);
addressPara.setFontSize(8);
addressPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
// addressPara.setFontColor(new DeviceRgb(70,70,70));

// Paragraph cityPara=new Paragraph();
// cityPara.add("MAHIDPUR");
// cityPara.setFontSize(10);
// cityPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
// cityPara.setFontColor(new DeviceRgb(70,70,70));

// Paragraph mobileNumberPara=new Paragraph();
// mobileNumberPara.add("99260461896");
// mobileNumberPara.setFontSize(10);
// mobileNumberPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
// mobileNumberPara.setFontColor(new DeviceRgb(70,70,70));

//header paragraphs end's here




//Patient Details Paragraph's start's  here

Paragraph patientNameLabelPara=new Paragraph();
patientNameLabelPara.add("Patient Name :");
patientNameLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
patientNameLabelPara.setFontSize(10);

Paragraph patientNamePara=new Paragraph();
patientNamePara.add(patientName);
patientNamePara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
patientNamePara.setFontSize(10);

Paragraph ageLabelPara=new Paragraph();
ageLabelPara.add("Age :");
ageLabelPara.setFontSize(10);

Paragraph agePara=new Paragraph();
agePara.add(age+" "+ageType);
agePara.setFontSize(10);

Paragraph doctorNameLabelPara=new Paragraph();
doctorNameLabelPara.add("Doctor Name :");
doctorNameLabelPara.setFontSize(10);

Paragraph doctorNamePara=new Paragraph();
doctorNamePara.add(doctorName);
doctorNamePara.setFontSize(10);

Paragraph genderLabelPara=new Paragraph();
genderLabelPara.setFontSize(10);
genderLabelPara.add("Gender :");

Paragraph genderPara=new Paragraph();
genderPara.setFontSize(10);
genderPara.add(gender);


    //right side details start's here
    Paragraph labNoLabelPara=new Paragraph();
    labNoLabelPara.add("Lab No. :");
    labNoLabelPara.setFontSize(10);
     
    Paragraph labNoPara=new Paragraph();
    labNoPara.add(labNo);
    labNoPara.setFontSize(10);

            
    Paragraph dateLabelPara=new Paragraph();
    dateLabelPara.add("Date :");
    dateLabelPara.setFontSize(10);

    Paragraph datePara=new Paragraph();
    datePara.add(date);
    datePara.setFontSize(10);
      //right side details end's here

//Patient Details Paragraph's end's  here

//billing Detials paragraph's start's here 


//billing Detials paragraph's end's here 

//table paragraph start's here
PdfFont tableColumnFonts=PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
Paragraph snoPara=new Paragraph().setMargin(0f).setPadding(0f);
snoPara.add("S.N.");
snoPara.setTextAlignment(TextAlignment.CENTER);
snoPara.setFont(tableColumnFonts);
snoPara.setFontSize(10);

Paragraph testGroupNamePara=new Paragraph().setMargin(0f).setPadding(0f);
testGroupNamePara.add("Test Group Name");
testGroupNamePara.setFont(tableColumnFonts);
testGroupNamePara.setFontSize(10);

Paragraph costPara=new Paragraph().setMargin(0f).setPadding(0f);
costPara.add("Cost");
costPara.setFont(tableColumnFonts);
costPara.setFontSize(10);
//table paragraph end's here


float topTableColumnWidths[]={1,5};
float patientDetailsTableColumnWidths[]={15f,30f,10f,35f};
float dataTableColumnWidths[]={5f,2f,71f,20f,2f};
float billingTableColumnWidths[]={14.29f,14.29f,14.29f,14.29f,14.29f,14.29f,14.29f};
float footerTableColumnWidth[]={50f,50f};
// float footerTableColumnWidths[]={};
//top table start's here
Paragraph emptyParagraph=new Paragraph("\u00A0").setFontSize(10f);

Table topTable=new Table(UnitValue.createPercentArray(dataTableColumnWidths));
topTable.useAllAvailableWidth();

Cell cell=new Cell(1,5);
cell.add(slipLabelPara);
cell.setPadding(0f);
cell.setBorderBottom(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.CENTER);
topTable.addCell(cell);

cell=new Cell(1,5);
cell.add(labNamePara);
cell.setPadding(0f);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.CENTER);
topTable.addCell(cell);

cell=new Cell(1,5);
cell.add(addressPara);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.CENTER);
topTable.addCell(cell);

doc.add(topTable);
//topTable end's here

//patientDetails table start's here
Table pdTable=new Table(UnitValue.createPercentArray(patientDetailsTableColumnWidths));
pdTable.useAllAvailableWidth();

cell=new Cell();
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(patientNameLabelPara);
pdTable.addCell(cell);

cell=new Cell();
cell.add(patientNamePara);
cell.setBorderLeft(Border.NO_BORDER);
// cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
pdTable.addCell(cell);


cell=new Cell();
cell.add(ageLabelPara);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(agePara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.add(genderLabelPara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
cell.add(genderPara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);

cell.add(labNoLabelPara);
pdTable.addCell(cell);

cell=new Cell();

cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
cell.add(labNoPara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.add(doctorNameLabelPara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
cell.add(doctorNamePara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.add(dateLabelPara);
pdTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
cell.add(datePara);
pdTable.addCell(cell);

doc.add(pdTable);

//patientDetails table end's here

Table dataTable=new Table(UnitValue.createPercentArray(dataTableColumnWidths));
dataTable.useAllAvailableWidth();
cell=new Cell();
cell.add(snoPara);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorderRight(Border.NO_BORDER);
dataTable.addCell(cell);


cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.add(testGroupNamePara);
dataTable.addCell(cell);

cell=new Cell();
cell.add(costPara);
cell.setBorderRight(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.RIGHT);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorderLeft(Border.NO_BORDER);
dataTable.addCell(cell);


TestMaster testMaster=null;
TestPackage testpackage=null;
boolean isPackage=false;
Paragraph snoColumn=null;
Paragraph testGroupNameColumn=null;
Paragraph costColumn=null;
int maxSize=15;
TestPackageManager testPackageManager=TestPackageManagerImpl.getTestPackageManager();
TestMasterManager testMasterManager=TestMasterManagerImpl.getTestMasterManager();
String testGroupName="";
String rate="";
int i=1;
for(PatientTestDetails patientTestDetails : patientTestDetailsList)
{
    String snoString=String.valueOf(i);


if(patientTestDetails.getTestType().getDbValue().equalsIgnoreCase("Package"))
{
isPackage=true;
}
cell=setMarginCell(snoString,PdfFontFactory.createFont(StandardFonts.HELVETICA));
cell.setTextAlignment(TextAlignment.CENTER);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorder(Border.NO_BORDER);
dataTable.addCell(cell);

if(isPackage)
{
    testGroupName=(testPackageManager.DSGetByCode(patientTestDetails.getTestId())).getTitle();
    isPackage=false;
}else
{
testGroupName=(testMasterManager.DSGetByTestId(patientTestDetails.getTestId())).getTestName();
}

cell=setMarginCell(testGroupName,PdfFontFactory.createFont(StandardFonts.HELVETICA));
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
dataTable.addCell(cell);

rate=String.valueOf(patientTestDetails.getRate());

cell=setMarginCell(rate,PdfFontFactory.createFont(StandardFonts.HELVETICA));
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.RIGHT);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
dataTable.addCell(cell);

i++;
}
while(i<=maxSize)
{ 
cell=new Cell();
cell.add(emptyParagraph);
cell.setTextAlignment(TextAlignment.CENTER);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorder(Border.NO_BORDER);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
dataTable.addCell(cell);

cell=new Cell();
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.add(emptyParagraph);
cell.setBorderRight(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.RIGHT);
dataTable.addCell(cell);

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorderBottom(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.setBorderLeft(Border.NO_BORDER);
dataTable.addCell(cell);

i++;
}

cell=new Cell();
cell.add(emptyParagraph);
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);

dataTable.addCell(cell);
cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(emptyParagraph);
dataTable.addCell(cell);

cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(emptyParagraph);
dataTable.addCell(cell);

cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(emptyParagraph);
dataTable.addCell(cell);


cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(emptyParagraph);
dataTable.addCell(cell);
doc.add(dataTable);

//Billing table start's here

Table billingTable=new Table(UnitValue.createPercentArray(billingTableColumnWidths));
billingTable.useAllAvailableWidth();

Paragraph totalCostLabelPara=new Paragraph("Total Cost");
totalCostLabelPara.setFontSize(10f);
totalCostLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
totalCostLabelPara.setTextAlignment(TextAlignment.CENTER);

cell=new Cell();cell.add(totalCostLabelPara);
billingTable.addCell(cell);

Paragraph extraAmtLabelPara=new Paragraph("Extra Charges");
extraAmtLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
extraAmtLabelPara.setTextAlignment(TextAlignment.CENTER);
extraAmtLabelPara.setFontSize(10f);
cell=new Cell();
cell.add(extraAmtLabelPara);
billingTable.addCell(cell);


Paragraph discountPerLabelPara=new Paragraph("Discount (%)");
discountPerLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
discountPerLabelPara.setTextAlignment(TextAlignment.CENTER);
discountPerLabelPara.setFontSize(10f);
cell=new Cell();
cell.add(discountPerLabelPara);
billingTable.addCell(cell);

Paragraph discountRsLabelPara=new Paragraph("Discount (Rs)");
discountRsLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
discountRsLabelPara.setTextAlignment(TextAlignment.CENTER);
discountRsLabelPara.setFontSize(10f);
cell=new Cell();
cell.add(discountRsLabelPara);
billingTable.addCell(cell);


Paragraph netBalanceLabelPara=new Paragraph("Net Balance");
netBalanceLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
netBalanceLabelPara.setTextAlignment(TextAlignment.CENTER);
netBalanceLabelPara.setFontSize(10f);
cell=new Cell();
cell.add(netBalanceLabelPara);
billingTable.addCell(cell);


Paragraph advanceLabelPara=new Paragraph("Advance");
advanceLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
advanceLabelPara.setTextAlignment(TextAlignment.CENTER);
advanceLabelPara.setFontSize(10f);
cell=new Cell();
cell.add(advanceLabelPara);
billingTable.addCell(cell);

Paragraph dueAmountLabelPara=new Paragraph("Due Amount");
dueAmountLabelPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
dueAmountLabelPara.setTextAlignment(TextAlignment.CENTER);
dueAmountLabelPara.setFontSize(10f);
cell=new Cell();
cell.add(dueAmountLabelPara);
billingTable.addCell(cell);


Paragraph totalCostPara=new Paragraph(totalCost).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
totalCostPara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(totalCostPara);
billingTable.addCell(cell);


Paragraph extraChargesPara=new Paragraph(extraCharges).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
extraChargesPara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(extraChargesPara);
billingTable.addCell(cell);

Paragraph discountPerPara=new Paragraph(discountPercentage).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
discountPerPara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(discountPerPara);
billingTable.addCell(cell);

Paragraph discountRsPara=new Paragraph(discountRs).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
discountRsPara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(discountRsPara);
billingTable.addCell(cell);

Paragraph netBalancePara=new Paragraph(netBalance).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
netBalancePara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(netBalancePara);
billingTable.addCell(cell);

Paragraph advancePara=new Paragraph(advance).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
advancePara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(advancePara);
billingTable.addCell(cell);

Paragraph dueAmountPara=new Paragraph(dueAmount).setMargin(1f).setPadding(2f).setFontSize(12f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
dueAmountPara.setTextAlignment(TextAlignment.CENTER);
cell=new Cell();
cell.add(dueAmountPara);
billingTable.addCell(cell);

doc.add(billingTable);


//Billing table end's here


//footer table start's here

Table footerTable=new Table(UnitValue.createPercentArray(footerTableColumnWidth));
footerTable.useAllAvailableWidth();

Paragraph amountInWordLabelPara=new Paragraph("Amount In Words").setTextAlignment(TextAlignment.LEFT).setMargin(0f).setPadding(2f).setFontSize(10f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)); 
cell=new Cell();
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(amountInWordLabelPara);
footerTable.addCell(cell);

Paragraph issuedByLabelPara=new Paragraph("Issued By: "+labName).setTextAlignment(TextAlignment.RIGHT).setMargin(0f).setPadding(2f).setFontSize(10f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)); 
cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(issuedByLabelPara);
footerTable.addCell(cell);


Paragraph amountInWordPara=new Paragraph(amountInWords).setTextAlignment(TextAlignment.LEFT).setMargin(0f).setPadding(2f).setFontSize(10f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA)); 
cell=new Cell();
cell.setBorderRight(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.add(amountInWordPara);
footerTable.addCell(cell);



Paragraph signedLabelPara=new Paragraph("[System Generated Receipt]").setTextAlignment(TextAlignment.RIGHT).setMargin(0f).setPadding(2f).setFontSize(10f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA)); 
cell=new Cell();
cell.setBorderLeft(Border.NO_BORDER);
cell.setBorderTop(Border.NO_BORDER);
cell.add(signedLabelPara);
footerTable.addCell(cell);
doc.add(footerTable);
//footer table end's here

if(pdfFile.exists())
{
    if(Desktop.isDesktopSupported())
    {
        Desktop.getDesktop().open(pdfFile);
    }else
    {
        System.out.println("Desktop feature is not suppored on this computer");
    }
}
doc.close();

    }catch(Exception exception)
    {
        BLException blException=new BLException();
        blException.setGenericException(exception.getMessage());
        throw blException;
    }
    }

}