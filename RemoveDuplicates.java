import java.util.*; // Only used for easily printing the arrays

public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] originalArray) {
        if (originalArray == null || originalArray.length == 0) {
            return new int[0]; 
        }

        int[] tempArray = new int[originalArray.length];
        int uniqueCount = 0; 

        
        for (int i = 0; i < originalArray.length; i++) {
            int currentElement = originalArray[i];
            boolean isDuplicate = false; 
            for (int j = 0; j < uniqueCount; j++) {
                if (currentElement == tempArray[j]) {
                    isDuplicate = true; // Found a duplicate!
                    break;              // No need to check further for this element
                }
            }

            if (!isDuplicate) {
                tempArray[uniqueCount] = currentElement;
                uniqueCount++;
            }
        }

        int[] resultArray = new int[uniqueCount];

        for (int i = 0; i < uniqueCount; i++) {
            resultArray[i] = tempArray[i];
        }

        return resultArray;
    }

    public static void main(String[] args) {
        int[] myOriginalArray = {1, 2, 3, 2, 1, 4, 5, 3, 6, 7, 6};
        System.out.println("Original Array: " + Arrays.toString(myOriginalArray));

        int[] arrayWithoutDuplicates = removeDuplicates(myOriginalArray);
        System.out.println("Array Without Duplicates: " + Arrays.toString(arrayWithoutDuplicates));

    }
}