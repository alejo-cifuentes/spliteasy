package com.splitfacil.patterns.strategy;
import java.math.BigDecimal; import java.util.*;
public class ItemsSplitStrategy implements SplitStrategy {
  public String key(){ return "items"; }
  @SuppressWarnings("unchecked")
  public Map<Long, BigDecimal> split(BigDecimal amount, Map<Long,String> members, Map<String,Object> params){
    Map<String,Object> amounts = (Map<String,Object>) params.getOrDefault("amounts", Map.of());
    Map<Long, BigDecimal> out = new LinkedHashMap<>();
    for(Long id: members.keySet()){
      Object v = amounts.get(String.valueOf(id));
      BigDecimal a = (v==null)? BigDecimal.ZERO : new BigDecimal(String.valueOf(v));
      out.put(id, a.setScale(2, java.math.RoundingMode.HALF_UP));
    }
    return out;
  }
}
