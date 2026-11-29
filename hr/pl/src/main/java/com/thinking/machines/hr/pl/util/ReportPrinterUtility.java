package com.thinking.machines.hr.pl.util;
import java.awt.Toolkit;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.io.image.*;
import com.itextpdf.kernel.font.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.io.font.constants.*;
import com.itextpdf.layout.borders.*;
import com.itextpdf.layout.property.*;
import com.itextpdf.kernel.colors.*;
import com.itextpdf.io.font.*;
import com.itextpdf.kernel.pdf.canvas.*;
import com.itextpdf.kernel.events.*;
import java.text.*;

import com.thinking.machines.hr.bl.exceptions.*;
import java.util.*;
import java.io.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.awt.Desktop;
import com.thinking.machines.hr.pl.ui.*;
import com.thinking.machines.hr.pl.model.*;
import java.math.*;
import java.text.*;

public class ReportPrinterUtility
{            

// FIX 1: Main Header Event Handler for Page 2 onwards
// Header aur Footer dono images ko handle karne ke liye Event Handler




// 1. Har page ke top par Header image draw karne ke liye
private static class HeaderEventHandler implements com.itextpdf.kernel.events.IEventHandler {
    @Override
    public void handleEvent(com.itextpdf.kernel.events.Event event) {
        PdfDocumentEvent docEvent = (PdfDocumentEvent) event;
        PdfPage page = docEvent.getPage();
        PdfDocument pdfDoc = docEvent.getDocument();

        try {
            PdfCanvas pdfCanvas = new PdfCanvas(page.newContentStreamAfter(), page.getResources(), pdfDoc);
            com.itextpdf.kernel.geom.Rectangle pageSize = page.getPageSize();

            float headerHeight = 100f; 
            float topY = pageSize.getTop() - headerHeight;

            Canvas headerCanvas = new Canvas(pdfCanvas, pdfDoc, new com.itextpdf.kernel.geom.Rectangle(0, topY, pageSize.getWidth(), headerHeight));
            Image headerImg = new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/header.png")));
            headerImg.scaleAbsolute(pageSize.getWidth(), headerHeight);
            headerCanvas.add(headerImg);
            headerCanvas.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

// 2. Har page ke bottom par Footer image aur text draw karne ke liye
private static class FooterEventHandler implements com.itextpdf.kernel.events.IEventHandler {
    private int totalPages;
    private String mobile;

    public FooterEventHandler(int totalPages, String mobile) {
        this.totalPages = totalPages;
        this.mobile = mobile;
    }

    @Override
    public void handleEvent(com.itextpdf.kernel.events.Event event) {
        PdfDocumentEvent docEvent = (PdfDocumentEvent) event;
        PdfPage page = docEvent.getPage();
        PdfDocument pdfDoc = docEvent.getDocument();
        int pageNum = pdfDoc.getPageNumber(page);

        try {
            PdfCanvas pdfCanvas = new PdfCanvas(page.newContentStreamAfter(), page.getResources(), pdfDoc);
            com.itextpdf.kernel.geom.Rectangle pageSize = page.getPageSize();

            float footerHeight = 35f; 

            // Footer Image
// Footer Image Canvas (Height = 35f)
Canvas footerCanvas = new Canvas(pdfCanvas, pdfDoc, new com.itextpdf.kernel.geom.Rectangle(0, 0, pageSize.getWidth(), 35f));
Image footerImg = new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/footer.png")));
footerImg.scaleAbsolute(pageSize.getWidth(), 35f);
footerCanvas.add(footerImg);
footerCanvas.close();

// Text Canvas - Ise footer ke just upar (Y = 36f) ya footer ke andar properly set karo
Canvas textCanvas = new Canvas(pdfCanvas, pdfDoc, new com.itextpdf.kernel.geom.Rectangle(12, 36f, pageSize.getWidth() - 24, 20f));
            
            Table footerTextTable = new Table(new float[]{1f, 1f});
            footerTextTable.useAllAvailableWidth();
Paragraph pageNoPara = new Paragraph("Page " + pageNum)
        .setFontSize(9f)
        .setTextAlignment(TextAlignment.LEFT)
        .setFontColor(new DeviceRgb(70, 70, 70));

            Paragraph labTechPara = new Paragraph("Lab Technician")
                    .setFontSize(10f)
                    .setBold()
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setFontColor(new DeviceRgb(30, 30, 70));

            Cell cell1 = new Cell().add(pageNoPara).setBorder(Border.NO_BORDER).setVerticalAlignment(VerticalAlignment.MIDDLE);
            Cell cell2 = new Cell().add(labTechPara).setBorder(Border.NO_BORDER).setVerticalAlignment(VerticalAlignment.MIDDLE);

            footerTextTable.addCell(cell1);
            footerTextTable.addCell(cell2);

            textCanvas.add(footerTextTable);
            textCanvas.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}


public static void   generateAndPrintReport(int labNo,java.util.List<PrintTestName> testNameList,boolean isPrintDirectly,boolean isHeader,boolean generateQR,PrintOptionsDialog printOptionsDialog) throws BLException
{
  BLException blException=new BLException();
java.util.Map<Integer,PrintTestName> testMasterMapToPrint=new HashMap<>();
LabProfileManager labProfileManager=LabProfileManagerImpl.getLabProfileManager();
LabProfile labProfile=labProfileManager.getProfile();
String labName=labProfile.getLabName().toUpperCase();
String address=labProfile.getAddress()+", "+labProfile.getCity()+", "+labProfile.getState();
String mobile=labProfile.getMobile1();
if(labProfile.getMobile2().length()!=0) mobile=mobile+","+labProfile.getMobile2();
String email=labProfile.getEmail();
String labNameP1=null;
String labNameP2=null;

int firstSpaceIndex=labName.indexOf(" ");
if(firstSpaceIndex!=-1)
{
  labNameP1=labName.substring(0,firstSpaceIndex);
  labNameP2=labName.substring(firstSpaceIndex);
}
else
{
  labNameP1=labName;
  labNameP2="";
}

PatientEntryManager patientEntryManager=PatientEntryManagerImpl.getPatientEntryManager();
PatientEntry patientEntry=patientEntryManager.DSGetByLabNo(labNo);
String patientName=patientEntry.getTitle()+". "+patientEntry.getPatientName().toUpperCase();
int actualAge=patientEntry.getAge();
String ageType=String.valueOf(patientEntry.getAgeType());
String gender=String.valueOf(patientEntry.getGender());
DoctorMasterManager doctorMasterManager=DoctorMasterManagerImpl.getDoctorMasterManager();
String refBy=(doctorMasterManager.DSGetByDoctorId(patientEntry.getDoctorId())).getDoctorName();

SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");
String registeredOnDateString=simpleDateFormat.format(patientEntry.getReceivedDate());
String collectedOnDateString=simpleDateFormat.format(patientEntry.getCollectionDate());
String reportedOnDateString="dd/MM/yyyy";
if(patientEntry.getReportingDate()!=null)  reportedOnDateString=simpleDateFormat.format(patientEntry.getReportingDate());
BigDecimal minRange=null;
BigDecimal maxRange=null;
boolean isHigh=false;
boolean isLow=false;
boolean isAbnormal=false;
  for(PrintTestName printTestName : testNameList)
  {
if(printTestName.getIsPrint())
{
  printTestName.setTestParametersList(null);
  testMasterMapToPrint.put(printTestName.getTestMaster().getTestId(),printTestName);
}
  }
ParameterNormalRangesManager parameterNormalRangesManager=ParameterNormalRangesManagerImpl.getParameterNormalRangesManager();
   patientEntry=patientEntryManager.DSGetByLabNo(labNo);
  TestParametersManager testParametersManager=TestParametersManagerImpl.getTestParametersManager();
PatientTestResultsManager patientTestResultsManager=PatientTestResultsManagerImpl.getPatientTestResultsManager();
java.util.List<PatientTestResults> patientTestResultsList=patientTestResultsManager.DSGetByLabNo(labNo);
java.util.Map<Integer,PatientTestResults> patientTestResultsMap=new HashMap<>();
java.util.List<TestParameters> testParametersList=null;
TestParameters testParameters=null;

 for(PatientTestResults patientTestResults: patientTestResultsList)
 {
 if(testMasterMapToPrint.containsKey(patientTestResults.getTestId()))
 {
     testParametersList=testMasterMapToPrint.get(patientTestResults.getTestId()).getTestParametersList();
testParameters=testParametersManager.getByParamId(patientTestResults.getParamId());
     if(testParametersList==null)
     {
      testParametersList=new ArrayList<>();
      testParametersList.add(testParameters);
    testMasterMapToPrint.get(patientTestResults.getTestId()).setTestParametersList(testParametersList);
     }
     else
 {
  testParametersList.add(testParameters);

 }
 patientTestResultsMap.put(testParameters.getParamId(),patientTestResults);
  }
}



    Image reportLogo=new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/reportLogo.png"))).scaleToFit(55f,55f);    
    Image trustLogo=new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/trusted.png"))).scaleToFit(17.5f,17.5f);
    Image phoneLogo=new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/phone.png"))).scaleToFit(10f,10f);
    Image mailLogo=new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/mail.png"))).scaleToFit(10f,10f);                      
    Image emptyBarCode=new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/emptyBarCode.png"))).scaleToFit(40f,40f);                      
    Image header=new Image(ImageDataFactory.create(ReportPrinterUtility.class.getResource("/icons/header.png"))).scaleToFit(700f,100f);
    Image qrCodeLogo=null;         
    try
    {

Paragraph logoPara=new Paragraph();
logoPara.add(reportLogo);
 logoPara.setMarginBottom(0f);


// FIX 1: Hardcoded C Drive path hata kar relative path kar diya hai
 PdfFont extraBoldFont=PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
Paragraph mainLabNamePara=new Paragraph();
mainLabNamePara.add("PRINCE");
mainLabNamePara.setFontColor(new DeviceRgb(30, 30, 70));

Paragraph labNamePara=new Paragraph();
labNamePara.add(new Text(labNameP1).setFontColor(new DeviceRgb(30, 30, 70)));
labNamePara.add(new Text(labNameP2).setFontColor(new DeviceRgb(0,130,0)));  
labNamePara.setMarginLeft(9f);
labNamePara.setMarginBottom(0f);
labNamePara.setFont(extraBoldFont);
if(labName.length()>20 && labName.length()<24)
{
  labNamePara.setFontSize(18f);
}
else
{
  labNamePara.setFontSize(22f);
}

Paragraph trustLogoPara=new Paragraph();
 trustLogoPara.add(trustLogo);
 trustLogoPara.setMarginTop(0f);
 trustLogoPara.setFontSize(13f);
Paragraph tagLinePara=new Paragraph();
tagLinePara.add("Precision | Trust | Speed");
tagLinePara.setFontSize(14f);
tagLinePara.setMarginLeft(8f);
tagLinePara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
tagLinePara.setMarginTop(0f);
tagLinePara.setFontColor(new DeviceRgb(30, 30, 70));

float tagLineTableColumnWidths[]={1.5f,10f};
Table tagLineTable=new Table(UnitValue.createPercentArray(tagLineTableColumnWidths));
tagLineTable.setMarginTop(-4f);

Paragraph mobileNoPara=new Paragraph();
mobileNoPara.add(mobile);
mobileNoPara.setMarginLeft(7f);
mobileNoPara.setFontColor(new DeviceRgb(70,70,70));
mobileNoPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
mobileNoPara.setFontSize(10f);
Paragraph mailPara=new Paragraph();
mailPara.add(email);
mailPara.setFontSize(10f);
mailPara.setMarginLeft(7f);
mailPara.setFontColor(new DeviceRgb(70,70,70));
mailPara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA));
Paragraph phoneLogoPara=new Paragraph();
phoneLogoPara.add(phoneLogo);
phoneLogoPara.add(mobileNoPara);
phoneLogoPara.setHorizontalAlignment(HorizontalAlignment.CENTER);
phoneLogoPara.setMarginTop(3f);
Paragraph imageLogoPara=new Paragraph();
imageLogoPara.setVerticalAlignment(VerticalAlignment.MIDDLE);
imageLogoPara.add(mailLogo);
imageLogoPara.add(mailPara);

Paragraph addressPara=new Paragraph();
addressPara.add(address.toUpperCase());
addressPara.setFontSize(9f);
addressPara.setMarginLeft(9f);
addressPara.setPaddingTop(0f);
addressPara.setMarginTop(0f);
addressPara.setFontColor(new DeviceRgb(70,70,70));
float headerTableColumnWidths[]={6.5f, 30.5f ,17.5f};

Table  headerTable=new Table(UnitValue.createPercentArray(headerTableColumnWidths));
headerTable.setFixedLayout();
headerTable.setMarginTop(12f);
headerTable.useAllAvailableWidth();

Table greenStrip=new Table(1);
greenStrip.useAllAvailableWidth();
greenStrip.setMarginTop(1f);
 
Paragraph headerPara=new Paragraph();
headerPara.add(header);
Paragraph websitePara=new Paragraph("www.pathodesk.com").setFontColor(ColorConstants.WHITE).setFontSize(8.2f);

Text patientNameText=new Text(patientName);

float patientDetailsTableColumnWidths[]={1.8f,0.65f,0.32f,2.32f,2.25f};
Table patientDetailsTable=new Table(UnitValue.createPercentArray(patientDetailsTableColumnWidths));
patientDetailsTable.useAllAvailableWidth();
Paragraph patientNamePara=new Paragraph(patientNameText);
patientNamePara.setFontSize(12.5f);
patientNamePara.setMarginTop(4f);
patientNamePara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));

Text ageLabel=new Text("Age : ");
Text age=new Text(String.valueOf(actualAge));
Paragraph agePara=new Paragraph();
agePara.add(ageLabel);
agePara.add(age);
agePara.setFontSize(10.5f);
agePara.setFontColor(ColorConstants.DARK_GRAY);

Text sexLabel=new Text("Sex : ");
Text sexType=new Text(gender);
Paragraph sexPara=new Paragraph();
sexPara.add(sexLabel);
sexPara.add(sexType);
sexPara.setFontSize(10.5f);
sexPara.setFontColor(ColorConstants.DARK_GRAY);

Text labNoLabel=new Text("Lab No : ");
Text labNoText=new Text(String.valueOf(labNo));
Paragraph labNoPara=new Paragraph();
labNoPara.setFontSize(10.5f);
labNoPara.add(labNoLabel);
labNoPara.add(labNoText);
labNoPara.setFontColor(ColorConstants.DARK_GRAY);

Paragraph qrCodePara=new Paragraph();
qrCodePara.add(qrCodeLogo);

Paragraph sampleCollectedAtText=new Paragraph("Sample Collected At :").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);
Paragraph labPremisesPara=new Paragraph("Lab Premises").setFontColor(ColorConstants.DARK_GRAY).setFontSize(10.5f);

Paragraph sampleCollectedAtPara=new Paragraph();
sampleCollectedAtPara.add(sampleCollectedAtText);
Paragraph refByLabel=new Paragraph("Ref. By: ").setFontColor(ColorConstants.DARK_GRAY).setFontSize(10.5f);;

Paragraph drNamePara=new  Paragraph(refBy).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
Paragraph refByPara=new Paragraph();
refByPara.setMarginTop(4f);
refByPara.add(refByLabel);
refByPara.setFontSize(10.5f);
refByPara.add(drNamePara);


Paragraph collectedOnText=new Paragraph("Collected On : ").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);;
Paragraph collectedDateText=new Paragraph(collectedOnDateString).setFontColor(ColorConstants.DARK_GRAY).setFontSize(10.5f);

Paragraph collectedOnPara=new Paragraph();
collectedOnPara.add(collectedOnText);
collectedOnPara.add(collectedDateText);



Paragraph registeredOnText=new Paragraph("Registered On : ").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);
Paragraph registeredDateText=new Paragraph(registeredOnDateString).setFontColor(ColorConstants.DARK_GRAY).setFontSize(10.5f);

Paragraph registeredOnPara=new Paragraph();
registeredOnPara.add(registeredOnText);
registeredOnPara.add(registeredDateText);



Paragraph reportedOnText=new Paragraph("Reported On : ").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);
Paragraph reportedOnDateText=new Paragraph(reportedOnDateString).setFontColor(ColorConstants.DARK_GRAY).setFontSize(10.5f);

