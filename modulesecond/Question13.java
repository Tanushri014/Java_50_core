/*Q13

Generate Fibonacci series up to N terms.

Interview Follow-up:

Which approach is better for very large N?
 */





package modulesecond;
import java.util.Scanner;
public class Question13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
        int first_numbe=0;
int second_number=1;
System.out.println(first_numbe);
System.out.println(second_number);

//dummy state for previous and next number 
for(int i=1;i<n;i++){
    if(n==2){
        return;
    }
    int third_number=first_numbe+second_number;

System.out.println(third_number);
first_numbe=second_number;
second_number=third_number;
}

    }
    
}
