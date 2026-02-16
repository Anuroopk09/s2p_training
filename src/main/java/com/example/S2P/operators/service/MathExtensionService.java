package com.example.S2P.operators.service;

import org.springframework.stereotype.Service;

@Service
public class MathExtensionService {

    // Power (a^b)
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Square Root
    public double squareRoot(double a) {
        return Math.sqrt(a);
    }

    // Cube Root
    public double cubeRoot(double a) {
        return Math.cbrt(a);
    }

    // Ceil (round up)
    public double ceilValue(double a) {
        return Math.ceil(a);
    }

    // Floor (round down)
    public double floorValue(double a) {
        return Math.floor(a);
    }
}