package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListMethod {

    public static void main(String[] args) {

        ArrayList<Integer> a3 = new ArrayList<>();

        a3.add(10);
        a3.add(45);
        a3.add(96);
        a3.add(20);
        a3.add(67);

        // indexOf()
        System.out.println("Index of 20 : " + a3.indexOf(20));

        // isEmpty()
        System.out.println("Is ArrayList empty : " + a3.isEmpty());

        // toArray()
        Object[] arr = a3.toArray();
        System.out.println("Array using toArray() : " + Arrays.toString(arr));

        // subList()
        System.out.println("SubList (2 to 4) : " + a3.subList(2, 4));

        // size()
        System.out.println("Size of ArrayList : " + a3.size());

        // clone()
        ArrayList<Integer> copy = (ArrayList<Integer>) a3.clone();
        System.out.println("Cloned ArrayList : " + copy);

        // lastIndexOf()
        System.out.println("Last index of 67 : " + a3.lastIndexOf(67));

        // contains()
        System.out.println("96 is available : " + a3.contains(96));
        System.out.println("91 is available : " + a3.contains(91));

        // clear()
        a3.clear();
        System.out.println("After clear ArrayList : " + a3);

        // isEmpty after clear
        System.out.println("Is ArrayList empty after clear? : " + a3.isEmpty());
    }
}