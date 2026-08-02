package functions;

import java.util.Scanner;

public class practice {
    public static void printisPrime(int n) {
        if(n <= 1){
            System.out.println("not prime");
            return;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                System.out.println("not prime");
                return;
            }
        }
            System.out.println("prime");
        }
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your number");
        int n=sc.nextInt();
        printisPrime(n);
        sc.close();
    }
}
