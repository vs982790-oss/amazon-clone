import java.util.Scanner;

public class practicess {
    public static double printArea(int r) {
     return Math.PI*r*r;


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        double result=printArea(r);
        System.out.println(result);
        printArea(r);
    }
}
