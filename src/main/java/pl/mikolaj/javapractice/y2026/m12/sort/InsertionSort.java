package pl.mikolaj.javapractice.y2026.m12.sort;

public class InsertionSort {
    public void sort(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            int tmp = numbers[i];
            int j = i;
            while (j > 0 && numbers[j - 1] > tmp) {
                numbers[j] = numbers[j - 1];
                j--;
            }
            numbers[j] = tmp;
        }
    }
}
