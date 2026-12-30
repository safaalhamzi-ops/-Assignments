package assignment_1;

import java.util.Arrays;

public class Question2 {

    // Question 2: Remove a random element from an array
    public static int[] removeRandomElement(int[] array) {

        if (array.length == 0) {
            return array;
        }

        int randomIndex = (int) (Math.random() * array.length);

        int[] newArray = new int[array.length - 1];

        for (int i = 0, j = 0; i < array.length; i++) {
            if (i != randomIndex) {
                newArray[j++] = array[i];
            }
        }

        return newArray;
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original Array: " + Arrays.toString(numbers));

        int[] result = removeRandomElement(numbers);

        System.out.println("Array after removing random element: "
                + Arrays.toString(result));
    }
}