Paragraph reportedOnPara=new Paragraph();
reportedOnPara.add(reportedOnText);
reportedOnPara.add(reportedOnDateText);


float reportTableColumnWidths[]={2.5f,1.5f,0.8f,2.3f,1.5f};

Paragraph sampleTypeLabel=new Paragraph("Primary Sample Type:").setFontSize(9.5f).setFontColor(new DeviceRgb(30,30,30));
Paragraph sampleTypePara=new Paragraph(patientEntry.getSampleType()).setFontSize(9.5f).setFontColor(new DeviceRgb(30,30,30)); 
Paragraph investigationPara=new Paragraph("Investigation").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);
Paragraph resultPara=new Paragraph("Result").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);
Paragraph referenceValuePara=new Paragraph("Reference Value").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD  )).setFontSize(11.5f);
Paragraph unitPara=new Paragraph("Unit").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(11.5f);


int totalNoOfPages=testMasterMapToPrint.size();

// FIX 2: Dynamic Folder Creation aur Relative Path
String userHome = System.getProperty("user.home");
File reportDir = new File(userHome + File.separator + "PathoDesk_Data" + File.separator + "Patient_Reports");
if (!reportDir.exists()) {
    reportDir.mkdirs();
}
File pdfFile = new File(reportDir, "patientReport" + labNo + patientEntry.getPatientName() + ".pdf");

