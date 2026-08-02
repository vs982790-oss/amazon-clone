package functions;

import java.util.Scanner;

public class sum {
    public static void calculateSum(int a, int b) {
        int Sum=a+b;
        return ;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();                                 
        System.out.println("Sum of 2 numbers is :" + (a+b));
  }
        
    }

