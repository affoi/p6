package com.example;

public class App 
{
    public static void main( String[] args )
    {
        int a = 1;
        int b = 3;
        App ob = new App();
        int res = ob.sum(a, b);
        System.out.println("Sum is :" + res);
        System.out.println("Application executed successfully!");
    }
    int sum(int m, int n){
        return m+n;
    }
}
