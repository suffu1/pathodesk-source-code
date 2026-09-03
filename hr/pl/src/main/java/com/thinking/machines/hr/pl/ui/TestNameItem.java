package com.thinking.machines.hr.pl.helper;
import java.math.*;
public class TestNameItem implements java.io.Serializable,Comparable<TestNameItem>
{
    private int id;//test master ya pckage ki id
    private String name;//test ka name e.g cbc ya liver function test
    private BigDecimal rate; 
    private boolean isPackage;// package he ya single test he

 public TestNameItem(int id,String name,BigDecimal rate,boolean isPackage)
 {
    this.id=id;
    this.name=name;
    this.rate=rate;
    this.isPackage=isPackage;
 }
 
 public void setId(int id)
 {
 this.id=id;
 }
 public int getId()
 {
    return this.id;
 }
 public void setName(String name)
 {
    this.name=name;
 }
 public String getName()
 {
    return this.name;
 }
 public void setRate(BigDecimal rate)
 {
    this.rate=rate;
 }
 public BigDecimal getRate()
 {
    return this.rate;
 }
 public void setIsPackage(boolean isPackage)
 {
    this.isPackage=isPackage;
 }
 public boolean getIsPackage()
 {
    return this.isPackage;
 }
 public boolean equals(Object other)
{
    if(!(other instanceof TestNameItem)) return false;
    TestNameItem testNameItem=(TestNameItem) other;
    return testNameItem.getId()==this.id;
}
public int hashCode()
{
    return this.id;
}
public int compareTo(TestNameItem testNameItem)
{
    return this.id-testNameItem.getId();
}
}