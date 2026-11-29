package collections;

import java.util.ArrayList;
import java.util.LinkedList;

public class PerformanceTest {

    public static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        int n = 100000;

        // Experiment A: Insert at index 0

        long startArray = System.nanoTime();

        for (int i = 0; i < n; i++) {
            arrayList.add(0, i);
        }

        long endArray = System.nanoTime();

        long arrayInsertTime = endArray - startArray;


        long startLinked = System.nanoTime();

        for (int i = 0; i < n; i++) {
            linkedList.add(0, i);
        }

        long endLinked = System.nanoTime();

        long linkedInsertTime = endLinked - startLinked;


        System.out.println("ArrayList insertion: " + arrayInsertTime);
        System.out.println("LinkedList insertion: " + linkedInsertTime);


        // Experiment B: Access index 50000, 10000 times

        long startArrayGet = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            arrayList.get(50000);
        }

        long endArrayGet = System.nanoTime();


        long startLinkedGet = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            linkedList.get(50000);
        }

        long endLinkedGet = System.nanoTime();


        System.out.println("ArrayList get: " +
                (endArrayGet - startArrayGet));

        System.out.println("LinkedList get: " +
                (endLinkedGet - startLinkedGet));
    
}
}
