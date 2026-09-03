package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;
import com.thinking.machines.hr.bl.pojo.*;
import java.util.*;


public interface LabProfileManager
{
    // Registration ke liye
    public void add(LabProfile labProfile) throws BLException;
    
    // Edit Profile ya Change Password ke liye
    public void update(LabProfile labProfile) throws BLException; 
    
    public void updateTrialUsed(boolean isTrialUsed) throws BLException;
    public void changePassword(String currentPassword,String newPassword) throws BLException;
    // UI par details dikhane ke liye (Dashboard ke liye)
    public LabProfile getProfile() throws BLException;
    public LabProfile loadDataInMaps(String userName,String password) throws BLException;
    // Check karne ke liye ki software pehli baar khula hai ya nahi (Registration form dikhayein ya Login?)
    public boolean isProfileExists() throws BLException;
    public boolean isTrialUsed() throws BLException;
    
    // Login check karne ke liye
    public boolean authenticate(String username, String password) throws BLException;
}