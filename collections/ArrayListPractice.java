package collections;
import java.util.ArrayList;

public class ArrayListPractice {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        // 1. Add 5 students
        students.add("somu");
        students.add("ramu");
        students.add("lala");
        students.add("chinnu");
        students.add("papa");


        // 2. Print all students
        for(int i=0;i<students.size();i++){
            System.out.println(students.get(i));
        }


        // 3. Print the third student
        System.out.println(students.get(2));


        // 4. Remove one student
        students.removeLast();


        // 5. Check if Rahul exists
       System.out.println( students.contains("rahul"));


        // 6. Sort students
        students.sort(null);


        // 7. Replace one student using set()

        students.set(2,"chintu");
        for(int i=0;i<students.size();i++){
            System.out.println(students.get(i));
        }



    }
}
