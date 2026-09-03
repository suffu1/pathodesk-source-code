package com.thinking.machines.enums;
public enum TITLE{

MR("Mr"), 
MRS("Mrs"),
MISS("Miss"), 
MAST("Mast"),
BABY("Baby"),
DR("Dr");
private String dbValue;
private TITLE(String dbValue)
{
this.dbValue=dbValue;
}
public String getDbValue()
{
return this.dbValue;
}
}