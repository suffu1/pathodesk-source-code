package com.thinking.machines.hr.pl.model;

import java.util.*;
import javax.swing.table.*;
import java.math.*;
// Yeh dono imports zaroori hain taaki Java aapke POJO ko dhoondh sake
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import java.util.*;
import javax.swing.table.*;
import java.math.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.manager.*;
import com.thinking.machines.hr.bl.interfaces.manager.*;
import com.thinking.machines.hr.bl.exceptions.*;

public class TestParameterRangesModel extends AbstractTableModel {
    
    // Asli Data structure jo aapke POJOs ko hold karega
    private static TestParameterRangesModel testParameterRangesModel=null;
    private java.util.List<ParameterNormalRanges> parameterNormalRangesList = new ArrayList<>();
    private String[] columnNames = {"Gender", "Min Age", "Max Age", "Type", "Normal Range", "Min Val", "Max Val"};
 private TestParameterRangesModel(){}
   public static TestParameterRangesModel getTestParameterRangesModel()
  {
    if(testParameterRangesModel==null) testParameterRangesModel=new TestParameterRangesModel();
    return testParameterRangesModel;
  }
    public int getRowCount() {
        return parameterNormalRangesList.size();
    }


    public int getColumnCount() {
        return columnNames.length;
    }

    public String getColumnName(int columnIndex) {
        return columnNames[columnIndex];
    }

    public Class<?> getColumnClass(int columnIndex) {
        if(columnIndex == 0 || columnIndex == 3 || columnIndex == 4) return String.class;
        if(columnIndex == 1 || columnIndex == 2) return Integer.class;
        return BigDecimal.class;
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        ParameterNormalRanges p = parameterNormalRangesList.get(rowIndex);
        
        if(columnIndex == 0) {
            char gender = p.getGender();
            if(gender == 'M' || gender == 'm') return "Male";
            if(gender == 'F' || gender == 'f') return "Female";
            if(gender == 'C' || gender == 'c') return "Child";
            return "All";
        }
        if(columnIndex == 1) return p.getMinAge();
        if(columnIndex == 2) return p.getMaxAge();
        if(columnIndex == 3) return p.getAgeType();
        if(columnIndex == 4) return p.getNormalRange();
        if(columnIndex == 5) return p.getMinRange();
        if(columnIndex == 6) return p.getMaxRange();
        
        return null;
    }

    // =======================================================
    // --- NAYE METHODS JO DEFAULT TABLE MODEL KO REPLACE KARENGE ---
    // =======================================================

    // Naya data add karne ke liye
    public void addRangeToParameter(TestMasterModel testMasterModel)
{
    testMasterModel.addRanges(parameterNormalRangesList);
}
    public void addRange(ParameterNormalRanges range) {
        parameterNormalRangesList.add(range);
        // Table ko batao ki nayi row aayi hai taaki wo refresh ho jaye
        fireTableRowsInserted(parameterNormalRangesList.size() - 1, parameterNormalRangesList.size() - 1);
    }
 

    // Puraane data ko update karne ke liye (Conflict logic ke liye)
    public void updateRange(int rowIndex, ParameterNormalRanges range) {
        ParameterNormalRanges rangeToUpdate=parameterNormalRangesList.get(rowIndex);
          range.setRangeId(rangeToUpdate.getRangeId());
          range.setParamId(rangeToUpdate.getParamId());          
        parameterNormalRangesList.set(rowIndex, range);
        // Table ko batao ki data update hua hai
        fireTableRowsUpdated(rowIndex, rowIndex);
    }

    // Row delete karne ke liye
    public void removeRow(int rowIndex) {
        parameterNormalRangesList.remove(rowIndex);
        // Table ko batao ki row hat gayi hai
        fireTableRowsDeleted(rowIndex, rowIndex);
    }
    
    // Database mein save karne ke liye poori list nikalne ka method
    public void populateByParamId(TestParameters testParameters)  throws BLException
    {
        this.parameterNormalRangesList.clear();
        this.parameterNormalRangesList=testParameters.getParameterNormalRangesList();
        fireTableDataChanged();
    }
    public List<ParameterNormalRanges> getRangesList() {
        return this.parameterNormalRangesList;
    }
}