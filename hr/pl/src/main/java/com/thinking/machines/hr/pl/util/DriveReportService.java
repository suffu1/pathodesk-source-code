package com.thinking.machines.hr.pl.util; 
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.dl.dao.*;
import com.google.api.client.http.FileContent;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.api.services.drive.model.Permission;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import com.itextpdf.barcodes.BarcodeQRCode;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.element.Image;

public class DriveReportService {

    // Direct memory se iText Image generate karega (No disk locking)
    public static Image generateQRCodeImage(String driveLink) {
        if (driveLink == null || driveLink.isEmpty()) return null;
        try {
            BarcodeQRCode qrCode = new BarcodeQRCode(driveLink);
            java.awt.Image awtImage = qrCode.createAwtImage(Color.BLACK, Color.WHITE);

            BufferedImage bufferedImage = new BufferedImage(300, 300, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = bufferedImage.createGraphics();

            g.setColor(Color.WHITE);
            g.fillRect(0, 0, 300, 300);
            g.drawImage(awtImage, 0, 0, 300, 300, null);
            g.dispose();

            // Disk par save karne ki jagah Byte Stream use karein
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(bufferedImage, "png", baos);
            
            return new Image(ImageDataFactory.create(baos.toByteArray())).scaleToFit(40f, 40f);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String createPlaceholderAndGetLink(java.io.File pdfFile)throws BLException {
        try {
            Drive driveService = GoogleDriveManager.getDriveService();
            File fileMetaData = new File();
            fileMetaData.setName(pdfFile.getName());
            fileMetaData.setMimeType("application/pdf");

            File uploadedFile = driveService.files().create(fileMetaData)
                    .setFields("id, webViewLink")
                    .execute();

            Permission permission = new Permission().setType("anyone").setRole("reader");
            driveService.permissions().create(uploadedFile.getId(), permission).execute();

            return uploadedFile.getWebViewLink(); 
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void updateFileContent(String driveLink, java.io.File pdfFile) {
        try {
            if (driveLink == null || driveLink.isEmpty()) return;

            String fileId = driveLink.substring(driveLink.indexOf("/d/") + 3);
            if (fileId.contains("/")) {
                fileId = fileId.substring(0, fileId.indexOf("/"));
            }

            // File release hone ke liye 150ms delay
            Thread.sleep(150);

            Drive driveService = GoogleDriveManager.getDriveService();
            FileContent mediaContent = new FileContent("application/pdf", pdfFile);

            driveService.files().update(fileId, null, mediaContent).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }    

    public static void deleteExpiredReports() {
        try {
            Drive driveService = GoogleDriveManager.getDriveService();
            String fourDaysAgoTimestamp = Instant.now().minus(10, ChronoUnit.DAYS).toString();
            String query = "mimeType = 'application/pdf' and createdTime < '" + fourDaysAgoTimestamp + "' and trashed = false";

            FileList result = driveService.files().list()
                    .setQ(query)
                    .setFields("files(id, name, createdTime)")
                    .execute();

            List<File> expiredFiles = result.getFiles();
            if (expiredFiles != null && !expiredFiles.isEmpty()) {
                for (File file : expiredFiles) {
                    driveService.files().delete(file.getId()).execute();
                }
            }
        } catch (Exception e) {
            System.err.println("Error deleting expired reports: " + e.getMessage());
        }
    }
}