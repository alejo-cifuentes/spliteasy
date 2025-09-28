package com.splitfacil.patterns.strategy;
import java.math.BigDecimal; import java.util.*; import java.math.RoundingMode;
public class PercentageSplitStrategy implements SplitStrategy {
  public String key(){ return "percentage"; }
  @SuppressWarnings("unchecked")
  public Map<Long, BigDecimal> split(BigDecimal amount, Map<Long,String> members, Map<String,Object> params){
    Map<String,Object> perc = (Map<String,Object>) params.getOrDefault("percentages", Map.of());
    Map<Long, BigDecimal> out = new LinkedHashMap<>();
    for(Long id: members.keySet()){
      Object v = perc.get(String.valueOf(id));
      BigDecimal p = (v==null)? BigDecimal.ZERO : new BigDecimal(String.valueOf(v));
      out.put(id, amount.multiply(p).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
    }
    return out;
  }
}
