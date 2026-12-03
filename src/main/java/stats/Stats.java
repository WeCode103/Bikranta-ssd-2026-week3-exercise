package stats;

import java.util.Arrays;

/**
 * Stores integer values in a fixed-capacity array and provides statistical
 * operations on the values that have been added.
 */
public class Stats {

    private int[] numbers;
    private int count;

    public Stats(int capacity) {
        this.numbers = new int[capacity];
    }

    public void addValue(int value) {
        this.numbers[count] = value;
        count++;
    }

    public int getCount() {
        return this.count;
    }

    public int getMax() {
        return 0;
    }

    public int getMin() {
        return 0;
    }

    public int getTotal() {
        return 0;
    }

    public double getAverage() {
        return 0.0;
    }

    @Override
    public String toString() {
        return Arrays.toString(numbers);
    }
}
