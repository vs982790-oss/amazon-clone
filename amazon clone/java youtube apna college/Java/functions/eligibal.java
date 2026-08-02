package functions;

import java.util.Scanner;

public class eligibal {
    public static void printAge(int age) {
    if(age >18){
        System.out.println(" person is eligibal to vote");
        return;

    }else{
        System.out.println("person don't eligibal to vote");
        return;
    }
}
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter age");
     int age =sc.nextInt();
     printAge(age);
    }
}
