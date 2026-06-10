package com.indivaragroup.springapichallenge.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@AllArgsConstructor
@Data
public class ConversionRequest {
  @NotEmpty(message = "Can't be Empty")
  String from;
  @NotEmpty(message = "Can't be Empty")
  String to;
  @Positive(message = "Amount must be greater than zero")
  BigDecimal amount;
}
