package algorithms.arrays;

public class SecondSmallestElement {
    public static void main(String[] args) {

        int[] arr = {2, 10, 4357, 8, 547, 138};

        if (arr.length < 2) {
            System.out.println("Array must contain at least 2 elements.");
            return;
        }

        int small = Integer.MAX_VALUE;
        int SecondSmallestElement = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < small) {
                SecondSmallestElement = small;
                small = arr[i];
            }
            else if (arr[i] < SecondSmallestElement && arr[i] != small) {
                SecondSmallestElement = arr[i];
            }
        }

        if (SecondSmallestElement == Integer.MAX_VALUE) {
            System.out.println("Second smallest element does not exist.");
        } else {
            System.out.println("Second smallest element = " + SecondSmallestElement);
        }
    }
}