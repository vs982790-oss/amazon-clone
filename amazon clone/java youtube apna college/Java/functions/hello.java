package functions;

import java.util.Scanner;

public class hello {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int size =sc.nextInt();
int numbers[]=new int[size];

//input 

// for(int i=0;i<size;i++){
//     numbers[i]=sc.nextInt();

// }
// //output \
// int max =Integer.MIN_VALUE;
// int min=Integer.MAX_VALUE;

// int x=sc.nextInt();
// for(int i=0;i<numbers.length;i++){
//     if (numbers[i]<min) {
//         min =numbers[i];
//     }
//     if (numbers[i]<max) {
//         max=numbers[i];
//     }
    
//     }
//          System.out.println("Largest number is:"+max);
//           System.out.println("Smallest number is:"+min);
for(int i=0;i<size;i++){
    numbers[i]=sc.nextInt();

}
boolean isAsending =true;

//outer
for(int i=0;i<numbers.length-1;i++){
    if (numbers[i]>numbers[i+1]) {//this is a conditions for desending conditions
       isAsending=false;


        
    }
}
if (isAsending) {
System.out.println("this array is sorted in ascending order");
    
} else{
    System.out.println(" the array is not sorted in ascending order");
}

    }
   
}
    

