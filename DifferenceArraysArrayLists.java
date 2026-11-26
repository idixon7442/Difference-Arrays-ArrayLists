import java.util.ArrayList;

public class DifferenceArraysArrayLists {

    public static void main(String[] args) {

        // ----- ARRAY -----
        // An array has a fixed size. I pick the size when I make it
        // and it can never get bigger or smaller.
        int[] bluey = new int[4];

        // I use [ ] with an index to put values in
        bluey[0] = 11;
        bluey[1] = 22;
        bluey[2] = 33;
        bluey[3] = 28;

        // Arrays use .length with no ( )
        System.out.println("Array size: " + bluey.length);

        // I use [ ] to read a value
        System.out.println("First value in array: " + bluey[0]);

        // Arrays can not add or remove spots.
        // bluey[4] = 44; would crash because there is no spot 4.

        System.out.print("Array values: ");
        for (int i = 0; i < bluey.length; i++) {
            System.out.print(bluey[i] + " ");
        }
        System.out.println();
        System.out.println();

        // ----- ARRAYLIST -----
        // An ArrayList can grow and shrink. I do not give it a size.
        // It holds objects, so I use Integer instead of int.
        ArrayList<Integer> dooley = new ArrayList<Integer>();

        // I use the add() method to put values in
        dooley.add(11);
        dooley.add(22);
        dooley.add(33);
        dooley.add(28);

        // ArrayLists use the size() method
        System.out.println("ArrayList size: " + dooley.size());

        // I use get() to read a value
        System.out.println("First value in ArrayList: " + dooley.get(0));

        // ArrayLists can remove a value and the list shrinks
        dooley.remove(1);   // takes out 22
        System.out.println("Size after remove: " + dooley.size());

        // ArrayLists can add more values and the list grows
        dooley.add(22);
        dooley.add(11);
        System.out.println("Size after adding 2 more: " + dooley.size());

        // An ArrayList can be printed all at once
        System.out.println("ArrayList values: " + dooley);
        System.out.println();

        // An ArrayList can also hold words
        ArrayList<String> monkey = new ArrayList<String>();
        monkey.add("Bluey");
        monkey.add("Dooley");
        monkey.add("Monkey");
        System.out.println("Word list: " + monkey);
    }
}
