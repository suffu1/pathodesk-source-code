package com.thinking.machines.hr.pl.model;
import com.thinking.machines.hr.pl.ui.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import java.util.*;
public class PrintTestName implements java.io.Serializable,Comparable<PrintTestName>
{
    private boolean isPackagePart;
    private boolean isPrint;
       private TestMaster testMaster;
    private java.util.List<TestParameters> testParametersList;
    public PrintTestName(boolean isPrint,TestMaster testMaster,boolean isPackagePart)
    {
this.isPrint=isPrint;
this.testMaster=testMaster;
this.isPackagePart=isPackagePart;
    }
    public boolean getIsPackagePart()
    {
        return this.isPackagePart;
    }
    public void setIsPrint(boolean isPrint)
    {
        this.isPrint=isPrint;
    }
        public boolean getIsPrint()
    {
        return isPrint;
    }
    public String toString()
    {
        return testMaster.getTestName();
    }
    public TestMaster getTestMaster()
{
    return this.testMaster;
}
public void setTestParametersList(java.util.List<TestParameters> testParametersList)
{
    this.testParametersList=testParametersList;
}

public java.util.List<TestParameters> getTestParametersList()
{
    if(testParametersList!=null)
    {
    Collections.sort(this.testParametersList, new Comparator<TestParameters>(){
        public  int compare(TestParameters left,TestParameters right)
        {
            return left.getDisplayOrder()-right.getDisplayOrder();
        }
    });
    }
return this.testParametersList;
}


public boolean equals(Object other)
{
if(!(other instanceof PrintTestName)) return false;
PrintTestName printTestName=(PrintTestName) other;
return this.getTestMaster().getTestId()==printTestName.getTestMaster().getTestId();
}

public int compareTo(PrintTestName printTestName)
{
return printTestName.getTestMaster().getTestId()-printTestName.getTestMaster().getTestId();
}

public int hashCode()
{
return this.getTestMaster().getTestId();
}

}