package functions;

import java.util.Scanner;

public class greater {
    public static void printNumbers(int a, int b) {
        if(a>b){
            System.out.println("a is greater");
            return;
        }else{
            System.out.println(" b is greater");
            return;
        }
    }
    public static void main(String[] args) {
          Scanner sc =new Scanner(System.in);
          System.out.println("Enter first number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();
      printNumbers(a, b);
        sc.close();
    }
}
