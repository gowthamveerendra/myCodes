package com.codes.www;

public class IsPalindrome {
    public static void main(String[] args) {
        int num= 13231;
        int rev=0;
        int temp=num;
        while(num!=0){
            int rem =num%10;
            rev=rev*10+rem;
            num=num/10;

        }if(rev==temp){
            System.out.println("num is palinddrome");
        }else
            System.out.println("not palindromee");
    }

}
