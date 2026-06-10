package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //Recursion Assignments
//        1. Develop a Java program to print the numbers from 1 to 'n'.
//        2. Develop a Java program to countDown(int n) the given number?
//                3. Develop a Java program to find the sum of 'n' numbers?
//                4. Develop a Java program to find the sum between 'n' and 'm'?
//                5. Develop a Java program to the sum of the digits of a number?
//                6. Develop a Java program to reverse a string without using string inbuilt function?
//                7. Develop a Java program to find the fibonacci series of 'n' terms?
//                8. Develop a Java program to find the factorial of a given number?
//        9. Develop a Java program to find the minimum number in an array?
//        10. Develop a Java program to find the number of even numbers in an array?




        System.out.print("Enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        //printN(1,n);
        //countDown(n);
        //System.out.println(sumOfN(n));
//        System.out.print("Enter m:");
//        int m = sc.nextInt();
//        System.out.println(sumBtn(n,m));
        //System.out.println(sumOfDigits(n));

//        System.out.print("Enter string to reverse:");
//        String s = sc.nextLine();
//        System.out.println( reverse(s));

        //for(int i=0;i<n;i++)
          //  System.out.print(fibonnaci(i) +" ");
        //System.out.println(factorial(n));
        System.out.println("Enter the array numbers");
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
            arr[i] = sc.nextInt();
        //System.out.println(minNum(arr,0));
        System.out.println(evenCount(arr,0));
        sc.close();
    }
    // 1. Develop a Java program to print the numbers from 1 to 'n'.
    public static void printN(int i,int n)
    {
        if(i > n)
            return;
        System.out.print(i +" ");
        printN(++i,n);
    }
    // 2. Develop a Java program to countDown(int n) the given number?
    public static void countDown(int n)
    {
        if(n <= 0)
            return;
        System.out.print(n +" ");
        countDown(--n);
    }
    // 3. Develop a Java program to find the sum of 'n' numbers?
    public static int sumOfN(int n)
    {
        if(n == 0)
            return 0;
        return n + sumOfN(--n);
    }
    //4. Develop a Java program to find the sum between 'n' and 'm'?
    public static int sumBtn(int n,int m)
    {
        if(n > m)
            return 0;
        return n + sumBtn(++n,m);
    }
    //5. Develop a Java program to the sum of the digits of a number?
    private static int sumOfDigits(int n) {
        if(n == 0)
            return 0;
        return n%10 + sumOfDigits(n/10);
    }
    //6. Develop a Java program to reverse a string without using string inbuilt function?
    private static String reverse(String s)
    {
        if(s.isEmpty())
            return s;
        return s.charAt(s.length()-1) + reverse(s.substring(0,s.length()-1));
    }

    //7. Develop a Java program to find the fibonacci series of 'n' terms?
    private static int fibonnaci(int n) {
        if(n <= 1)
            return 1;
        return fibonnaci(n-1) + fibonnaci(n-2);
    }

    //8. Develop a Java program to find the factorial of a given number?
    private static int factorial(int n)
    {
        if(n <= 1)
            return 1;
        return n * factorial(--n);
    }

    // 9. Develop a Java program to find the minimum number in an array?
    private static int minNum(int[] arr,int n)
    {
        if(n == 0)
            return arr[0];
        return Math.min(arr[n - 1], minNum(arr,n-1));
    }

    //10. Develop a Java program to find the number of even numbers in an array?
    private static int evenCount(int[] arr,int i)
    {
        if(i >= arr.length)
            return 0;
        if(arr[i] % 2 == 0)
            return 1 + evenCount(arr,++i);
        else
            return evenCount(arr,++i);
    }
    private static int division(int dividend,int divisor)
    {
        if(divisor == 1)
            return divisor;
        return dividend - division(dividend,--divisor);
    }
}