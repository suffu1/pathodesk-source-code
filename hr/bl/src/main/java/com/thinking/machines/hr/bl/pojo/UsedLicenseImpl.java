
package  com.thinking.machines.hr.bl.pojo;
import  com.thinking.machines.hr.bl.interfaces.pojo.*;

public class UsedLicenseImpl implements UsedLicense
{
    private int id;
    private String licenseKey;
    public UsedLicenseImpl()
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
public int compareTo(UsedLicense usedLicense)
{
    return this.id-usedLicense.getId();
}
public  boolean equals(Object other)
{
    if(!(other instanceof UsedLicense)==false)return false;
    UsedLicense usedLicense=(UsedLicense) other;
    return usedLicense.getId()==this.id;
}
}