WriterProperties properties = new WriterProperties();
properties.setFullCompressionMode(true);
properties.setCompressionLevel(9);

PdfWriter pdfWriter = new PdfWriter(pdfFile.getAbsolutePath(), properties);
PdfDocument pdfDocument = new PdfDocument(pdfWriter);

// 1. Google Drive Placeholder Link
String driveLink = DriveReportService.createPlaceholderAndGetLink(pdfFile);

// 2. Memory-based QR Code Image (Disk par file lock nahi banta)
qrCodeLogo = DriveReportService.generateQRCodeImage(driveLink);
if (qrCodeLogo == null) {
    qrCodeLogo = emptyBarCode;
}

Document doc = new Document(pdfDocument);
doc.setMargins(100f, 10f, 90f, 10f);
Cell cell=null;
if(isHeader)
{
  pdfDocument.addEventHandler(PdfDocumentEvent.START_PAGE, new HeaderEventHandler());
    pdfDocument.addEventHandler(PdfDocumentEvent.END_PAGE,new FooterEventHandler(totalNoOfPages,mobile));
  // Yahan apna naya page 2 wala handler laga diya
//  pdfDocument.addEventHandler(PdfDocumentEvent.START_PAGE, new MainHeaderEventHandler(labNameP1, labNameP2, mobile, email, address));
//   doc.setMargins(0f, 0f, 0f, 0f);
// header.setAutoScale(true);
// doc.setMargins(10f, 10f, 90f, 10f);
// doc.add(header);
}else
{
  doc.setMargins(117f, 10f, 90f, 10f);
}

