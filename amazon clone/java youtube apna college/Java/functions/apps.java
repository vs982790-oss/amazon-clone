package functions;

import java.util.Scanner;

import javax.sound.midi.SysexMessage;

public class apps {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       int n=5;
       //upper Half
       for(int i=1;i<=n;i++){
        //Left Wing
        for(int j=1;j<=i;j++){
            if (j==1||j==i) {
                System.out.print("*");
                
            }else{
                System.out.print(" ");
            }
        }
        //spaces
        for(int j=1;j<=2*(n-i);j++){
            System.out.print(" ");
        }
        for(int j=1;j<=i;j++){
            if (j==1||j==i) {
                System.out.print("*");
                
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
       }
              for(int i=n;i>=1;i--){
        //Left Wing
        for(int j=1;j<=i;j++){
            if (j==1||j==i) {
                System.out.print("*");
                
            }else{
                System.out.print(" ");
            }
        }
        //spaces
        for(int j=1;j<=2*(n-i);j++){
            System.out.print(" ");
        }
        for(int j=1;j<=i;j++){
            if (j==1||j==i) {
                System.out.print("*");
                
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
       }
    }
}