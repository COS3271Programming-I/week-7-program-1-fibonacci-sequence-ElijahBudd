package Project;
import java.util.Arrays;
import java.util.Scanner;

public class Fibonacci_Sequence {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
        
		// Ask how many numbers
        System.out.print("How many Fibonacci numbers would you like (between 1 and 32)? ");
        int number = userinput.nextInt();
        
        if (number < 1 || number > 32) {
        	System.out.println("Incorrect number try again!");
        	return;
        }
        
        // Create array
        int[] fib = new int[number];
        
        // Fill array
        if (number >= 1) fib[0] = 1;
        if (number >= 2) fib[1] = 1;
        
        for (int i = 2; i < number; i++) {
        	fib[i] = fib[i - 1] + fib[i - 2];
        }
        
        // Print
        System.out.println("Fibonacci sequence:");
        for (int i = 0; i < number; i++) {
        	System.out.print(fib[i] + " ");
        }
        
	}
}
