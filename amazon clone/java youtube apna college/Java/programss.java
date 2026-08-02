import java.util.Scanner;

public class programss {
    public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  int marks=sc.nextInt();
  int input=1;
  do{
    if(marks>=90 && marks<=100){
        System.out.println("This is good");
    }
    else if(marks>=60 && marks<=89){
        System.out.println("this is alos good");
    }
    else if(marks>=0 && marks<=59){
        System.out.println("this is also good as well");
    }
input=sc.nextInt();
System.out.print("Want to contiue (yes (1) or no(0)");
    
  }while(input==1);
    }
}
