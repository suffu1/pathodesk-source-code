package com.thinking.machines.hr.dl.dto;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.enums.*;
import java.math.BigDecimal;

public class TransactionsDTOImpl implements TransactionsDTO
{
    private int transId;
    private java.util.Date transDate;
    private int labNo;
    private int doctorId;
    private TRANS_TYPE transType;
    private BigDecimal amount;
    private PAY_MODE payMode;
    private String remarks;

    public void setTransId(int transId) { this.transId = transId; }
    public int getTransId() { return this.transId; }

    public void setTransDate(java.util.Date transDate) { this.transDate = transDate; }
    public java.util.Date getTransDate() { return this.transDate; }

    public void setLabNo(int labNo) { this.labNo = labNo; }
    public int getLabNo() { return this.labNo; }

    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public int getDoctorId() { return this.doctorId; }

    public void setTransType(TRANS_TYPE transType) { this.transType = transType; }
    public TRANS_TYPE getTransType() { return this.transType; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public BigDecimal getAmount() { return this.amount; }

    public void setPayMode(PAY_MODE payMode) { this.payMode = payMode; }
    public PAY_MODE getPayMode() { return this.payMode; }

    public void setRemarks(String remarks) { this.remarks = remarks; }
    public String getRemarks() { return this.remarks; }

    public int compareTo(TransactionsDTO other) {
        return this.transId - other.getTransId();
    }

    public boolean equals(Object other) {
        if(!(other instanceof TransactionsDTO)) return false;
        TransactionsDTO dto = (TransactionsDTO) other;
        return this.transId == dto.getTransId();
    }
}