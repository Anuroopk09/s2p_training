package com.example.S2P.functions.service;

import org.springframework.stereotype.Service;

@Service
public class GetMax {

    public int getMax(int a, int b) {
        if (a >= b) {
            return a;
        }
        return b;
    }


    public int getMaxFromThree(int a, int b, int c) {
        if (a >= b && a >= c) {
            return a;
        }
        if (b >= a && b >= c) {
            return b;
        }
        return c;
    }


    public int getMin(int a, int b) {
        if (a <= b) {
            return a;
        }
        return b;
    }

    public int getMinFromThree(int a, int b, int c) {
        if (a <= b && a <= c) {
            return a;
        }
        if (b <= a && b <= c) {
            return b;
        }
        return c;
    }
    public String screenFlag(int flag) {
        if (flag == 1) {
            return "Screen 1 Opened";
        }
        else if (flag == 2) {
            return "Screen 2 Opened";
        }
        else if (flag == 3) {
            return "Screen 3 Opened";
        }
        else {
            return "Invalid Screen";
        }
    }
    public String moveDora(int x, int y) {
        if (x == 0 && y == 1) {
            return "Move Down";
        } else if (x == 0 && y == -1) {
            return "Move Up";
        } else if (x == 1 && y == 0) {
            return "Move Right";
        } else if (x == -1 && y == 0) {
            return "Move Left";
        } else {
            return "Invalid Move";
        }
    }
}