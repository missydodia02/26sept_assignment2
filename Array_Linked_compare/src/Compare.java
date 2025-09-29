
import java.util.ArrayList;
import java.util.LinkedList;

class A {

    // method to test ArrayList insertion
    void showArrayInsert(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        long start = System.nanoTime(); // time before insert
        for (int i = 0; i < n; i++) {
            list.add(i); // insert element at end
        }
        long end = System.nanoTime();   // time after insert
        System.out.println("ArrayList insert " + n + " items: " + (end - start) + " ns");
        
    }

    // method to test LinkedList insertion
    void showLinkedInsert(int n) {
        LinkedList<Integer> list = new LinkedList<>();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        long end = System.nanoTime();
        System.out.println("LinkedList insert " + n + " items: " + (end - start) + " ns");
        System.out.println();
    }
}

public class Compare {
    public static void main(String[] args) {
        A a1 = new A(); // create object of class A

        // test with 10k, 50k, 100k
        a1.showArrayInsert(10000);
        a1.showLinkedInsert(10000);

        a1.showArrayInsert(50000);
        a1.showLinkedInsert(50000);

        a1.showArrayInsert(100000);
        a1.showLinkedInsert(100000);
    }
}

