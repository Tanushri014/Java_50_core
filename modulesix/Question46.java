package modulesix;

import java.util.ArrayList;
import java.util.LinkedList;

/*Q46

Difference between

ArrayList-indexed 
dynamic sizing 


LinkedList-stores in the form of nodes.


Demonstrate insertion, deletion and traversal. */
public class Question46 {
    public static void main(String[] args) {
        ArrayList <Integer>al=new ArrayList<>();
        al.add(9);
       al.add(10);
al.add(20);
al.add(30);

        LinkedList<Integer> ll=new LinkedList<>();
        ll.add(9);
        ll.add(10);
ll.add(20);
ll.add(30);

System.out.println("ArrayList:");

for(Integer num : al){
    System.out.println(num);
}

System.out.println("LinkedList:");

for(Integer num : ll){
    System.out.println(num);
}
    }
    
}
/*| ArrayList                                                                | LinkedList                                                        |
| ------------------------------------------------------------------------ | ----------------------------------------------------------------- |
| Uses a dynamic array internally.                                         | Uses doubly linked nodes internally.                              |
| Fast random access using index (`get()`).                                | Slower random access.                                             |
| Insertion/deletion in the middle is slower because elements are shifted. | Insertion/deletion is faster because only node links are updated. |
| Less memory overhead.                                                    | More memory overhead due to storing links (previous and next).    |
 */

/*Why is ArrayList faster for searching?

Because elements are stored in contiguous memory, so accessing an element by index is O(1).

Why is LinkedList better for insertion and deletion?

Because it only updates the links between nodes and doesn't need to shift elements, making insertion/deletion O(1) (when the node position is known). */