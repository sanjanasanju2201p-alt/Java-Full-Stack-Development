package collections;

import java.util.Comparator;
import java.util.TreeSet;
class Student{
    int id;
    int marks;
    String name;
    Student(int id,String name,int marks){
        this.id=id;
        this.marks=marks;
        this.name=name;
    }
       @Override
    public String toString() {
        return name + " - " + marks;
    }
}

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
    
    // object of student class
     Comparator<Student> comparator = (s1, s2) -> {

            // Sort marks in descending order
            int result = Integer.compare(s2.marks, s1.marks);

            // If marks are equal, sort by name
            if (result == 0) {
                result = s1.name.compareTo(s2.name);
            }

            // If name and marks are equal, sort by ID
            if (result == 0) {
                result = Integer.compare(s1.id, s2.id);
            }

            return result;
        };

        TreeSet<Student> students = new TreeSet<>(comparator);
    students.add(new Student(1, "Aman", 85));
        students.add(new Student(2, "Rahul", 95));
        students.add(new Student(3, "Priya", 95));
        students.add(new Student(4, "Sanjana", 72));

    for (Student s : students) {
            System.out.println(s);
        }

    }
}
