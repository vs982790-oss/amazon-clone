import java.util.Scanner;

import javax.rmi.ssl.SslRMIClientSocketFactory;
import javax.swing.text.html.StyleSheet;

public class pyramid {

public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
int n=5;
for(int i=0;i<n;i++){
    for(int j=0;j<n-i-1;j++){
        System.out.print(" ");
    }
    int num=1;
    for(int j=0;j<=i;j++){
System.out.print(j+"");
num=num*(i-j)/(j+1);
    }
    System.out.println();
}
}
}



    