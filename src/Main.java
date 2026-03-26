import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;

        //Task_1
        System.out.println("Task_1: Sum of squares.Enter n:");
        int n1 = sc.nextInt();
        System.out.println("Result: " + sumSquares(n1)) ;


        //Task_2:
        System.out.println("\nTask_2: Sum of array elements.Enter array size and elements:");
        int n2 = sc.nextInt();
        int[] arr = new int[n2];
        for(int i = 0; i < n2; i++) arr[i] = sc.nextInt();
        System.out.println("Result: " + sumArray(arr, n2)) ;

        // Task_3:
        System.out.println("\nTask_3:Sum of powers.Enter base b and power n:");
        int b = sc.nextInt();
        int p = sc.nextInt();
        System.out.println("Result: " + sumPowers(b, p));

        // Task_4:without arrays
        System.out.println("\nTask4: Reverse sequence. Enter N followed by elements:");
        int N = sc.nextInt();
        reverseSequence(N, sc);
    }

    /**
     * Task 1: Returns the sum of the squares of the first n positive integers.
     * Complexity: O(n)
     * Explanation: The function makes exactly n recursive calls, one for each integer from n down to 1.
     */
    public static int sumSquares(int n) {
        if (n <= 1) return 1; // base case
        return (n * n) + sumSquares(n - 1) ; // recursive step
    }

    /**
     * Task 2: Returns the sum of the first n elements of an array
     * Complexity: O(n)
     * Explanation: The function processes each of the n elements exactly once through n recursive calls.
     */
    public static int sumArray(int[] arr, int n) {
        if (n <= 0) return 0  ; // base case
        return arr[n - 1] + sumArray(arr, n - 1); // recursive step
    }

    /**
     * Task 3: returns the sum of the first n powers of a base b (b^0 .. + b^n)
     * Complexity: O(n)
     * Explanation: function performs n recursive calls to calculate each power level and sum them.
     */
    public static int sumPowers(int b, int n) {
        if (n == 0) return 1; // base case : b'0 is always 1
        return (int)Math.pow(b, n) + sumPowers(b, n - 1); // recursive step
    }

    /**
     * Task 4: Shows a sequence of n elements in reverse order
     * Complexity: O(N)
     * Explanation: The function uses the recursion stack to "store" the input values,
     * making n calls and printing on the way back up the stack
     */
    public static void reverseSequence(int n, Scanner sc) {
        if (n == 0) return; // base case
        int current = sc.nextInt(); // read current element
        reverseSequence(n - 1, sc); // recurse to get the rest
        System.out.print(current + " "); // print after recursion to reverse
    }
}