package Recursion.Basics;

import java.util.Scanner;

public class PrintNTimes {
    public static void Print(int n){
        //Base Case
        if( n == 0){
            return;
        }
        System.out.print("Suji" + " ");
        Print( n - 1 );

    }
    public static void main( String[] args ) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        Print(n);
    }
}
