package hust.soict.dsai.lab01;

import java.util.Arrays;

public class ArraySortAndCalculate {
    public static void main(String[] args) {
        int[] myArray = {1789, 2035, 1899, 1456, 2013};
        

        System.out.println("Original array: " + Arrays.toString(myArray));
        

        Arrays.sort(myArray);
        System.out.println("Sorted array: " + Arrays.toString(myArray));
        

        int sum = 0;
        for (int i = 0; i < myArray.length; i++) {
            sum += myArray[i];
        }
        
        double average = (double) sum / myArray.length;
        
        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average value: " + average);
    }
}
