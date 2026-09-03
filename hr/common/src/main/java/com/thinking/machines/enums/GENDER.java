package com.thinking.machines.enums;
public enum GENDER{
MALE("Male"),
FEMALE("Female"),
OTHER("other");
private String dbValue;
private GENDER(String dbValue)
{
this.dbValue=dbValue;
}
public String getDbValue()
{
return this.dbValue;
}
}