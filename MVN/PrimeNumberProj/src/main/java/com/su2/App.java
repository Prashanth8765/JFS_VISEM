package com.su2;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);

        /* 
        System.out.print("Enter a number :- ");
        int n=sc.nextInt();
        if(n<=1)
        {
            System.out.println(n+" is not a prime number");
        }
        else
        {
            if(checkPrime(n))
            {
                System.out.println(n+" is a prime number.");
            }
            else
            {
                System.out.println(n+" is not a prime number.");
            }
        }

        */

        System.out.print("Enter the 1st Number :- ");
        int s=sc.nextInt();
        System.out.print("Enter the 2nd Number :- ");
        int e=sc.nextInt();
        System.out.print("Prime Numbers are :- ");
        seive_prime(s,e);
    }
    public static boolean checkPrime(int n)
    {
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0) return false;
        }
        return true;
    }
    public static void seive_prime(int s,int e)
    {
        boolean[] arr=new boolean[e+1];
        Arrays.fill(arr,true);
        for(int i=2;i*i<=e;i++)
        {
            for(int j=i*i;j<=e;j+=i)
            {
                arr[j]=false;
            }
        }
        for(int i=s;i<=e;i++)
        {
            if(arr[i])
            {
                System.out.print(i+" ");
            }
        }
    }
}
// mvn exec:java "-Dexec.mainClass=com.su2.App"
