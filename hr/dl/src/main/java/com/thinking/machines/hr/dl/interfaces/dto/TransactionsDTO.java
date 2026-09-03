package com.thinking.machines.hr.dl.interfaces.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import com.thinking.machines.enums.*;

public interface TransactionsDTO extends Serializable, Comparable<TransactionsDTO>
{
    public void setTransId(int transId);
    public int getTransId();

    public void setTransDate(java.util.Date transDate);
    public java.util.Date getTransDate();

    public void setLabNo(int labNo);
    public int getLabNo();

    public void setDoctorId(int doctorId);
    public int getDoctorId();

    public void setTransType(TRANS_TYPE transType);
    public TRANS_TYPE getTransType();

    public void setAmount(BigDecimal amount);
    public BigDecimal getAmount();

    public void setPayMode(PAY_MODE payMode);
    public PAY_MODE getPayMode();

    public void setRemarks(String remarks);
    public String getRemarks();
}