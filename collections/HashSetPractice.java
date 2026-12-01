package collections;
import java.util.*;

public class HashSetPractice {
    public static void main(String[] args) {
       

        HashSet<String> names = new HashSet<>();

        names.add("Rahul");
        names.add("Sanjana");
        names.add("Ananya");
        names.add("Rahul");

        System.out.println(names.contains("Rahul"));
        System.out.println(names.size());

        names.remove("Ananya");

        System.out.println(names);
        // day 3 practice
        List<String> name = Arrays.asList(
    "Rahul", "Sanjana", "Rahul", "Aman", "Sanjana", "Priya"

);
HashSet<String> set = new HashSet<>();
set.addAll(name);
System.out.println(set);
// LinkedHashset
LinkedHashSet<String> a=new LinkedHashSet<>();
a.addAll(name);
System.out.println(a);



        
    }
}


