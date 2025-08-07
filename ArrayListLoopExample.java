import java.util.*;

public class ArrayListLoopExample {
    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<Integer>();
        a1.add(1);
        a1.add(3);
        a1.add(5);
        a1.add(7);
        a1.add(9);
        a1.remove(2);
        System.out.println("Using Advanced for loop");
        for (Integer num : a1) {
            System.out.println(num);
        }
    }
}
