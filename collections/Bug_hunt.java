package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Bug_hunt {
     public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {

            Integer num = iterator.next();

            if (num > 20) {
                iterator.remove();
            }
        }

        System.out.println(numbers);
        //or
        numbers.removeIf(num -> num > 20);
    }
    
}
