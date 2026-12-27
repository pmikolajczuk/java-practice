package pl.mikolaj.javapractice.y2026.m12.sort;

import pl.mikolaj.javapractice.sort.SortUtils;

public class SelectionSort {
    public void sort(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[smallest]) {
                    smallest = j;
                }
            }
            SortUtils.swap(numbers, i, smallest);
        }
    }
}
