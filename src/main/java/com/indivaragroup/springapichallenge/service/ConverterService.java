package com.indivaragroup.springapichallenge.service;

import com.indivaragroup.springapichallenge.config.RateProperties;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class ConverterService {
  RateProperties rateProperties;
  public RateProperties.Rate getRate(String from, String to) throws RuntimeException{
    return rateProperties.rates().stream()
      .filter(rate -> rate.from().equalsIgnoreCase(from) && rate.to().equalsIgnoreCase(to))
      .findFirst().orElseThrow(RuntimeException::new);
  }
  public List<RateProperties.Rate> getAllRates(){
    return rateProperties.rates();
  }
}
