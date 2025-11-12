import java.util.*;

public class Main {

    // --- Tiny DTO for search results (index + comparison count)
    static class SearchResult {
        final int index;
        final int comparisons;
        SearchResult(int index, int comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // 1) Generate 10 random integers in [1, 100] and display
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1; // 1..100
        }

        System.out.print("Original array: ");
        printArray(numbers);

        // Keep a copy of the original for linear search demo (unsorted)
        int[] original = Arrays.copyOf(numbers, numbers.length);

        // 2) Bubble sort and display
        bubbleSort(numbers);
        System.out.print("Sorted array:   ");
        printArray(numbers);

        // 3) Demonstrate searches with user input
        System.out.print("\nEnter a value to search for: ");
        while (!sc.hasNextInt()) {
            System.out.print("Please enter an integer: ");
            sc.next(); // discard invalid
        }
        int target = sc.nextInt();

        // Linear search on the original (unsorted) array
        SearchResult lin = linearSearch(original, target);

        // Binary search on the sorted array
        SearchResult bin = binarySearch(numbers, target);

        // 4) Print results + comparison counts
        System.out.println("\n--- Search Results ---");
        if (lin.index >= 0) {
            System.out.printf("Linear Search (unsorted): found %d at index %d with %d comparisons.%n",
                    target, lin.index, lin.comparisons);
        } else {
            System.out.printf("Linear Search (unsorted): %d not found after %d comparisons.%n",
                    target, lin.comparisons);
        }

        if (bin.index >= 0) {
            System.out.printf("Binary Search (sorted):   found %d at index %d with %d comparisons.%n",
                    target, bin.index, bin.comparisons);
        } else {
            System.out.printf("Binary Search (sorted):   %d not found after %d comparisons.%n",
                    target, bin.comparisons);
        }

        sc.close();
    }

    // --- Bubble Sort: in-place, ascending
    public static void bubbleSort(int[] arr) {
        boolean swapped;
        for (int pass = 0; pass < arr.length - 1; pass++) {
            swapped = false;
            for (int i = 0; i < arr.length - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    int tmp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted
        }
    }

    // --- Linear Search
    public static SearchResult linearSearch(int[] arr, int target) {
        int comparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                return new SearchResult(i, comparisons);
            }
        }
        return new SearchResult(-1, comparisons);
    }

    // --- Binary Search (on sorted array)
    public static SearchResult binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int comparisons = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;
            if (arr[mid] == target) {
                return new SearchResult(mid, comparisons);
            } else if (target < arr[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }

    // --- Utility: print array
    public static void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }
}
