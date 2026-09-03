package com.thinking.machines.hr.dl.interfaces.dao;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.exceptions.*;

public interface LabProfileDAO 
{
    // Registration ke liye
    public void add(LabProfileDTO labProfileDTO) throws DAOException;
    
    // Edit Profile ya Change Password ke liye
    public void update(LabProfileDTO labProfileDTO) throws DAOException;
    public void updateTrialUsed(boolean trialUsed) throws DAOException;
    // UI par details dikhane ke liye (Dashboard ke liye)
    public LabProfileDTO getProfile() throws DAOException;
    // Check karne ke liye ki software pehli baar khula hai ya nahi (Registration form dikhayein ya Login?)
    public boolean isProfileExists() throws DAOException;
    public boolean isTrialUsed() throws DAOException;
    public boolean isUserNameExists(String userName) throws DAOException;
    public void changePassword(String currentPassword,String newPassword) throws DAOException;
    // Login check karne ke liye
    public boolean authenticate(String userName, String password) throws DAOException;
}