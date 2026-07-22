/*Q20

Print Floyd's Triangle. */


package modulesecond;

import java.util.Scanner;

public class Question20 {
    public static void main(String[] args) {
        
        
        Scanner sc=new Scanner(System.in);
        int value=0;
int num=sc.nextInt();
for(int i=1;i<num;i++){
    System.out.println();
    for(int j=1;j<=i;j++){
        value=value+1;
System.out.print(value +" ");
    }
    
}
    }
}
