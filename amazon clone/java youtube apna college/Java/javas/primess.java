package javas;

import java.util.Scanner;

public class primess  {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean isPrime=true;
        for(int i=2;i<=n/2;i++){
            isPrime=false;

        }
        if (isPrime) {
            if (n==1) {
                System.out.println("this is neither a prime number nor a composite number");
            }else{
                System.out.println("this is a prime number");
            }
        }else{
            System.out.println("This is not a prime number");
        }
    }
}
