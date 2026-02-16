package com.example.S2P.operators.service;

import org.apache.catalina.webresources.JarResource;
import org.springframework.stereotype.Service;

import java.sql.Array;

@Service
public class MathExtensionService {

    // Power (a^b)
    public double power(double a, double b)
    {
        return Math.pow(a, b);
    }

    // Square Root
    public double squareRoot(double a)
    {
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

    public double[] quadraticEquation(int a, int b, int c)
    {
        double[] arr1 = new double[2];

        double r1 = (-b + Math.sqrt(Math.pow(b, 2) - 4*a*c)) / (2*a);
        double r2 = (-b - Math.sqrt(Math.pow(b, 2) - 4*a*c)) / (2*a);

        arr1[0] = r1;
        arr1[1] = r2;

        return arr1;
    }
}