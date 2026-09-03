package com.thinking.machines.hr.dl.dto;
import com.thinking.machines.hr.dl.interfaces.dto.*;
public class ParametersAndRangesDTOImpl
{
   private ParameterNormalRangesDTO parameterNormalRangesDTO;
   private TestParametersDTO testParameterDTO;
   public ParametersAndRangesDTOImpl(ParameterNormalRangesDTO parameterNormalRangesDTO,TestParametersDTO testParameterDTO)
   {
    this.parameterNormalRangesDTO=parameterNormalRangesDTO;
    this.testParameterDTO=testParameterDTO;
   }
   public ParameterNormalRangesDTO getParameterNormalRangesDTO()
   {
    return this.parameterNormalRangesDTO;
   }
    public TestParametersDTO getTestParametersDTO()
    {
        return this.testParameterDTO;
    }
}