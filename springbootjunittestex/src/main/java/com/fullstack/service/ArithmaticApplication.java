package com.fullstack.service;

public class ArithmaticApplication {

    public static void main(String[] args) {
        ArithmaticApplication arithmaticApplication = new ArithmaticApplication();

        System.out.println("Addition Result : "+arithmaticApplication.add(4,5));
        System.out.println("Subtraction Result : "+arithmaticApplication.subtract(4,5));
        System.out.println("Multiplication Result : "+arithmaticApplication.multiplay(5F, 5F));
        System.out.println("Division Result : "+arithmaticApplication.divide(4.1,5));


    }
   public int add(int n1, int n2){
        return  n1+n2;
    }

    public int subtract(int n1, int n2){
        return  n1-n2;
    }

    public float multiplay(float n1, float n2){
        return  n1*n2;
    }

    public double divide(double n1, double n2){
        return  n1/n2;
    }
}


