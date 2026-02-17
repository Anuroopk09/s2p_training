package com.example.S2P.functions.service;

public class GetMaxService
{
    public int getMax(int a, int b)
    {
        if (a > b)
        {
            return a;
        }
        else
        {
            return b;
        }
    }
    public int getMaxThree(int a, int b, int c)
    {
        if (a > b && a > c)
        {
            return a;
        }
        else if (b > a && b > c)
        {
            return b;
        }
        else
        {
            return c;
        }
    }

    public int getMin ( int a, int b)
    {
        if (a < b)
        {
            return a;
        }
        else
        {
            return b;
        }
    }

    public int getMinThree ( int a, int b, int c)
    {
        if (a < b && a < c) {
            return a;
        } else if (b < a && b < c) {
            return b;
        } else {
            return c;
        }
    }

    public String screenFlag ( int flag)
    {
        if (flag == 1) {
            return "Screen 1 opened";
        } else if (flag == 2) {
            return "Screen 2 opened";
        } else if (flag == 3) {
            return "Screen 3 opened";
        } else {
            return "Invalid";
        }
    }

    public String moveDora ( int x, int y)
    {
        if (x == 0 && y == 1) {
            return "Move Up";
        } else if (x == 0 && y == -1) {
            return "Move Down";
        } else if (x == 1 && y == 0) {
            return "Move Right";
        } else if (x == -1 && y == 0) {
            return "Move Left";
        } else {
            return "Invalid number";
        }
    }
}

