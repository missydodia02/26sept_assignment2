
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
