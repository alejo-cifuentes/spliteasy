package com.splitfacil.patterns.factory;
import org.springframework.stereotype.Component;
import java.util.Map; import java.util.LinkedHashMap;
@Component
public class PaymentProviderFactory {
  private final Map<String, PaymentProvider> map = new LinkedHashMap<>();
  public PaymentProviderFactory(){ register(new PayPalProvider()); register(new NequiProvider()); register(new StripeProvider()); }
  private void register(PaymentProvider p){ map.put(p.key(), p); }
  public PaymentProvider get(String key){ return map.getOrDefault(key, new PayPalProvider()); }
}
