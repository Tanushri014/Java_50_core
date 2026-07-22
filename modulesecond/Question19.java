/*Q19

Print star patterns

*
**
***
****
*****
*****
****
***
**
*
    *
   ***
  *****
 *******
********* */



package modulesecond;

import java.util.Scanner;

public class Question19 {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
for(int i=1;i<num;i++){
    System.out.println();
    for(int j=1;j<=i;j++){
System.out.print("*");
    }
    
}


for(int i=num;i>1;i--){
    System.out.println();
    for(int j=1;j<=i;j++){
System.out.print("*");
    }
    
}

System.out.println();
for(int i=0;i<num;i++){
    System.out.println();
    for(int j=0;j==i%2;j++){
        if(j==i%2){
            System.out.println("*");
            break;
        }
System.out.print(" ");
    }
    
}





    }
}