TestMaster testMaster=null;


if(false)
{
 cell=new Cell().add(trustLogoPara);
cell.setBorder(Border.NO_BORDER);
cell.setVerticalAlignment(VerticalAlignment.MIDDLE);
cell.setPadding(0f);
cell.setPaddingLeft(7f);


tagLineTable.addCell(cell);
cell=new Cell();
cell.add(tagLinePara);

cell.setBorder(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.LEFT);
tagLineTable.addCell(cell);

 cell=new Cell();
   cell.setBorder(Border.NO_BORDER);
cell.add(logoPara);
cell.setVerticalAlignment(VerticalAlignment.MIDDLE);
cell.setTextAlignment(TextAlignment.CENTER);
headerTable.addCell(cell);

cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.add(labNamePara);
cell.setPaddingTop(0f);
cell.setMarginTop(0f);
cell.add(tagLineTable);
headerTable.addCell(cell);
cell=new Cell();
  cell.setBorder(Border.NO_BORDER);
cell.add(phoneLogoPara);
cell.setHorizontalAlignment(HorizontalAlignment.CENTER);

cell.add(imageLogoPara);
 cell.setBorder(Border.NO_BORDER);
headerTable.addCell(cell);
cell=new Cell();
cell.setBorder(Border.NO_BORDER);
headerTable.addCell(cell);
cell=new Cell(1,2);
 cell.setBorder(Border.NO_BORDER);
cell.add(addressPara);
cell.setVerticalAlignment(VerticalAlignment.TOP);
headerTable.addCell(cell);
doc.add(headerTable);



cell=new Cell().add(websitePara);
cell.setBackgroundColor(new DeviceRgb(0,130,0));
cell.setTextAlignment(TextAlignment.RIGHT);
cell.setBorder(Border.NO_BORDER);
cell.setPaddingRight(14.3f);
cell.setPaddingTop(3f);
cell.setPaddingBottom(3f);
 greenStrip.addCell(cell);
doc.add(greenStrip);

// FIX 3: Jaise hi page 1 ka header draw ho jaye, agle pages ke liye top margin 135f kar do
// Taaki test data aur naya header apas mein takraye nahi
doc.setMargins(135f, 10f, 90f, 10f);

}
cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.add(patientNamePara);
cell.setBorderBottom(Border.NO_BORDER);
cell.add(agePara);
cell.add(sexPara);
cell.add(labNoPara);
patientDetailsTable.addCell(cell);

