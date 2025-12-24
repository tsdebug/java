class MathUtils {
    // This is a static method.
    // Notice the 'static' keyword.
    // It takes two integers and returns their sum.
    // It doesn't need any data specific to an object of MathUtils.
    public static int add(int a, int b) {
        System.out.println("Inside the static 'add' method.");
        return a + b;
    }

    // This is an instance method (non-static).
    // It would need an object of MathUtils to be called.
    public int multiply(int a, int b) {
        System.out.println("Inside the instance 'multiply' method.");
        return a * b;
    }
}

public class SimpleStaticMethod {
    public static void main(String[] args) {

        System.out.println("--- Demonstrating Static Method ---");

        // How to call a static method: Use the CLASS NAME, then a dot, then the method name.
        // We don't need to create an object of MathUtils to call 'add'.
        int sum = MathUtils.add(5, 3);
        System.out.println("Sum of 5 and 3 is: " + sum);

        System.out.println("\n--- Demonstrating Instance Method (for comparison) ---");

        // How to call an instance method: You MUST create an object first.
        MathUtils calculator = new MathUtils(); // Create an object
        int product = calculator.multiply(4, 2); // Call instance method on the object
        System.out.println("Product of 4 and 2 is: " + product);

        // What happens if we try to call an instance method without an object?
        // MathUtils.multiply(10, 2); // This would cause a compile-time error!
        // Uncomment the line above and try to compile to see the error:
        // "non-static method multiply(int,int) cannot be referenced from a static context"
        System.out.println("\n(Trying to call 'multiply' without an object would result in a compile-time error.)");
    }
}