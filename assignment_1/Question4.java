package assignment_1;

import java.util.Arrays;

public class Question4 {

    // Question 4: Reverse an array
    public static void reverseArray(int[] array) {

        int start = 0;
        int end = array.length - 1;

        while (start < end) {

            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original Array: " + Arrays.toString(numbers));

        reverseArray(numbers);

        System.out.println("Reversed Array: " + Arrays.toString(numbers));
    }
}