Cell qrCodeCell=new Cell();
qrCodeCell.setBorder(Border.NO_BORDER);
qrCodeCell.setBorderRight(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
qrCodeCell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
qrCodeCell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
if(qrCodeLogo==null) qrCodeCell.add(new Paragraph(""));
else qrCodeCell.add(qrCodeLogo);
qrCodeCell.setBorderBottom(Border.NO_BORDER);
qrCodeCell.setVerticalAlignment(VerticalAlignment.MIDDLE);
qrCodeCell.setTextAlignment(TextAlignment.RIGHT);
patientDetailsTable.addCell(qrCodeCell);

cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.setBorderLeft(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(Border.NO_BORDER);
patientDetailsTable.addCell(cell);
cell=new Cell();

cell.setBorder(Border.NO_BORDER);
cell.setBorderRight(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(Border.NO_BORDER);
cell.add(sampleCollectedAtPara);
cell.add(labPremisesPara);
cell.add(refByPara);
patientDetailsTable.addCell(cell);

cell=new Cell();

cell.setBorder(Border.NO_BORDER);
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.add(registeredOnPara);
cell.add(collectedOnPara);
cell.add(reportedOnPara);
cell.setBorderBottom(Border.NO_BORDER);
cell.setTextAlignment(TextAlignment.RIGHT);
patientDetailsTable.addCell(cell);
doc.add(patientDetailsTable);

int i=0;
for(Map.Entry<Integer,PrintTestName> entry : testMasterMapToPrint.entrySet())
{
  i++;
  PrintTestName ptn=entry.getValue();
  testMaster=ptn.getTestMaster();
  testParametersList=ptn.getTestParametersList();



Table reportTable=new Table(UnitValue.createPercentArray(reportTableColumnWidths));
reportTable.useAllAvailableWidth();

Table testNameTable=new Table(1);
testNameTable.useAllAvailableWidth();
testNameTable.setKeepWithNext(true); // FIX 4: Test naam table ke saath hi rahega

Paragraph testNamePara=new Paragraph();
testNamePara.setPadding(4f);
testNamePara.setFontSize(15.5f);
testNamePara.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));


testNamePara.add(testMaster.getTestName().toUpperCase());//testMaster.getTestName().toUpperCase());
cell=new Cell();
cell.add(testNamePara);
cell.setTextAlignment(TextAlignment.CENTER);
cell.setBorder(Border.NO_BORDER);
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1F));
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));

