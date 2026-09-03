package com.thinking.machines.enums;
public enum AGE_TYPE{

YEARS("Years"),
MONTHS("Months"),
DAYS("Days");

private String dbValue;
private AGE_TYPE(String dbValue)
{
this.dbValue=dbValue;
}
public String getDbValue()
{
return this.dbValue;
}
}