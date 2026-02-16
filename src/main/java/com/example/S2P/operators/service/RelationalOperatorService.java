package com.example.S2P.operators.service;

import org.springframework.stereotype.Service;

@Service
public class RelationalOperatorService {
    public boolean isGreater(int a, int b){
        return a>b;
    }
    public boolean isLess(int a, int b){
        return a<b;
    }
    public boolean isGreaterOrEqual(int a, int b){
        return a>=b;
    }
    public boolean isEqual(int a, int b){
        return a==b;
    }
    public boolean isNotEqual(int a, int b){
        return a!=b;

    }

    public boolean isLessOrEqual(int a, int b)
    {
        return a <= b;
    }
}
