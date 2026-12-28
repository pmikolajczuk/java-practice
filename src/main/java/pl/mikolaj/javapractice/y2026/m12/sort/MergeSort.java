package pl.mikolaj.javapractice.y2026.m12.sort;

import java.util.Arrays;

public class MergeSort {
    public void sort(int[] numbers) {
        if (numbers.length <= 1) {
            return;
        }

        int[] left = Arrays.copyOfRange(numbers, 0, numbers.length / 2);
        int[] right = Arrays.copyOfRange(numbers, numbers.length / 2, numbers.length);

        sort(left);
        sort(right);

        int i = 0, j = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                numbers[i + j] = left[i];
                i++;
            } else {
                numbers[i + j] = right[j];
                j++;
            }
        }

        while (i < left.length) {
            numbers[i + j] = left[i];
            i++;
        }

        while (j < right.length) {
            numbers[i + j] = right[j];
            j++;
        }
    }
}
