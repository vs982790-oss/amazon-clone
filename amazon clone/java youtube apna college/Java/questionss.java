public class questionss {
    public static void main(String[] args) {
        int n=5;
        int j;
        for( int i=1;i<=n;i++){
            for(  j=1;j<=i;j++){
             if (j==1||j==i) {
                
             

                //      System.out.print(" ");
                     System.out.print("*");
             }
    
                
                else{
                    System.out.print(" ");
                }
        }
            int spaces=2*(n-i);
            for( j=1;j<=spaces;j++){
System.out.print(" ");
            }
            // else{
            //         System.out.print(" ");
            //     }
             int  odd=i*j;
            for( j=1;j<=i;j++){
                if ( j==1||i==1){
                System.out.print("*");
            }
              else{
                    System.out.print(" ");
                }
            
        }
            System.out.println();
        }
         for( int i=n;i>=1;i--){
            
            for(  j=1;j<=i;j++){
                if ( j==1||i==i){

                //      System.out.print(" ");
                     System.out.print("*");
                
       
                }
                else{
                    System.out.print(" ");
                }
        }
            int spaces=2*(n-i);
            for( j=1;j<=spaces;j++){
System.out.print(" ");
            }
            // else{
            //         System.out.print(" ");
            //     }
             int  odd=i*j;
            for( j=1;j<=i;j++){
                if ( j==1||i==n||i+j==4||i+j==8||i+j==6){
                System.out.print("*");
            }
              else{
                    System.out.print(" ");
                }
            
        }
//          for(int i=n;i>=1;i--){
//             for(int j=1;j<=i;j++){
//         System.out.print("*");
//             }
//             int spaces=2*(n-i);
//             for(int j=1;j<=spaces;j++){
// System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();

System.out.println();
    }
        }
    }
    



