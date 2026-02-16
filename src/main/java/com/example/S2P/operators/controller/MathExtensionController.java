package com.example.S2P.operators.controller;

import com.example.S2P.operators.service.MathExtensionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/math")
public class MathExtensionController {

    private final MathExtensionService service;

    public MathExtensionController(MathExtensionService service) {
        this.service = service;
    }

    // Power: a^b
    @GetMapping("/pow")
    public double power(@RequestParam double a, @RequestParam double b) {
        return service.power(a, b);
    }

    // Square Root
    @GetMapping("/sqrt")
    public double sqrt(@RequestParam double a) {
        return service.squareRoot(a);
    }

    // Cube Root
    @GetMapping("/cbrt")
    public double cbrt(@RequestParam double a) {
        return service.cubeRoot(a);
    }

    // Ceil
    @GetMapping("/ceil")
    public double ceil(@RequestParam double a) {
        return service.ceilValue(a);
    }

    // Floor
    @GetMapping("/floor")
    public double floor(@RequestParam double a) {
        return service.floorValue(a);
    }

    //Quadratic Equation
    @GetMapping("/quad")
    public double[] quadratic(@RequestParam int a, @RequestParam int b, @RequestParam int c)
    {
        return service.quadraticEquation(a, b, c);
    }
}