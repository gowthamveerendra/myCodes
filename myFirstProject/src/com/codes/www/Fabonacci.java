package com.codes.www;
//import java.util.*;;
public class Fabonacci {
    public static void main(String[] args) {
        int first=0;
        int second=1;
        
       // Scanner scanner = new Scanner(System.in);
       // 0 1 1 2 , 3 5 8 13 21 34
      System.out.println(first);
      System.out.println(second);
      for(int i=1;i<=8;i++){
        int next=0;
      next=first+second;
      System.out.println(next);
        first=second;
        second=next;
      }
    }

}
