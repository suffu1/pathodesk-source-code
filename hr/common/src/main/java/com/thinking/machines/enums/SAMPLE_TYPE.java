package com.thinking.machines.enums;
public enum SAMPLE_TYPE{
BLOOD("Blood"),
STOOL("Stool"),
URINE("Urine"),
SPUTUM("Sputum"),
OTHER("Other");
private String dbValue;
private SAMPLE_TYPE(String dbValue)
{
this.dbValue=dbValue;
}
public String getDbValue()
{
return this.dbValue;
}
}