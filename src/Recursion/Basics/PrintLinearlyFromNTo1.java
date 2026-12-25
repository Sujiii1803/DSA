package Recursion.Basics;
import java.util.Scanner;

public class PrintLinearlyFromNTo1{
    public static void print(int n){
          if( n < 1 ){
            return;
          }
          System.out.print(n + " ");
          print(n-1);
    }
    public static void printUsingBackTrack(int i,int n){
        if( i > n){
            return;
        }
        printUsingBackTrack(i + 1,n);
        System.out.print(i + " ");
    }
    public static void main( String[] args ){
        Scanner sc = new Scanner( System.in );
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        print(n);
        System.out.println();
        printUsingBackTrack(1,n);

    }
}