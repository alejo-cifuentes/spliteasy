package com.splitfacil.patterns.strategy;
import org.springframework.stereotype.Component;
import java.util.Map; import java.util.LinkedHashMap;
@Component
public class SplitStrategies {
  private final Map<String, SplitStrategy> map = new LinkedHashMap<>();
  public SplitStrategies(){ register(new EqualSplitStrategy()); register(new PercentageSplitStrategy()); register(new ItemsSplitStrategy()); }
  private void register(SplitStrategy s){ map.put(s.key(), s); }
  public SplitStrategy get(String key){ return map.getOrDefault(key, new EqualSplitStrategy()); }
}
