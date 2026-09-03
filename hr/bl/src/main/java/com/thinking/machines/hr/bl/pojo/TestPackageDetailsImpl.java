package com.thinking.machines.hr.bl.pojo;

import com.thinking.machines.hr.bl.interfaces.pojo.*;

public class TestPackageDetailsImpl implements TestPackageDetails
{
    private int code;
    private int packageCode;
    private int testMasterId;

    public void setCode(int code) {
        this.code = code;
    }
    public int getCode() {
        return this.code;
    }

    public void setPackageCode(int packageCode) {
        this.packageCode = packageCode;
    }
    public int getPackageCode() {
        return this.packageCode;
    }

    public void setTestMasterId(int testMasterId) {
        this.testMasterId = testMasterId;
    }
    public int getTestMasterId() {
        return this.testMasterId;
    }

    public int compareTo(TestPackageDetails testPackageDetails) {
        return this.code - testPackageDetails.getCode();
    }

    public boolean equals(Object other) {
        if(!(other instanceof TestPackageDetails)) return false;
        TestPackageDetails testPackageDetails = (TestPackageDetails) other;
        return this.code == testPackageDetails.getCode();
    }
}