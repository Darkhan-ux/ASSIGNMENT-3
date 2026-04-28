import java.util.Random;

public class Sorter {

    private final Random random = new Random();

    // Basic sorting algorithm: Bubble Sort
    // Bubble Sort compares neighboring elements and swaps them if they are in the wrong order.
    public void basicSort(int[] arr) {
        boolean swapped;

        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;

            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            // If no swaps were made, the array is already sorted
            if (!swapped) {
                break;
            }
        }
    }

    // Advanced sorting algorithm: Quick Sort
    // Quick Sort chooses a pivot and divides the array into smaller parts.
    public void advancedSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }

        int left = low;
        int right = high;
        int pivot = arr[(low + high) / 2];

        while (left <= right) {
            while (arr[left] < pivot) {
                left++;
            }

            while (arr[right] > pivot) {
                right--;
            }

            if (left <= right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        if (low < right) {
            quickSort(arr, low, right);
        }

        if (left < high) {
            quickSort(arr, left, high);
        }
    }

    public void printArray(int[] arr) {
        for (int number : arr) {
            System.out.print(number + " ");
        }

        System.out.println();
    }

    public int[] generateRandomArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10000);
        }

        return arr;
    }
}