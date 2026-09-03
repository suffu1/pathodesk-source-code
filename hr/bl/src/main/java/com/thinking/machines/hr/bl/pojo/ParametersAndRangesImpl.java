package com.thinking.machines.hr.bl.pojo;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
public class ParametersAndRangesImpl 
{
   private ParameterNormalRanges parameterNormalRanges;
   private TestParameters testParameter;
   public ParametersAndRangesImpl(ParameterNormalRanges parameterNormalRanges,TestParameters testParameter)
   {
    this.parameterNormalRanges=parameterNormalRanges;
    this.testParameter=testParameter;
   }
   public ParameterNormalRanges getParameterNormalRanges()
   {
    return this.parameterNormalRanges;
   }
    public TestParameters getTestParameters()
    {
        return this.testParameter;
    }
}