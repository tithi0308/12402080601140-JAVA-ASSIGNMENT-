import java.util.*;

public class ass2que3 {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Aman");
        students.add("Sarthak");

        System.out.println("ArrayList (Student Names): " + students);

        HashMap<Integer, String> studentMap = new HashMap<>();

        studentMap.put(101, "Rahul");
        studentMap.put(102, "Aman");
        studentMap.put(103, "Sarthak");

        System.out.println("HashMap (Student Records): " + studentMap);

        System.out.println("Student with ID 102: " + studentMap.get(102));

        studentMap.put(102, "Aman Patel");
        System.out.println("Updated Record: " + studentMap);

        studentMap.remove(101);
        System.out.println("After Deletion: " + studentMap);

        TreeMap<Integer, String> sortedMap = new TreeMap<>(studentMap);

        System.out.println("TreeMap (Sorted Records): " + sortedMap);
    }
}
