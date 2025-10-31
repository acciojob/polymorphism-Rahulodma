package com.driver;

public class Main {
    public static void main(String [] args){
        Product p=new Product();
        System.out.println(p.product(4,5));
        System.out.println((p.product(4,5,6)));
        System.out.println(p.product(2.3,3.3));
    }

}