package com.thinking.machines.hr.bl.interfaces.manager;
import com.thinking.machines.hr.bl.interfaces.pojo.*;
import com.thinking.machines.hr.bl.pojo.*;
import com.thinking.machines.hr.bl.exceptions.*;

import com.thinking.machines.hr.dl.interfaces.dto.*;
import com.thinking.machines.hr.dl.dto.*;
import com.thinking.machines.hr.dl.interfaces.dao.*;
import com.thinking.machines.hr.dl.dao.*;
import com.thinking.machines.hr.dl.exceptions.*;
import com.thinking.machines.enums.*;
import java.util.*;
import java.math.*;
public class ParameterNormalRangesManagerImpl implements ParameterNormalRangesManager
{
    private java.util.Map<Integer,ParameterNormalRanges> rangeIdWiseParameterNormalRangesMap=null;
    private Map<Integer,List<ParameterNormalRanges>> paramIdWiseParameterNormalRangesListMap=null;
    private Set<ParameterNormalRanges> parameterNormalRangesSet=null;
    private static ParameterNormalRangesManager parameterNormalRangesManager=null;
    private ParameterNormalRangesManagerImpl() throws BLException
    {
        List<ParameterNormalRanges> parameterNormalRangesList=null;
        rangeIdWiseParameterNormalRangesMap=new HashMap<>();
        paramIdWiseParameterNormalRangesListMap=new HashMap<>();
        parameterNormalRangesSet=new TreeSet<>();
ParameterNormalRangesDAO parameterNormalRangesDAO=new ParameterNormalRangesDAOImpl();
 java.util.List<ParameterNormalRangesDTO> parameterNormalRangesDTOList=parameterNormalRangesDAO.getAll();
          for(ParameterNormalRangesDTO parameterNormalRangesDTO : parameterNormalRangesDTOList)
            {
                   ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
                   parameterNormalRanges.setRangeId(parameterNormalRangesDTO.getRangeId());
                   parameterNormalRanges.setParamId(parameterNormalRangesDTO.getParamId());
                   parameterNormalRanges.setGender(parameterNormalRangesDTO.getGender());
                   parameterNormalRanges.setMinAge(parameterNormalRangesDTO.getMinAge());
                   parameterNormalRanges.setMaxAge(parameterNormalRangesDTO.getMaxAge());
                   parameterNormalRanges.setAgeType(parameterNormalRangesDTO.getAgeType());
                   parameterNormalRanges.setNormalRange(parameterNormalRangesDTO.getNormalRange());
                   parameterNormalRanges.setMinRange(parameterNormalRangesDTO.getMinRange());
                   parameterNormalRanges.setMaxRange(parameterNormalRangesDTO.getMaxRange());

                   parameterNormalRangesSet.add(parameterNormalRanges);
                   rangeIdWiseParameterNormalRangesMap.put(parameterNormalRanges.getRangeId(),parameterNormalRanges);
                   
                   if(paramIdWiseParameterNormalRangesListMap.containsKey(parameterNormalRanges.getParamId())==false)
                   {
                    parameterNormalRangesList=new ArrayList<>();
                    parameterNormalRangesList.add(parameterNormalRanges);
            paramIdWiseParameterNormalRangesListMap.put(parameterNormalRanges.getParamId(),parameterNormalRangesList);        
                   }
                   else
                   {
parameterNormalRangesList=paramIdWiseParameterNormalRangesListMap.get(parameterNormalRanges.getParamId());                    
parameterNormalRangesList.add(parameterNormalRanges);
                   }
            }
    }
    public static ParameterNormalRangesManager getParameterNormalRangesManager()throws BLException
    {
        if(parameterNormalRangesManager==null) parameterNormalRangesManager=new ParameterNormalRangesManagerImpl();
        return parameterNormalRangesManager;
    }
    public void addParameterNormalRanges(ParameterNormalRanges parameterNormalRanges) throws BLException
    {
        BLException blException=new BLException();
       if(parameterNormalRanges==null) 
       {
        blException.setGenericException("parmeterNormalRanges is null");
        throw blException;
       }
   int rangeId=parameterNormalRanges.getRangeId();
   int paramId=parameterNormalRanges.getParamId();
   char gender=parameterNormalRanges.getGender();
   int minAge=parameterNormalRanges.getMinAge();
   int maxAge=parameterNormalRanges.getMaxAge();
   String ageType=parameterNormalRanges.getAgeType();
   String normalRange=parameterNormalRanges.getNormalRange();
   BigDecimal minRange=parameterNormalRanges.getMinRange();
   BigDecimal maxRange=parameterNormalRanges.getMaxRange();
   if(rangeId<=0) blException.addException("rangeId","Range Id required "+rangeId);
   if(paramId<=0) blException.addException("paramId","ParmaId required :"+paramId);
   if(blException.hasExceptions())
   {
    throw blException;
   }
    parameterNormalRangesSet.add(parameterNormalRanges);
    rangeIdWiseParameterNormalRangesMap.put(parameterNormalRanges.getRangeId(),parameterNormalRanges);

java.util.List<ParameterNormalRanges> parameterNormalRangesList=null;
    if(paramIdWiseParameterNormalRangesListMap.containsKey(parameterNormalRanges.getParamId()))
    {
    parameterNormalRangesList = paramIdWiseParameterNormalRangesListMap.get(parameterNormalRanges.getParamId());
    parameterNormalRangesList.add(parameterNormalRanges);
    }else
    {
        parameterNormalRangesList=new ArrayList<>();
        parameterNormalRangesList.add(parameterNormalRanges);
        paramIdWiseParameterNormalRangesListMap.put(parameterNormalRanges.getParamId(),parameterNormalRangesList);
    }
    }

