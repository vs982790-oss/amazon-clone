package functions;

import java.nio.channels.ScatteringByteChannel;
import java.util.Scanner;

import javax.sound.midi.SysexMessage;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import javax.swing.text.html.StyleSheet;

public  class program {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
int size=sc.nextInt();
int numbers[]=new int[size];
for(int i=0;i<size;i++){
    numbers[i]=sc.nextInt();
}
boolean isAsending=true;
for(int i=0;i<numbers.length;i++){
    if (numbers[i]>numbers[i+1]) {
        isAsending=false;
    }
}
if (isAsending) {
    System.out.println("The array is sorted in asending order");
}else{
    System.out.println("This array is not sorted in asending order");
}
}

}


















    
  
  




   
    

  
  


