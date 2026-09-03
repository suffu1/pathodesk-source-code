package com.thinking.machines.hr.dl.dto;

import com.thinking.machines.hr.dl.interfaces.dto.*;

public class TestPackageDetailsDTOImpl implements TestPackageDetailsDTO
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

    public int compareTo(TestPackageDetailsDTO testPackageDetailsDTO) {
        return this.code - testPackageDetailsDTO.getCode();
    }

    public boolean equals(Object other) {
        if(!(other instanceof TestPackageDetailsDTO)) return false;
        TestPackageDetailsDTO testPackageDetailsDTO = (TestPackageDetailsDTO) other;
        return this.code == testPackageDetailsDTO.getCode();
    }
}