package functions.gitDemo;

import java.util.Scanner;

import functions.practice;
public class timing {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int rows=sc.nextInt();
int cols=sc.nextInt();
int numbers[][]=new int[rows][cols];
//input 
for(int i=0;i<rows;i++){
    for(int j=0;j<cols;j++){
        numbers[i][j]=sc.nextInt();
    }
    }
    //output
    for(int j=0;j<cols;j++){
        for(int i=0;i<rows;i++){
            System.out.print(numbers[i][j]+" ");
        }
    
    System.out.println();
}
}
}





   


