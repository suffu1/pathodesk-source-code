package com.thinking.machines.enums;
public enum TRANS_TYPE{

RECEIPT("Receipt"),
PAYMENT("Payment");

private String dbValue;
private TRANS_TYPE(String dbValue)
{
this.dbValue=dbValue;
}
public String getDbValue()
{
return this.dbValue;
}
}