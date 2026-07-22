package modulesix;

import java.util.HashSet;

import java.util.LinkedHashSet;
import java.util.TreeSet;

/*Q47

Store duplicate numbers in

HashSet

LinkedHashSet

TreeSet

Observe outputs and explain. */
public class Question47 {
    public static void main(String[] args) {
        HashSet <Integer> hs=new HashSet<>();
       LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
TreeSet<Integer> ts = new TreeSet<>();

        hs.add(20);
hs.add(10);
hs.add(30);
hs.add(20);
hs.add(10);

lhs.add(20);
lhs.add(10);
lhs.add(30);
lhs.add(20);
lhs.add(10);

ts.add(20);
ts.add(10);
ts.add(30);
ts.add(20);
ts.add(10);

System.out.println("HashSet: " + hs);
System.out.println("LinkedHashSet: " + lhs);
System.out.println("TreeSet: " + ts);
    }
    
}
/*Collection	    Duplicates          	Order
HashSet	        ❌ Not allowed	            ❌ No insertion order
LinkedHashSet	❌ Not allowed	            ✅ Maintains insertion order
TreeSet	        ❌ Not allowed	            ✅ Stores elements in sorted (ascending) order

Why are duplicates not stored in a Set?

A Set is designed to store only unique elements. If a duplicate is added, it is ignored. */