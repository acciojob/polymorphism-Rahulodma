package com.driver;

public class Product {
    public int x;
    public int y;
    public int z;

    public int product(int x, int y) {
        return x*y;
    }
    public int product(int x, int y, int z) {
        return x*y*z;
    }
    public double product(double x, double y) {
        return x*y;
    }
}
