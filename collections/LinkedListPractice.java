package collections;

import java.util.LinkedList;

public class LinkedListPractice {
    public static void main(String[] args) {

        LinkedList<String> tasks = new LinkedList<>();

        // Add 5 tasks
        tasks.add("writing");
        tasks.add("read");
        tasks.add("play");
        tasks.add("music");
        tasks.add("coding");



        // Add one at the beginning
        tasks.addFirst("running");


        // Add one at the end
        tasks.addLast("revise");


        // Remove the first task
        tasks.removeFirst();


        // Print final list
        System.out.println(tasks);


        // Queue operations
        // offer()
        tasks.offer("task1");
        tasks.offer("task2");
        tasks.offer("task3");

        // peek()
        System.err.println(tasks.peek());
        // poll()
        tasks.poll();
        System.err.println(tasks);
}
}