import java.util.Scanner;

public class DataStructureTask {
    
    // Method to sort array using Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for(int i = 0; i < n-1; i++) {
            for(int j = 0; j < n-i-1; j++) {
                if(arr[j] > arr[j+1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Method to find 2nd smallest and 2nd largest
    public static void findSecondMinMax(int[] arr) {
        int n = arr.length;
        if(n < 2) {
            System.out.println("Not enough elements to find second min and max.");
            return;
        }

        int smallest = Integer.MAX_VALUE, secondSmallest = Integer.MAX_VALUE;
        int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;

        for(int num : arr) {
            // Smallest
            if(num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if(num < secondSmallest && num != smallest) {
                secondSmallest = num;
            }

            // Largest
            if(num > largest) {
                secondLargest = largest;
                largest = num;
            } else if(num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        System.out.println("Second Smallest: " + secondSmallest);
        System.out.println("Second Largest: " + secondLargest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        // Take input
        System.out.println("Enter 5 different numbers:");
        for(int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        // Sort array
        bubbleSort(numbers);
        System.out.print("Sorted Array: ");
        for(int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Find second min & max
        findSecondMinMax(numbers);

        sc.close();
    }
}
