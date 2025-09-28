package com.splitfacil.patterns.strategy;
import java.math.BigDecimal;
import java.util.Map;
public interface SplitStrategy {
  String key();
  Map<Long, BigDecimal> split(BigDecimal amount, Map<Long,String> members, Map<String,Object> params);
}
