package functions;

import java.util.Scanner;

public class stringss {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        //concatenation concatenation
        String firstname ="tony";
        String lastname ="stark";
        String fullName ="firstName" +"@"+"lastname";
        System.out.println(fullName.length());
        //charAt 
        for(int i=0;i<fullName.length();i++){
            System.out.println(fullName.charAt(i));
        }
    }
}
