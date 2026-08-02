package functions;

import java.util.Scanner;

public class product {
    public static void printproduct(int a, int b) {
        int product=a*b;
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
        int b=sc.nextInt();
        System.out.println(" product of two numbers:" + (a*b));
        
    }
}
