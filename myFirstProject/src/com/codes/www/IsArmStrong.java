package com.codes.www;

public class IsArmStrong {
    public static void main(String[] args) {
        int num=123;
        int armstrong=num;
         int temp=num;
        int count=0;
        int sum=0;
        while (num!=0) {
            count++;
            num=num/10;   
        }
        while (temp>0) {
            int lastDigit= temp%10;
             sum += Math.pow(lastDigit, count);
             temp=temp/10;
        }if(sum==armstrong){
            System.out.println("given number is armstrong");
        }else
            System.out.println("not armstrong");
       
       
    }


}
