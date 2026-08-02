package functions;

import java.util.Scanner;

public class evennumbers {
    public static void printisEven(int n) {
        int sum=0;
        for(int i=1;i<=n;i++){
            if(i%2==0){
             sum=sum+i;
            }
        }
        System.out.println("sum of even numbers ="+ sum);
    }
    public static void main(String[] args) {
           Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        printisEven(n);
        
  
    }
}
