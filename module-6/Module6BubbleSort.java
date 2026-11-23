import java.util.Arrays;
import java.util.Comparator;


public class Module6BubbleSort {
    public static <E extends Comparable<? super E>> void bubbleSort(E[] values) {
        for (int pass = 0; pass < values.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < values.length - 1 - pass; i++) {
                if (values[i].compareTo(values[i + 1]) > 0) {
                    E temp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public static <E> void bubbleSort(E[] values, Comparator<? super E> rule) {
        for (int pass = 0; pass < values.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < values.length - 1 - pass; i++) {
                if (rule.compare(values[i], values[i + 1]) > 0) {
                    E temp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    private static <E> void check(String testName, E[] actual, E[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(testName + " failed. Expected "
                    + Arrays.toString(expected) + " but got "
                    + Arrays.toString(actual));
        }
        System.out.println("PASS - " + testName + ": " + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        Integer[] numbers = {8, 3, 1, 7, 3, 5};
        bubbleSort(numbers);
        check("Comparable: integers and duplicates", numbers,
                new Integer[] {1, 3, 3, 5, 7, 8});

        String[] names = {"Zoe", "Anna", "Mike", "Ben"};
        bubbleSort(names);
        check("Comparable: strings", names,
                new String[] {"Anna", "Ben", "Mike", "Zoe"});

        Integer[] scores = {4, 9, 2, 6};
        Comparator<Integer> descending = (a, b) -> Integer.compare(b, a);
        bubbleSort(scores, descending);
        check("Comparator: descending numbers", scores,
                new Integer[] {9, 6, 4, 2});

        String[] words = {"pear", "fig", "banana", "kiwi"};
        Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
        bubbleSort(words, byLength);
        check("Comparator: word length", words,
                new String[] {"fig", "pear", "kiwi", "banana"});

        Integer[] empty = {};
        bubbleSort(empty);
        check("Edge case: empty array", empty, new Integer[] {});

        Integer[] single = {42};
        bubbleSort(single, descending);
        check("Edge case: one element", single, new Integer[] {42});

        Integer[] sorted = {1, 2, 3, 4};
        bubbleSort(sorted);
        check("Edge case: already sorted", sorted, new Integer[] {1, 2, 3, 4});

        System.out.println("All tests pass");
    }
}
