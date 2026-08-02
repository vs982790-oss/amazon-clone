package functions;

import java.util.Scanner;

public class hollo {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=5;
//upper half
int num=1;
//upper Half
for(int i=0;i<n;i++){
    for(int j=1;j<n-i-1;j++){
        System.out.print(" ");
    }
    for(int j=0;j<=i;j++){
      
       System.out.print(num+" ");
        num =num*(i-j)/(j+1);
    }
    System.out.println();
}
    }
}