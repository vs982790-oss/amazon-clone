package functions;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    System.out.println("Enter op(+,-,*,%,/)");
    char op=sc.next().charAt(0);
    double result;
    switch (op) {
        case '+' :result=a+b;
        System.out.println("Result="+result);
        break;
        case '-' :result=a-b;
        System.out.println("Result="+result);
        break;
        case '*' :result =a*b;
        System.out.println("Result="+result);
        break;
        case '/' :result=a/b;
        System.out.println("Result="+result);
        break;
        case '%' :result=a%b;
        System.out.println("Result="+result);
        break;
        default:System.out.println("Invalid operator");
        break;

    }
}

              }
    

