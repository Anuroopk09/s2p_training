package com.example.S2P.operators.controller;

import com.example.S2P.operators.service.ArithmeticOperatorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/arithmetic")
public class ArithmeticOperatorController {

    private final ArithmeticOperatorService service;

    public ArithmeticOperatorController(ArithmeticOperatorService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return service.performAddition(a, b);
    }

    @PostMapping("/subtract")
    public int subtract(@RequestParam int a, @RequestParam int b) {
        return service.performSubtraction(a, b);
    }

    @PostMapping("/multiply")
    public int multiply(@RequestParam int a, @RequestParam int b) {
        return service.performMultiplication(a, b);
    }

    @PostMapping("/divide")
    public double divide(@RequestParam int a, @RequestParam int b) {
        return service.performDivision(a, b);
    }

    @PostMapping("/modulus")
    public int modulus(@RequestParam int a, @RequestParam int b) {
        return service.performModulus(a, b);
    }
}