testNameTable.addCell(cell);
doc.add(testNameTable);

// FIX 5: Alag Table banane ki jagah same table mein addHeaderCell kiya hai
cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.add(investigationPara);
reportTable.addHeaderCell(cell);

cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.add(resultPara);
reportTable.addHeaderCell(cell);

cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
reportTable.addHeaderCell(cell);

cell=new Cell();

cell.setBorder(Border.NO_BORDER);
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.add(referenceValuePara); 
reportTable.addHeaderCell(cell);

cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));
cell.add(unitPara);
reportTable.addHeaderCell(cell);


cell=new Cell();
cell.setBorder(Border.NO_BORDER);
cell.add(sampleTypeLabel);
reportTable.addCell(cell);

cell=new Cell(1,4);
cell.setBorder(Border.NO_BORDER);
cell.add(sampleTypePara);
reportTable.addCell(cell);


    java.util.List<ParameterNormalRanges> parameterNormalRangesList=null;
 ParameterNormalRanges range=null;
  for(TestParameters param :testParametersList){
String highLowFlag="";
DeviceRgb resultColor=new DeviceRgb(0,0,0);
isAbnormal=false;
PatientTestResults patientTestResults=patientTestResultsMap.get(param.getParamId());
    Paragraph normalRangePara = new Paragraph("N/A").setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f);
    
