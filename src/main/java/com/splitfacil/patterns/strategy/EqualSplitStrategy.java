package com.splitfacil.patterns.strategy;
import java.math.BigDecimal; import java.util.*;
public class EqualSplitStrategy implements SplitStrategy {
  public String key(){ return "equal"; }
  public Map<Long, BigDecimal> split(BigDecimal amount, Map<Long,String> members, Map<String,Object> params){
    int n = members.size(); if(n==0) return Map.of();
    BigDecimal part = amount.divide(BigDecimal.valueOf(n), 2, java.math.RoundingMode.HALF_UP);
    Map<Long, BigDecimal> out = new LinkedHashMap<>();
    for(Long id: members.keySet()) out.put(id, part);
    return out;
  }
}
