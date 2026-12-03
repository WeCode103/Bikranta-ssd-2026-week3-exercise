package stats;

import java.util.Arrays;

/**
 * Stores integer values in a fixed-capacity array and provides statistical
 * operations on the values that have been added.
 *
 * @author Bikranta Thapa
 */
public class Stats {

    private int[] numbers;
    private int count;

    /**
     * Creates a statistics collection with the specified maximum capacity.
     *
     * @param capacity the maximum number of integer values that can be stored
     */
    public Stats(int capacity) {
        this.numbers = new int[capacity];
    }

    /**
     * Adds an integer value to the collection.
     *
     * @param value the integer value to add
     */
    public void addValue(int value) {
        this.numbers[count] = value;
        count++;
    }

    /**
     * Returns the number of values currently stored in the collection.
     *
     * @return the number of values added
     */
    public int getCount() {
        return this.count;
    }

    /**
     * Calculates the greatest value in the collection.
     *
     * @return the maximum stored integer
     * @throws IllegalStateException if no values have been added
     */
    public int getMax() {
        if (count == 0) {
            throw new IllegalStateException("No values have been added to calculate statistics.");
        }

        int max = numbers[0];

        for (int i = 1; i < count; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        return max;
    }

    /**
     * Calculates the smallest value in the collection.
     *
     * @return the minimum stored integer
     * @throws IllegalStateException if no values have been added
     */
    public int getMin() {
        if (count == 0) {
            throw new IllegalStateException("No values have been added to calculate statistics.");
        }

        int min = numbers[0];

        for (int i = 1; i < count; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        return min;
    }

    /**
     * Calculates the sum of all values in the collection.
     *
     * @return the sum of the stored integers, or zero if the collection is empty
     */
    public int getTotal() {
        int total = 0;

        for (int i = 0; i < count; i++) {
            total += numbers[i];
        }

        return total;
    }

    /**
     * Calculates the arithmetic mean of the stored values.
     *
     * @return the average of the stored integers
     * @throws IllegalStateException if no values have been added
     */
    public double getAverage() {
        if (count == 0) {
            throw new IllegalStateException("No values have been added to calculate statistics.");
        }

        return getTotal() / (double) count;
    }

    /**
     * Returns a string representation of the backing array.
     *
     * @return the array contents as a string
     */
    @Override
    public String toString() {
        return Arrays.toString(numbers);
    }
}
