class Counter {
    // 1. Instance Variable: Each object gets its OWN copy
    int instanceCount = 0;

    // 2. Static Variable: ONE copy shared by ALL objects of the class
    static int staticCount = 0;

    // Constructor: Called when a new object is created
    public Counter() {
        instanceCount++; // Increments ONLY this object's instanceCount
        staticCount++;   // Increments the SHARED staticCount for ALL objects
    }

    // Method to display current counts for a specific object
    public void displayCounts() {
        System.out.println("Object Hashcode: " + this.hashCode()); // Unique ID for each object
        System.out.println("  Instance Count (unique to this object): " + instanceCount);
        System.out.println("  Static Count (shared by all objects): " + staticCount);
        System.out.println("---");
    }
}

public class VariableDifferences {
    public static void main(String[] args) {

        System.out.println("Initial Static Count (before any objects): " + Counter.staticCount);
        System.out.println("-----------\n");

        // Create 1st object
        Counter obj1 = new Counter();
        System.out.println("After creating obj1:");
        obj1.displayCounts();

        // Create 2nd object
        Counter obj2 = new Counter();
        System.out.println("After creating obj2:");
        obj2.displayCounts();

        // Create 3rd object
        Counter obj3 = new Counter();
        System.out.println("After creating obj3:");
        obj3.displayCounts();                                                                                                                                                                                           

        System.out.println("\n-----------");
        System.out.println("Final Check:");
        System.out.println("obj1's instanceCount is still: " + obj1.instanceCount); // 1, because it's specific to obj1
        System.out.println("obj2's instanceCount is still: " + obj2.instanceCount); // 1, because it's specific to obj2
        System.out.println("obj3's instanceCount is still: " + obj3.instanceCount); // 1, because it's specific to obj3
        System.out.println("The shared staticCount is now: " + Counter.staticCount); // 3, because it was incremented by each object
    }
}