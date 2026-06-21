package com.example;

import org.junit.Test;
import org.junit.Assert;

public class AppTest{
    @Test
    public void testAdd(){
        int a = 1;
        int b = 3;
        App ob = new App();
        int res = ob.sum(a, b);
        System.out.println("Sum is :" + res);
        Assert.assertEquals(4, res);
    }
}