package com.indivaragroup.springapichallenge.controller;

import jakarta.validation.Valid;
import com.indivaragroup.springapichallenge.config.RateProperties;
import com.indivaragroup.springapichallenge.converter.CurrencyConverter;
import com.indivaragroup.springapichallenge.dto.ConversionRequest;
import com.indivaragroup.springapichallenge.dto.ConversionResponse;
import com.indivaragroup.springapichallenge.service.ConverterService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController()
public class ConverterController {
  CurrencyConverter converter;
  ConverterService service;

  ConverterController(CurrencyConverter converter, ConverterService service){
    this.converter = converter;
    this.service = service;
  }

  @Value("${spring.application.name:Unknown Application}")
  String applicationName;

  @Value("${app.message:Unknown}")
  String profile;

  String messageKey = "message";
  @GetMapping("/api/converter")
  public ConversionResponse convertCurrency(@Valid @ModelAttribute ConversionRequest request) {
    RateProperties.Rate rate = service.getRate(request.getFrom(), request.getTo());
    BigDecimal result = converter.convert(request.getAmount(), request.getFrom(), request.getTo());
    return new ConversionResponse(request.getAmount(), request.getFrom(),request.getTo(), rate.rate(), result);
  }

  @GetMapping("/api/info")
  public Map<String, String> getAppName(){
    return Map.of("applicationName", applicationName);
  }

  @GetMapping("/api/profile")
  public Map<String, String> getProfile(){
    return Map.of(messageKey, profile);
  }

  @GetMapping("/api/rates")
  public List<RateProperties.Rate> getRate(){
    return service.getAllRates();
  }

  // handles a custom runtime exception
  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<Map<String,String>> handleRuntimeException(RuntimeException e){
    return ResponseEntity.badRequest().body(Map.of(messageKey, "Not Found"));
  }

  @ExceptionHandler(BindException.class)
  public ResponseEntity<Map<String,String>> handleBindException(BindException e){
    String message = "Validation Error";
    if (e.getBindingResult().hasErrors() && e.getBindingResult().getFieldError() != null){
      message = e.getBindingResult().getFieldError().getDefaultMessage();
    }
    return ResponseEntity.badRequest().body(Map.of(messageKey, message));
  }
}
