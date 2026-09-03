package com.thinking.machines.hr.pl.util;

import com.itextpdf.kernel.events.IEventHandler;
import com.itextpdf.kernel.events.PdfDocumentEvent;
import com.itextpdf.kernel.events.Event;
import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.layout.Canvas;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;

public class FooterEventHandler implements IEventHandler {
    
    private int totalTests;
    private String mobileNumber;

    public FooterEventHandler(int totalTests, String mobileNumber) {
        this.totalTests = totalTests;
        this.mobileNumber = mobileNumber;
    }

    @Override
    public void handleEvent(Event currentEvent) {
        PdfDocumentEvent docEvent = (PdfDocumentEvent) currentEvent;
        PdfDocument pdfDoc = docEvent.getDocument();
        PdfPage page = docEvent.getPage();
        Rectangle pageSize = page.getPageSize();

        PdfCanvas pdfCanvas = new PdfCanvas(page.newContentStreamBefore(), page.getResources(), pdfDoc);
        Canvas canvas = new Canvas(pdfCanvas, pdfDoc, pageSize);

        // Header mein doc.setMargins(10f,...) tha, isliye hum bhi 10f ki gap chhodenge
        float marginGap = 10f; 
        float stripY = 10f;
        float stripHeight = 18f; // Patli aur sleek strip
        float stripWidth = pageSize.getWidth() - (marginGap * 2);

        // ---------------------------------------------------------
        // DESIGN: THE BOTTOM BLUE STRIP (Aligned with Header)
        // ---------------------------------------------------------
        pdfCanvas.saveState();
        DeviceRgb themeBlue = new DeviceRgb(0,130,0);
        pdfCanvas.setFillColor(themeBlue);
        // X=10, Y=10, Width=PageWidth-20 -> Perfect Alignment!
        pdfCanvas.rectangle(marginGap, stripY, stripWidth, stripHeight);
        pdfCanvas.fill();
pdfCanvas.restoreState();
        // ---------------------------------------------------------
        // TEXTS INSIDE BLUE STRIP 
        // ---------------------------------------------------------
        float textYOffset = stripY + 4.5f; // Strip ke andar center align

        // Left: Home Collection
        Paragraph homeCollection = new Paragraph("Home Collection Available")
                .setFontSize(8.5f).setBold().setFontColor(ColorConstants.WHITE);
        canvas.showTextAligned(homeCollection, marginGap + 10f, textYOffset, TextAlignment.LEFT);

        // Right: Mobile Number (14.3f padding jaisa header me tha, wesa hi alignment)
        Paragraph mobilePara = new Paragraph("Mob: " + mobileNumber)
                .setFontSize(8.5f).setBold().setFontColor(ColorConstants.WHITE);
        canvas.showTextAligned(mobilePara, pageSize.getWidth() - (marginGap + 14.3f), textYOffset, TextAlignment.RIGHT);


        // ---------------------------------------------------------
        // PAGE NUMBER (Drlogy Style - Right side, Just Above Strip)
        // ---------------------------------------------------------
        int pageNumber = pdfDoc.getPageNumber(page);
        Paragraph pageNoPara = new Paragraph("Page " + pageNumber + " of " + totalTests)
                .setFontSize(7.5f)
                .setFontColor(ColorConstants.DARK_GRAY);
        // Strip ke thoda upar (stripY + stripHeight + 5f)
        canvas.showTextAligned(pageNoPara, pageSize.getWidth() - marginGap, stripY + stripHeight + 5f, TextAlignment.RIGHT);


        // ---------------------------------------------------------
        // THE DISCLAIMER
        // ---------------------------------------------------------
        String disclaimerText = "All tests have technical limitations, Collaborative clinic pathological interpretation is essential. In case of any disparity, test may be repeated immediately. NOT VALID FOR MEDICO LEGAL PURPOSE";
        Paragraph disclaimerPara = new Paragraph(disclaimerText)
                .setFontSize(7.5f)
                .setItalic()
                .setFontColor(ColorConstants.DARK_GRAY)
                .setTextAlignment(TextAlignment.CENTER);
        
        // Y = 48 (Strip aur Page number ke safely upar)
        disclaimerPara.setFixedPosition(30, 48f, pageSize.getWidth() - 60);
        canvas.add(disclaimerPara);


        // ---------------------------------------------------------
        // LAB TECHNICIAN SIGNATURE
        // ---------------------------------------------------------
        Paragraph techSign = new Paragraph("Lab Technician")
                .setFontSize(10f)
                .setBold();
        // Signature thoda aur upar draw kiya taaki overlap na ho
        canvas.showTextAligned(techSign, pageSize.getWidth() - 30, 85f, TextAlignment.RIGHT);
        canvas.close();
    }
}