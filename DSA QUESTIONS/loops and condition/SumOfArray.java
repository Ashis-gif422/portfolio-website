import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking size of array
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Taking array elements from user
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        // Loop + condition (example: sum only positive numbers)
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {   // condition
                sum = sum + arr[i];
            }
        }

        System.out.println("Sum of positive elements: " + sum);

        sc.close();
    }
}