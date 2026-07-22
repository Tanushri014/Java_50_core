


package modulesecond;
import java.util.Scanner;
/*print multiplication table of any number  */

public class Question11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(i +"*"+num+"="+num*i);
        }

    }
}
