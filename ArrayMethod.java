// Program to pass an array to a method and calculate the sum of its elements

import java.util.Scanner;
class ArrayMethod {
    
    // Method to calculate sum of array elements
    static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) { // Enhanced for loop
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking size of array
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        // Taking array input
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        // Passing array to method
        int sum = calculateSum(numbers);

        // Printing sum
        System.out.println("Sum of array elements: " + sum);

        sc.close();
    }
}
