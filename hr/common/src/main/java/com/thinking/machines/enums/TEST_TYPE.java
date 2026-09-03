package com.thinking.machines.enums;

public enum TEST_TYPE 
{
    SINGLE_TEST("Single Test"), // Yahan humne database ki exact string daal di
    PACKAGE("Package");         // Yahan bhi

    private String dbValue;

    // Constructor
    private TEST_TYPE(String dbValue) {
        this.dbValue = dbValue;
    }

    // Getter method
    public String getDbValue() {
        return this.dbValue;
    }
}