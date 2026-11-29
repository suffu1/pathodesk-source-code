package com.thinking.machines.hr.bl.services; // Tera package name

import com.thinking.machines.hr.dl.dao.GoogleDriveManager;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.api.client.http.FileContent;

public class BackupService {

    // NAYA METHOD: Jo teri UI (DriveSetupScreen) call karegi connection check karne ke liye
    public static void authenticateDrive() throws Exception {
        System.out.println("Initiating Google Drive Auth from BL...");
        GoogleDriveManager.getDriveService();
    }
// Is method ko BackupService.java mein add kar de
    public static boolean isDriveConnected() {
        // Hum check kar rahe hain ki 'tokens' folder exist karta hai aur usme file hai ya nahi
        java.io.File tokenFolder = new java.io.File(System.getProperty("user.home")+java.io.File.separator+"PathoDesk_data"+java.io.File.separator+"tokens");
        return tokenFolder.exists() && tokenFolder.isDirectory() && tokenFolder.list().length > 0;
    }
    // PURANA METHOD: Jo background mein file Drive par bhejne ke liye hai
    public static void uploadDatabaseToDrive() {
        try {
            Drive driveService = GoogleDriveManager.getDriveService();
            
            // 1. Apna SQLite file ka correct path
            String userHome = System.getProperty("user.home");
            java.io.File localFile = new java.io.File(userHome + java.io.File.separator + "Pathodesk_Data" + java.io.File.separator + "pathodesk.db");
            
            if (!localFile.exists()) {
                System.out.println("No local database found to backup.");
                return;
            }

            FileContent mediaContent = new FileContent("application/octet-stream", localFile);
            String fileNameOnDrive = "pathodesk.db"; // Same naam hamesha

            // 2. Drive par check karo ki kya ye file pehle se hai?
            FileList result = driveService.files().list()
                    .setQ("name='" + fileNameOnDrive + "' and trashed=false")
                    .setSpaces("drive")
                    .setFields("files(id, name)")
                    .execute();

            if (result.getFiles().isEmpty()) {
                // Agar file nahi hai, toh CREATE karo (First time)
                File fileMetadata = new File();
                fileMetadata.setName(fileNameOnDrive);
                driveService.files().create(fileMetadata, mediaContent).execute();
                System.out.println("BINGO! First backup created on Drive.");
            } else {
                // Agar file hai, toh uski ID nikal kar UPDATE karo (Overwrite)
                String existingFileId = result.getFiles().get(0).getId();
                driveService.files().update(existingFileId, null, mediaContent).execute();
                System.out.println("BINGO! Existing backup updated (overwritten) on Drive.");
            }

        } catch (Exception e) {
            System.err.println("Backup process failed: " + e.getMessage());
        }
    }
// BackupService.java ke andar yeh method add kar
    public static boolean restoreDatabase(java.io.File sourceFile) {
        try {
            // Apna target location jahan DB rakhte hain
            String userHome = System.getProperty("user.home");
            java.io.File targetFile = new java.io.File(userHome + java.io.File.separator + "Pathodesk_Data" + java.io.File.separator + "pathodesk.db");
            
            // Agar Pathodesk_Data folder nahi hai, toh bana lo (safety check)
            targetFile.getParentFile().mkdirs();
            
            // Java NIO se fast copy aur REPLACE
            java.nio.file.Files.copy(sourceFile.toPath(), targetFile.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            
            return true;
        } catch (Exception e) {
            System.err.println("Restore failed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
