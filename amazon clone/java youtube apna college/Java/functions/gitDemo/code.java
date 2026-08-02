package functions.gitDemo;

import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

import functions.butter;
import functions.index;
import functions.product;

public class code {
public static void printSum(int n) {
    int sum=0;
    for(int i=1;i<=n;i++){
        if (i%2 !=0) {
            sum=sum+i;
        }
    }
        System.out.println(sum);
        return;
    }


public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
  printSum(n);
}
}




 
    