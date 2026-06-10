package com.indivaragroup.springapichallenge.converter;

import com.indivaragroup.springapichallenge.config.RateProperties;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@AllArgsConstructor
public class CurrencyConverter {
  RateProperties rateProperties;

  public BigDecimal convert(BigDecimal amount, String from, String to){
    RateProperties.Rate selectedRate = rateProperties.rates().stream()
      .filter(rate -> rate.from().equalsIgnoreCase(from) && rate.to().equalsIgnoreCase(to))
      .findFirst().orElseThrow(RuntimeException::new);
    return amount.multiply(selectedRate.rate());
  }
}
