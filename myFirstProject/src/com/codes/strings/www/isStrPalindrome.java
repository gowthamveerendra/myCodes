package com.codes.strings.www;

public class isStrPalindrome {
    public static void main(String[] args) {
        String str="madama";
        String rev="";
        String temp =str;
        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
            
        }if(rev.equals(temp)){
                System.out.println(temp+" :is palindrom");
            } else{
                System.out.println(temp+" : is not palindrome");
            }

    }

}
