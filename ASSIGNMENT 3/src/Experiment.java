import java.util.Arrays;

public class Experiment {

    private final Sorter sorter;
    private final Searcher searcher;

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);

        long startTime = System.nanoTime();

        if (type.equalsIgnoreCase("basic")) {
            sorter.basicSort(copy);
        } else if (type.equalsIgnoreCase("advanced")) {
            sorter.advancedSort(copy);
        } else {
            System.out.println("Unknown sorting type: " + type);
        }

        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public long measureSearchTime(int[] arr, int target) {
        long startTime = System.nanoTime();

        searcher.search(arr, target);

        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        System.out.println("========================================");
        System.out.println("Sorting and Searching Algorithm Analysis");
        System.out.println("Selected algorithms:");
        System.out.println("Basic Sort: Bubble Sort");
        System.out.println("Advanced Sort: Quick Sort");
        System.out.println("Search: Binary Search");
        System.out.println("========================================");

        for (int size : sizes) {
            System.out.println();
            System.out.println("Array size: " + size);

            int[] randomArray = sorter.generateRandomArray(size);
            int[] sortedArray = generateSortedArray(size);

            runTestForArray("Random Array", randomArray);
            runTestForArray("Sorted Array", sortedArray);
        }
    }

    private void runTestForArray(String arrayType, int[] arr) {
        System.out.println();
        System.out.println("Input type: " + arrayType);

        if (arr.length <= 10) {
            System.out.print("Original array: ");
            sorter.printArray(arr);
        }

        long basicSortTime = measureSortTime(arr, "basic");
        long advancedSortTime = measureSortTime(arr, "advanced");

        int[] sortedForSearch = Arrays.copyOf(arr, arr.length);
        sorter.advancedSort(sortedForSearch);

        int target = sortedForSearch[sortedForSearch.length / 2];

        long searchTime = measureSearchTime(sortedForSearch, target);
        int foundIndex = searcher.search(sortedForSearch, target);

        System.out.println("Bubble Sort time: " + basicSortTime + " ns");
        System.out.println("Quick Sort time: " + advancedSortTime + " ns");
        System.out.println("Binary Search time: " + searchTime + " ns");
        System.out.println("Search target: " + target);
        System.out.println("Found at index: " + foundIndex);

        if (arr.length <= 10) {
            System.out.print("Sorted array: ");
            sorter.printArray(sortedForSearch);
        }

        compareSortingAlgorithms(basicSortTime, advancedSortTime);
    }

    private int[] generateSortedArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
        }

        return arr;
    }

    private void compareSortingAlgorithms(long basicSortTime, long advancedSortTime) {
        if (basicSortTime < advancedSortTime) {
            System.out.println("Result: Bubble Sort was faster in this test.");
        } else if (advancedSortTime < basicSortTime) {
            System.out.println("Result: Quick Sort was faster in this test.");
        } else {
            System.out.println("Result: Both sorting algorithms took the same time.");
        }
    }
}