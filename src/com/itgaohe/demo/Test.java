package com.itgaohe.demo;

import java.math.BigDecimal;

public class Test {
    public static void main(String[] args) {
        int int1 = 10;
        long long1 = int1; //int可以转换成long 安全 int<long

        long long2 = 1000l;
        int int2 = (int) long2; //强制类型转换 可能会有数据丢失

        double d1 = 3.14;
        int int3 = (int) d1;
        System.out.println(int3);

        class animal {}
        class dog extends animal {};
        dog dog1 = new dog();
        animal animal1= dog1; //自动向上转型

        System.out.println(0.05 + 0.01);

        BigDecimal b1 = new BigDecimal("0.1");
        BigDecimal b2 = new BigDecimal("0.2");
        BigDecimal bigDecimal3 = b1.add(b2);
        BigDecimal bigDecimal4 = b1.multiply(b2);
        System.out.println("bigDecimal3:"+bigDecimal3); //0.3
        System.out.println("bigDecimal4:"+bigDecimal4); //0.02

        Integer i = 10;//装箱
        int int4 = i;//拆箱

        int int5 = 10;
        Integer i1 = int5;//装箱 - 赋值

        show(3);//3 -> intrger 自动装箱
        int int6 = show(3);//拆箱
    }

    public static Integer show(Integer integer){
        System.out.println("integer:"+integer);
        return integer;
    }
}

