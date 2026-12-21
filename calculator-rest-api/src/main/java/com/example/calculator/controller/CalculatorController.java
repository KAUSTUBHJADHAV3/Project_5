package com.example.calculator.controller;

import com.example.calculator.service.CalculatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public Map<String, Object> add(@RequestParam double a, @RequestParam double b) {
        return result("addition", a, b, calculatorService.add(a, b));
    }

    @GetMapping("/subtract")
    public Map<String, Object> subtract(@RequestParam double a, @RequestParam double b) {
        return result("subtraction", a, b, calculatorService.subtract(a, b));
    }

    @GetMapping("/multiply")
    public Map<String, Object> multiply(@RequestParam double a, @RequestParam double b) {
        return result("multiplication", a, b, calculatorService.multiply(a, b));
    }

    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Cannot divide by zero"));
        }
        return ResponseEntity.ok(result("division", a, b, calculatorService.divide(a, b)));
    }

    private Map<String, Object> result(String operation, double a, double b, double answer) {
        return Map.of(
                "operation", operation,
                "a", a,
                "b", b,
                "result", answer
        );
    }
}
