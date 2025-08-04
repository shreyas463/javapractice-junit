package com.example;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public float mul(float a, float b) {
        return a * b;
    }

    public double div(double a, double b) {
        if (b == 0)
            throw new IllegalArgumentException("Cannot divide by zero");
        return a / b;
    }
}
