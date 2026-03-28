//6.5
import java.util.Arrays;

public class ArraySortAndCalculate {
    public static void main(String[] args) {
        int[] myArray = {1789, 2035, 1899, 1456, 2013};
        
        // In mang ban dau
        System.out.println("Original array: " + Arrays.toString(myArray));
        
        // Sap xep
        Arrays.sort(myArray);
        System.out.println("Sorted array: " + Arrays.toString(myArray));
        
        // Tinh tong va trung binh
        int sum = 0;
        for (int i = 0; i < myArray.length; i++) {
            sum += myArray[i];
        }
        
        double average = (double) sum / myArray.length;
        
        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average value: " + average);
    }
}