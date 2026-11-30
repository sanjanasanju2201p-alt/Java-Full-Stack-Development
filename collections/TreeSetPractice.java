package collections;

import java.util.TreeSet;

public class TreeSetPractice {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();

           numbers.add(50);
           numbers.add(10);
           numbers.add(40);
           numbers.add(20);
           numbers.add(30);
           numbers.add(10);

System.out.println(numbers);


//Find the smallest value greater than or equal to a number
System.out.println(numbers.ceiling(25));



//Find the largest value less than or equal to a number
System.out.println(numbers.floor(25));


//Find the strictly greater value
System.out.println(numbers.higher(30));
    }
    
}
