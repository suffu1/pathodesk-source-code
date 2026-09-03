package  com.thinking.machines.hr.dl.dto;
import  com.thinking.machines.hr.dl.interfaces.dto.*;

public class UsedLicenseDTOImpl implements UsedLicenseDTO
{
    private int id;
    private String licenseKey;
    public UsedLicenseDTOImpl()
    {
        this.id=0;
        this.licenseKey="";
    }

public void setId(int id)
{
    this.id=id;
}
public int getId()
{
    return this.id;
}
public void setLicenseKey(String licenseKey)
{
    this.licenseKey=licenseKey;
}
public String getLicenseKey()
{
    return this.licenseKey;
}
public int compareTo(UsedLicenseDTO usedLicenseDTO)
{
    return this.id-usedLicenseDTO.getId();
}
public  boolean equals(Object other)
{
    if(!(other instanceof UsedLicenseDTO)==false)return false;
    UsedLicenseDTO usedLicenseDTO=(UsedLicenseDTO) other;
    return usedLicenseDTO.getId()==this.id;
}
}