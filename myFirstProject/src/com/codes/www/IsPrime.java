package com.codes.www;

public class IsPrime {
    public static void main(String[] args) {
        int num =13;
       boolean isprime=true;
       if(num<=1){
        isprime=false;
       }else

        for(int i=2;i<num;i++){

        if(num % i == 0){
            isprime=false;
        }
            }
            System.out.println(isprime);
    }

}
