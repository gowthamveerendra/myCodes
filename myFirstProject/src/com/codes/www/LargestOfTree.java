package com.codes.www;

public class LargestOfTree {
    public static void main(String[] args) {
        int a=633;
        int b=534;
        int c=633;
        int max;
        max=(a>b)?((a>c)?a:c):((b>c)?b:c);
        System.out.println(max);
    }

}
