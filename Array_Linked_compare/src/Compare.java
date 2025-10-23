// Adding elements at the end and Deleting elements from the end
// So ------
// Insertion → ArrayList faster
// Deletion → LinkedList faster
    
import java.util.ArrayList;
import java.util.LinkedList;

class A {

    // ArrayList insertion
    void showArrayInsert(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        long end = System.nanoTime();
        System.out.println("ArrayList insert " + n + " items: " + (end - start) + " ns");
    }

    //LinkedList insertion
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

    // ArrayList deletion
    void showArrayDelete(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        long start = System.nanoTime();
        for (int i = n - 1; i >= 0; i--) {
            list.remove(i);
        }
        long end = System.nanoTime();
        System.out.println("ArrayList delete " + n + " items: " + (end - start) + " ns");
    }

    //  LinkedList deletion
    void showLinkedDelete(int n) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        long start = System.nanoTime();
        for (int i = n - 1; i >= 0; i--) {
            list.remove(i);
        }
        long end = System.nanoTime();
        System.out.println("LinkedList delete " + n + " items: " + (end - start) + " ns");
        System.out.println();
        System.out.println();
    }
}

public class Compare {
    public static void main(String[] args) {
        A a1 = new A();

        int[] sizes = {10000, 50000, 100000};

        for (int i = 0; i < sizes.length; i++) {
            int n = sizes[i];
            System.out.println("------------"+ n + " elements---------------");
            System.out.println();
            a1.showArrayInsert(n);
            a1.showLinkedInsert(n);
            a1.showArrayDelete(n);
            a1.showLinkedDelete(n);
            
        }
    }
}

// Sample op
// ------------10000 elements---------------

// ArrayList insert 10000 items: 2440800 ns
// LinkedList insert 10000 items: 1810400 ns

// ArrayList delete 10000 items: 1118400 ns
// LinkedList delete 10000 items: 1859200 ns


// ------------50000 elements---------------

// ArrayList insert 50000 items: 4945000 ns
// LinkedList insert 50000 items: 4270800 ns

// ArrayList delete 50000 items: 2028500 ns
// LinkedList delete 50000 items: 1865500 ns


// ------------100000 elements---------------

// ArrayList insert 100000 items: 5725500 ns
// LinkedList insert 100000 items: 5205000 ns

// ArrayList delete 100000 items: 591600 ns
// LinkedList delete 100000 items: 1921000 ns





