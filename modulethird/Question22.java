/*Q22

Difference between

Call by value
Call by reference

Explain using Java examples. */


package modulethird;



public class Question22 {
    int x=2;
    int y=6;
    public static void main(String[] args) {
        Question22 obj=new Question22();
        System.out.println(obj.x);
        System.out.println(obj.y);
        swap(obj);
         System.out.println(obj.x);
        System.out.println(obj.y);
    //     //this is the eaxample of call by value as call by value does not make any changes
    //     int a=8;
    //     int b=10;
    //     System.out.println("Before swapping a="+a+"b="+b);
    //     swap(a,b);
    //     System.out.println("after swapping a="+a+"b="+b);

    // }
    // public static void swap(int a,int b){
    //     int t=a;
    //     a=b;
    //     b=t;
    //     // System.out.println("changes inside the methos only ");
    //     // System.out.println("after swapping a="+a+"b="+b);
     }
    //and here we are passing the reference so thechanges will be reflected in th original cop[ies so java does not allow this to prevent data modifiation 
    public static void swap(Question22 obj){
         int t=obj.x;
      obj.x=obj.y;
      obj.y=t;
    
}
    }
