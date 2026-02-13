package com.mayank;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    @GetMapping("/add")
    public CalculationResponse add(@RequestParam int a, @RequestParam int b) {
        return new CalculationResponse("add", calculatorService.add(a, b));
    }

    @GetMapping("/subtract")
    public CalculationResponse subtract(@RequestParam int a, @RequestParam int b) {
        return new CalculationResponse("subtract", calculatorService.subtract(a, b));
    }

    @GetMapping("/multiply")
    public CalculationResponse multiply(@RequestParam int a, @RequestParam int b) {
        return new CalculationResponse("multiply", calculatorService.multiply(a, b));
    }

    @GetMapping("/divide")
    public CalculationResponse divide(@RequestParam int a, @RequestParam int b) {
        return new CalculationResponse("divide", calculatorService.divide(a, b));
    }
}
