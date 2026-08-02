package functions;

import java.util.Scanner;

public class practices {
    public static void main(String[] args) {
     Scanner sc =new Scanner(System.in);
     int rows= sc.nextInt();
     int cols= sc.nextInt();
     int [][] numbers=new int[rows][cols];
     //input
     for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            numbers [i][j]=sc.nextInt();

        }
     }
//output'
int x=sc.nextInt();
for(int i=0;i<rows;i++){
    for(int j=0;j<cols;j++){
        if (numbers[i][j]==x) {
            System.out.print("x found at the location("+i+","+j+")");
            
        }
    }
}

     
            }

    
}
