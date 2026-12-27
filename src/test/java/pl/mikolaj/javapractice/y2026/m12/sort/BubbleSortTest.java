package pl.mikolaj.javapractice.y2026.m12.sort;

import org.junit.jupiter.api.Test;
import pl.mikolaj.javapractice.sort.SortTestUtils;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BubbleSortTest {

    private final BubbleSort bubbleSort = new BubbleSort();

    @Test
    void sortTest() {
        SortTestUtils.sortTest(bubbleSort::sort);
    }


    @Test
    void sortsUnorderedNumbersInAscendingOrder() {
        int[] numbers = {5, 1, 4, 2, 3};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, numbers);
    }

    @Test
    void sortsReverseOrderedNumbersInAscendingOrder() {
        int[] numbers = {5, 4, 3, 2, 1};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, numbers);
    }

    @Test
    void keepsAlreadySortedNumbersInAscendingOrder() {
        int[] numbers = {1, 2, 3, 4, 5};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, numbers);
    }

    @Test
    void preservesDuplicateNumbers() {
        int[] numbers = {3, 1, 3, 2, 1};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{1, 1, 2, 3, 3}, numbers);
    }

    @Test
    void sortsNegativeAndPositiveNumbers() {
        int[] numbers = {-3, 7, -1, 0, 4};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{-3, -1, 0, 4, 7}, numbers);
    }

    @Test
    void sortsEmptyArrayWithoutChangingIt() {
        int[] numbers = {};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{}, numbers);
    }

    @Test
    void sortsSingleElementArrayWithoutChangingIt() {
        int[] numbers = {42};

        bubbleSort.sort(numbers);

        assertArrayEquals(new int[]{42}, numbers);
    }

    @Test
    void throwsExceptionForNullArray() {
        assertThrows(NullPointerException.class, () -> bubbleSort.sort(null));
    }
}

