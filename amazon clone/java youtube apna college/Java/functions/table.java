package functions;

import java.util.Scanner;

public class table {
    public static void printTable(int n) {
        int  num=1;

        for(int i=1;i<=10;i++){
            System.out.println(n+ "x"+i+"="+(n*i));
            num++;
        }
    }
    
    public static void main(String[] args) {
           Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        printTable(n);
    }
}
