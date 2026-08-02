package functions;

import java.util.Scanner;

public class even {
    public static void printisEven(int n) {
if(n%2==0){
    System.out.println("even ");
}else{
    System.out.println("n is not even");
}
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        printisEven(n);
        sc.close();
    }
}
