package com.codes.www;

public class FactOfNum {
    public static void main(String[] args) {
        int num=5;
        //5=5*4*3*2*1=
        int sum=1;
        for(int i=num;i>0;i--){
            sum=sum*i;
        }System.out.println(sum);
    }

}
