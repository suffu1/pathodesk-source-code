package com.thinking.machines.hr.dl.dao;
import com.google.api.client.auth.oauth2.Credential;
import com.thinking.machines.hr.dl.exceptions.*;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory; 
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.api.client.util.store.FileDataStoreFactory;
import java.io.*;
import java.util.*;
public class GoogleDriveManager 
{
    private static final String APPLICATION_NAME="PathoDesk";
    private static final JsonFactory JSON_FACTORY=GsonFactory.getDefaultInstance();
    private static final String TOKENS_DIRECTORY_PATH="tokens";
    private static final List<String>  SCOPES=Collections.singletonList(DriveScopes.DRIVE_FILE);
    private static final String CREDENTIALS_FILE_PATH="/credentials.json";

    public static Drive getDriveService() throws DAOException
    {
        try
        {
        final NetHttpTransport HTTP_TRANSPORT  = GoogleNetHttpTransport.newTrustedTransport();
        InputStream in = GoogleDriveManager.class.getResourceAsStream(CREDENTIALS_FILE_PATH);
        if(in==null)
        {
            throw new DAOException("Resource not found :"+CREDENTIALS_FILE_PATH+".Ensure it's in the src folder!");
        }
        GoogleClientSecrets clientSecrets=GoogleClientSecrets.load(JSON_FACTORY,new InputStreamReader(in));
        GoogleAuthorizationCodeFlow flow=new GoogleAuthorizationCodeFlow.Builder(HTTP_TRANSPORT,JSON_FACTORY,clientSecrets,SCOPES).setDataStoreFactory(new FileDataStoreFactory(new File(TOKENS_DIRECTORY_PATH))).setAccessType("offline").build();
        LocalServerReceiver receiver=new LocalServerReceiver.Builder().setPort(8888).build();
        Credential credential=new AuthorizationCodeInstalledApp(flow,receiver).authorize("user");
        return new Drive.Builder(HTTP_TRANSPORT,JSON_FACTORY,credential).setApplicationName(APPLICATION_NAME).build();
        }catch(Exception exception)
        {
            throw new DAOException(exception.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println("Starting Google Drive Authentication...");
            Drive service = getDriveService();
            System.out.println("BINGO! Auth Successful! Drive Service is ready.");
        } catch (Exception e) {
            System.err.println("Authentication Failed: ");
            e.printStackTrace();
        }
    }
}