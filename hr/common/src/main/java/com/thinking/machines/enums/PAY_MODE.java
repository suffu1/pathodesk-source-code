package com.thinking.machines.enums;
public enum PAY_MODE{
CASH("Cash"),
UPI("UPI"),
BANK("Bank"),
CARD("Card");
private String dbValue;
private PAY_MODE(String dbVAlue)
{
this.dbValue=dbValue;
}
public String getDbValue()
{
return this.dbValue;
}
}