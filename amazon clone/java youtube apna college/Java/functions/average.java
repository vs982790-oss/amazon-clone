package functions;

import java.util.Scanner;

public class average {
    public static void printAverage(int a,int b, int c) {
        int average=(a+b+c)/3;
        System.out.println("Average ="+average);
        }
    public static void main(String[] args) {
               Scanner sc = new Scanner(System.in);
System.out.println("Enter first number");
int a=sc.nextInt();
System.out.println("Enter second number");
int b=sc.nextInt();
System.out.println("Enter third number");
int c=sc.nextInt();
printAverage(a, b, c);
    }
}
