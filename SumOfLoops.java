// Sum of n natural numbers

import java.util.*;
class SumOfLoops {
    public static void main(String args[]) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        n = sc.nextInt();

        int sum = n * (n + 1) / 2;

        System.out.println("Sum of first " + n + " natural numbers is: " + sum);
    }
}