    public void updateParameterNormalRanges(ParameterNormalRanges parameterNormalRanges) throws BLException
    {
        BLException blException=new BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }
    public void deleteParameterNormalRanges(int rangeId) throws BLException
    {
        BLException blException=new BLException();
        blException.setGenericException("not yet implemented");
        throw blException;
    }
    
    public List<ParameterNormalRanges> DSGetAll() throws BLException
    {
         java.util.List<ParameterNormalRanges> parameterNormalRangesList=new ArrayList<>();
         parameterNormalRangesSet.forEach((dsParameterNormalRanges)->{
            ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
            

                   parameterNormalRanges.setRangeId(dsParameterNormalRanges.getRangeId());
                   parameterNormalRanges.setParamId(dsParameterNormalRanges.getParamId());
                   parameterNormalRanges.setGender(dsParameterNormalRanges.getGender());
                   parameterNormalRanges.setMinAge(dsParameterNormalRanges.getMinAge());
                   parameterNormalRanges.setMaxAge(dsParameterNormalRanges.getMaxAge());
                   parameterNormalRanges.setAgeType(dsParameterNormalRanges.getAgeType());
                   parameterNormalRanges.setNormalRange(dsParameterNormalRanges.getNormalRange());
                   parameterNormalRanges.setMinRange(dsParameterNormalRanges.getMinRange());
                   parameterNormalRanges.setMaxRange(dsParameterNormalRanges.getMaxRange());
               
               parameterNormalRangesList.add(parameterNormalRanges);
         });
         return parameterNormalRangesList;
    }
    public ParameterNormalRanges DSGetById(int rangeId) throws BLException
    {
ParameterNormalRanges dsParameterNormalRanges= rangeIdWiseParameterNormalRangesMap.get(rangeId);
if(dsParameterNormalRanges==null)               
{
    BLException blException=new BLException();
    blException.setGenericException("Invalid param id cannot exists "+rangeId);
    throw blException;
}
            ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
            

                   parameterNormalRanges.setRangeId(dsParameterNormalRanges.getRangeId());
                   parameterNormalRanges.setParamId(dsParameterNormalRanges.getParamId());
                   parameterNormalRanges.setGender(dsParameterNormalRanges.getGender());
                   parameterNormalRanges.setMinAge(dsParameterNormalRanges.getMinAge());
                   parameterNormalRanges.setMaxAge(dsParameterNormalRanges.getMaxAge());
                   parameterNormalRanges.setAgeType(dsParameterNormalRanges.getAgeType());
                   parameterNormalRanges.setNormalRange(dsParameterNormalRanges.getNormalRange());
                   parameterNormalRanges.setMinRange(dsParameterNormalRanges.getMinRange());
                   parameterNormalRanges.setMaxRange(dsParameterNormalRanges.getMaxRange());
               


         return parameterNormalRanges;
        
    }
    public List<ParameterNormalRanges> DSGetByParamId(int paramId) throws BLException
    {
List<ParameterNormalRanges> dsParameterNormalRangesList= paramIdWiseParameterNormalRangesListMap.get(paramId);
if(dsParameterNormalRangesList==null)
{
return new ArrayList<>();
}
List<ParameterNormalRanges> parameterNormalRangesList=new ArrayList<>();
for(ParameterNormalRanges dsParameterNormalRanges: dsParameterNormalRangesList)
{
            ParameterNormalRanges parameterNormalRanges=new ParameterNormalRangesImpl();
            
                   parameterNormalRanges.setRangeId(dsParameterNormalRanges.getRangeId());
                   parameterNormalRanges.setParamId(dsParameterNormalRanges.getParamId());
                   parameterNormalRanges.setGender(dsParameterNormalRanges.getGender());
                   parameterNormalRanges.setMinAge(dsParameterNormalRanges.getMinAge());
                   parameterNormalRanges.setMaxAge(dsParameterNormalRanges.getMaxAge());
                   parameterNormalRanges.setAgeType(dsParameterNormalRanges.getAgeType());
                   parameterNormalRanges.setNormalRange(dsParameterNormalRanges.getNormalRange());
                   parameterNormalRanges.setMinRange(dsParameterNormalRanges.getMinRange());
                   parameterNormalRanges.setMaxRange(dsParameterNormalRanges.getMaxRange());
                   parameterNormalRangesList.add(parameterNormalRanges);
               
}
         return parameterNormalRangesList;
        
    }
    public boolean paramIdExists(int paramId) throws BLException
    {
       return paramIdWiseParameterNormalRangesListMap.containsKey(paramId);
      }
    public boolean rangeIdExists(int rangeId) throws BLException
     {
     return rangeIdWiseParameterNormalRangesMap.containsKey(rangeId);
     }
    
     }