parameterNormalRangesList=parameterNormalRangesManager.DSGetByParamId(param.getParamId());
    if(param.getIsTitleBold()==false)
    {
    for(ParameterNormalRanges parameterNormalRanges: parameterNormalRangesList)
    {
      range=parameterNormalRanges;
      int rangeMaxAge=range.getMaxAge();
      

      if(actualAge<=rangeMaxAge && rangeMaxAge==18)
      {
        break;
      }
      else if(range.getGender()==patientEntry.getGender().getDbValue().charAt(0) || range.getGender()=='A')
      {
        break;
      }
    }
  
      if (range == null || range.getNormalRange() == null) {
    normalRangePara = new Paragraph("N/A").setFontColor(new DeviceRgb(30, 30, 30)).setFontSize(9.5f);
}else {
            normalRangePara=new Paragraph(range.getNormalRange()).setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f);


if(patientTestResults.getObservedValue()!=null && !patientTestResults.getObservedValue().trim().isEmpty() && range.getMinRange()!=null && range.getMaxRange()!=null)
{
  try
  {
    BigDecimal  observedValue=new BigDecimal(patientTestResults.getObservedValue().trim());
    if(observedValue.compareTo(range.getMaxRange())>0)
    {
      highLowFlag="High";
      resultColor=new DeviceRgb(255,0,0);
      isAbnormal=true;
    }
    else if(observedValue.compareTo(range.getMinRange())<0)
    {
      
      highLowFlag="Low";
      resultColor=new DeviceRgb(0,0,205);
      isAbnormal=true;
    }
  }catch(NumberFormatException nfe)
{
}catch(NullPointerException npe)
{
  System.out.println(npe.getMessage());
}
}
if(patientTestResults.getIsAbnormal()==true)
{
      resultColor=new DeviceRgb(255,0,0);
      isAbnormal=true;
}
}
    
    }else
  {
cell=new Cell(1,5);
    cell.setPadding(1.5f);
    cell.setBorder(Border.NO_BORDER);
    cell.add(new Paragraph(param.getParamName()).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontColor(new DeviceRgb(30,30,30)).setFontSize(12.8f));
 reportTable.addCell(cell);
continue;
  }

    cell=new Cell();
    cell.setPadding(1.1f);
    cell.setBorder(Border.NO_BORDER);
    cell.add(new Paragraph(param.getParamName()).setFontColor(new DeviceRgb(30,30,30)).setFontSize(10.2f));
    reportTable.addCell(cell);
    
    cell=new Cell();
    cell.setPadding(1.1f);
        cell.setBorder(Border.NO_BORDER);
        
        if(patientTestResults.getObservedValue()==null || patientTestResults.getObservedValue().length()==0)    cell.add(new Paragraph("N/A").setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f));
    else 
    {
    if(isAbnormal)
    {
      String observedValue=patientTestResults.getObservedValue().trim();
      Text text=new Text(observedValue);
      text.setUnderline();
     cell.add(new Paragraph(text).setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontColor(resultColor));
    }
    else  cell.add(new Paragraph(patientTestResults.getObservedValue().trim()).setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f));
    }
    reportTable.addCell(cell);
    
    cell=new Cell();
cell.setPadding(1.1f);
        cell.setBorder(Border.NO_BORDER);
    cell.add(new Paragraph(highLowFlag).setFontColor(resultColor).setFontSize(9.5f).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)));

    reportTable.addCell(cell);
    
    cell=new Cell();
    cell.setPadding(1.1f);
        cell.setBorder(Border.NO_BORDER);
    cell.add(normalRangePara);
    reportTable.addCell(cell);


    cell=new Cell();
    cell.setPadding(1.1f);
      cell.setBorder(Border.NO_BORDER);
      if(param.getUnit()==null)
      {
    cell.add(new Paragraph("N/A").setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f));
      }else
  {
    cell.add(new Paragraph(param.getUnit()).setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f));
  }

  reportTable.addCell(cell);

    
  }

