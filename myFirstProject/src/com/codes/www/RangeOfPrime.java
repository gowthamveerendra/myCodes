package com.codes.www;

public class RangeOfPrime {
    public static void main(String[] args) {
        int from=2;
        int to=100;
        
    for(int prime=from;prime<=to;prime++){
       boolean isprime=true;
            for(int i=2;i<=prime/2;i++){
                if(prime%i==0){
                    isprime=false;
                    break;
                }
            }if(isprime){
                System.out.println(prime);
            }
        }    
        
    }
            
    }


