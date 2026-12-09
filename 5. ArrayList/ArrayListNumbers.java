import java.util.ArrayList;
public class ArrayListNumbers {
    public static void main(String[] args) {
        ArrayList<Integer> integers = new ArrayList<>();

        integers.add(1);   
        integers.add(2);   
        integers.add(3); 

        System.out.println("List of Integers: " + integers);
        System.out.println("Element at index 1: " + integers.get(1));

        integers.remove(1);  
        System.out.println("After deletion: " + integers);

        integers.set(1, 5); 
        System.out.println("After update: " + integers);

        System.out.println("ArrayList size: " + integers.size());

        boolean hasValue = integers.contains(9);
        System.out.println("Has value 9? " + hasValue);

        System.out.println("Iterating through the list:");
        for (Integer values : integers) {
            System.out.println(values);
        }

        integers.clear();
        System.out.println("After clearing: " + integers);
    }
}
