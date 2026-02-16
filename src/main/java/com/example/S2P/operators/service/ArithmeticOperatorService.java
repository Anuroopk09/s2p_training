package com.example.S2P.operators.service;

import org.springframework.stereotype.Service;

@Service
public class ArithmeticOperatorService {

    public int performAddition(int a, int b) {
        int c = a + b;
        System.out.println("Addition: " + c);
        return c;
    }

    public int performSubtraction(int a, int b) {
        int s = a - b;
        System.out.println("Subtraction: " + s);
        return s;
    }

    public int performMultiplication(int a, int b) {
        int m = a * b;
        System.out.println("Multiplication: " + m);
        return m;
    }

    public double performDivision(int a, int b) {
        int c = a / b;
        return c;
    }

    public int performModulus(int a, int b) {
        int mod = a % b;
        System.out.println("Modulus: " + mod);
        return mod;
    }
}