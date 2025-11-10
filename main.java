import java.util.ArrayList;
import java.util.Scanner;

/**
 * This program demonstrates autoboxing, unboxing, and string parsing
 * to calculate the sum of integers from user input.
 */
public class IntegerSumDemo {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // ArrayList to store Integer objects (uses autoboxing)
        ArrayList<Integer> numbers = new ArrayList<>();
        
        System.out.println("=== Integer Sum Calculator ===");
        System.out.println("This program demonstrates autoboxing and unboxing.");
        System.out.println();
        
        // Get number of integers to input
        System.out.print("How many integers would you like to enter? ");
        int count = 0;
        
        try {
            count = Integer.parseInt(scanner.nextLine()); // String parsing
            
            if (count <= 0) {
                System.out.println("Please enter a positive number.");
                scanner.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.close();
            return;
        }
        
        // Collect integers from user
        System.out.println("\nEnter " + count + " integers:");
        
        for (int i = 0; i < count; i++) {
            System.out.print("Integer " + (i + 1) + ": ");
            String input = scanner.nextLine();
            
            try {
                // Step 1: Parse string to primitive int using Integer.parseInt()
                int primitiveValue = Integer.parseInt(input);
                
                // Step 2: Autoboxing - primitive int automatically converted to Integer object
                numbers.add(primitiveValue); // autoboxing happens here
                
                System.out.println("  → Added: " + primitiveValue + " (autoboxed to Integer object)");
                
            } catch (NumberFormatException e) {
                System.out.println("  → Invalid input. Skipping this entry.");
                i--; // Retry this iteration
            }
        }
        
        // Display the collected numbers
        System.out.println("\n--- Collected Numbers ---");
        System.out.println("ArrayList<Integer>: " + numbers);
        
        // Calculate sum using enhanced for-loop with unboxing
        System.out.println("\n--- Calculating Sum ---");
        int sum = 0;
        
        for (Integer num : numbers) {
            // Unboxing: Integer object automatically converted to primitive int
            sum += num; // unboxing happens here
            System.out.println("Adding " + num + " (unboxed) → Running sum: " + sum);
        }
        
        // Display final result
        System.out.println("\n=== RESULT ===");
        System.out.println("Total sum of " + numbers.size() + " integers: " + sum);
        
        // Demonstrate explicit boxing and unboxing
        demonstrateExplicitOperations(numbers);
        
        scanner.close();
    }
    
    /**
     * Additional method to demonstrate explicit boxing and unboxing operations
     */
    private static void demonstrateExplicitOperations(ArrayList<Integer> numbers) {
        if (numbers.isEmpty()) return;
        
        System.out.println("\n--- Explicit Boxing/Unboxing Demo ---");
        
        // Explicit boxing (manual conversion)
        int primitive = 42;
        Integer boxed = Integer.valueOf(primitive); // explicit boxing
        System.out.println("Explicit Boxing: int " + primitive + " → Integer " + boxed);
        
        // Explicit unboxing (manual conversion)
        Integer objectValue = numbers.get(0);
        int unboxed = objectValue.intValue(); // explicit unboxing
        System.out.println("Explicit Unboxing: Integer " + objectValue + " → int " + unboxed);
        
        // Auto-boxing in method call
        Integer autoBoxed = addTen(5); // 5 is autoboxed to Integer
        System.out.println("Method with autoboxing: addTen(5) = " + autoBoxed);
    }
    
    /**
     * Helper method that demonstrates autoboxing in return value
     */
    private static Integer addTen(int value) {
        return value + 10; // primitive int autoboxed to Integer
    }
}

/**
 * KEY CONCEPTS DEMONSTRATED:
 * 
 * 1. AUTOBOXING:
 *    - Automatic conversion from primitive (int) to wrapper class (Integer)
 *    - Happens when: adding to ArrayList<Integer>, assigning to Integer variable
 *    - Example: numbers.add(primitiveValue) - int is autoboxed to Integer
 * 
 * 2. UNBOXING:
 *    - Automatic conversion from wrapper class (Integer) to primitive (int)
 *    - Happens when: using Integer in arithmetic operations, comparisons
 *    - Example: sum += num - Integer is unboxed to int
 * 
 * 3. STRING PARSING:
 *    - Integer.parseInt(String) converts String to primitive int
 *    - Throws NumberFormatException if string is not a valid integer
 *    - Essential for processing user input
 * 
 * 4. WRAPPER CLASSES:
 *    - Integer is the wrapper class for primitive int
 *    - Provides utility methods: parseInt(), valueOf(), intValue()
 *    - Allows primitives to be used in collections (which require objects)
 */
