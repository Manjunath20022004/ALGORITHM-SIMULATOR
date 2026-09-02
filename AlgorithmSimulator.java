import java.util.Scanner;

public class AlgorithmSimulator {

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            printArray(arr, "After pass " + (i + 1));
        }
    }

    // Insertion Sort
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            printArray(arr, "After inserting element " + key);
        }
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
            printArray(arr, "After selecting min at position " + i);
        }
    }

    // Linear Search
    public static void linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Element " + target + " found at index " + i);
                return;
            }
        }
        System.out.println("Element not found.");
    }

    // Binary Search (array must be sorted)
    public static void binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                System.out.println("Element " + target + " found at index " + mid);
                return;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Element not found.");
    }

    // Utility: Print array
    public static void printArray(int[] arr, String msg) {
        System.out.print(msg + " → ");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    // Main program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take array input
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int choice;
        do {
            System.out.println("\n--- Algorithm Simulator ---");
            System.out.println("1. Bubble Sort");
            System.out.println("2. Insertion Sort");
            System.out.println("3. Selection Sort");
            System.out.println("4. Linear Search");
            System.out.println("5. Binary Search");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Bubble Sort:");
                    bubbleSort(arr.clone());
                    break;
                case 2:
                    System.out.println("Insertion Sort:");
                    insertionSort(arr.clone());
                    break;
                case 3:
                    System.out.println("Selection Sort:");
                    selectionSort(arr.clone());
                    break;
                case 4:
                    System.out.print("Enter element to search: ");
                    int linTarget = sc.nextInt();
                    linearSearch(arr, linTarget);
                    break;
                case 5:
                    System.out.print("Enter element to search: ");
                    int binTarget = sc.nextInt();
                    int[] sortedArr = arr.clone();
                    bubbleSort(sortedArr); // Sorting before binary search
                    binarySearch(sortedArr, binTarget);
                    break;
                case 6:
                    System.out.println("Exiting... Thanks for using Algorithm Simulator!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
