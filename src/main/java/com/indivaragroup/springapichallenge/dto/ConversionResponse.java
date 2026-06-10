package com.indivaragroup.springapichallenge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@AllArgsConstructor
@Data
public class ConversionResponse {
  BigDecimal amount;
  String from;
  String to;
  BigDecimal rate;
  BigDecimal result;
}