String comment=testMaster.getComments();
if(comment!=null && comment.length()!=0)
{
cell=new Cell(1,5);
cell.add(new Paragraph("Note :").setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)).setFontSize(9.6f));
cell.setPaddingTop(10f);
cell.setBorder(Border.NO_BORDER);
reportTable.addCell(cell);
cell=new Cell(1,5);
cell.setBorder(Border.NO_BORDER);
cell.setBorderBottom(new SolidBorder(ColorConstants.LIGHT_GRAY,1f));

cell.add(new Paragraph(comment).setFontColor(new DeviceRgb(30,30,30)).setFontSize(9.5f).setMarginLeft(5f));
reportTable.addCell(cell);
}
   
doc.add(reportTable);
}

Table endTable = new Table(1);
endTable.useAllAvailableWidth();
endTable.setMarginTop(0f);
endTable.setMarginBottom(0f);

Paragraph endPara = new Paragraph("*******End of Report********")
        .setFontColor(new DeviceRgb(30,30,30))
        .setFontSize(7.5f)
        .setMargin(0f);

Cell endCell = new Cell().add(endPara);
endCell.setBorder(Border.NO_BORDER);
endCell.setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY, 0.5f));
endCell.setTextAlignment(TextAlignment.CENTER);
endCell.setPadding(1f);
endTable.addCell(endCell);

doc.add(endTable);
doc.close();

DriveReportService.updateFileContent(driveLink,pdfFile);
if(generateQR==false)
{
if(Desktop.isDesktopSupported())
{
  Desktop.getDesktop().open(pdfFile);
}
else
{
  blException.setGenericException("PDF File not found at: " +pdfFile.getAbsolutePath());
}
}else
{
// Purane code (qrCodeFile) ki jagah ye replace karein:
java.awt.Image qrCodeImageForDialog = null;

if (driveLink == null || driveLink.isEmpty()) {
    qrCodeImageForDialog = Toolkit.getDefaultToolkit().createImage(ReportPrinterUtility.class.getResource("/icons/barCodeError.png"));
} else {
    // Direct link se memory mein QR code Image banegi (File ki zaroorat nahi)
    com.itextpdf.barcodes.BarcodeQRCode qrCode = new com.itextpdf.barcodes.BarcodeQRCode(driveLink);
    qrCodeImageForDialog = qrCode.createAwtImage(java.awt.Color.BLACK, java.awt.Color.WHITE)
                                  .getScaledInstance(200, 200, java.awt.Image.SCALE_SMOOTH);
}

printOptionsDialog.setQrCode(qrCodeImageForDialog);}
    }catch(FileNotFoundException fileNotFoundException)
    {
 blException.setGenericException(fileNotFoundException.getMessage());
 blException.printStackTrace();
 throw blException;
    }catch(IOException ioException)
    {
      blException.setGenericException(ioException.getMessage());
      blException.printStackTrace();
 throw blException;
 
    }
}
public static void sendReportViaWhatsapp(int labNo, String patientName, String mobileNo) throws BLException {
    BLException blException = new BLException();
    if (mobileNo == null) {
        blException.setGenericException("Mobile no required");
        throw blException;
    }
    try {
        String userHome = System.getProperty("user.home");
        File reportDir = new File(userHome + File.separator + "PathoDesk_Data" + File.separator + "Patient_Reports");
        File pdfFile = new File(reportDir, "patientReport" + labNo + patientName + ".pdf"); 
        
        if (!pdfFile.exists()) {
            blException.setGenericException("Please click 'print report' to generate PDF before sending");
            throw blException;
        }

        String phoneWithCode = "91" + mobileNo.trim();
        String url = "https://web.whatsapp.com/send?phone=" + phoneWithCode;
            
        if (Desktop.isDesktopSupported()) {
            Desktop desktop = Desktop.getDesktop();
            if (desktop.isSupported(Desktop.Action.BROWSE)) {
                desktop.browse(new java.net.URI(url));
            }
            if (desktop.isSupported(Desktop.Action.OPEN)) {
                desktop.open(pdfFile.getParentFile());
            }
        }
    } catch (Exception exception) {
        blException.setGenericException("Problem while opening mobile No: " + exception.getMessage());
    }
}
}