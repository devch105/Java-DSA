package Greedy;

import java.util.Arrays;

public class FractionalKnapSack {
    public static void main(String[] args) {
        int[] values = { 60, 100, 120 };
        int[] weights = { 10, 20, 30 };
        int capacity = 50;
        FractionalKnapSack fk = new FractionalKnapSack();
        System.out.println(fk.fractionalKnapSack(values, weights, capacity));
    }

    class pair {
        int value;
        int weight;
        double ratio;

        pair(int value, int weight) {
            this.value = value;
            this.weight = weight;
            this.ratio = (double) value / weight;
        }
    }

    public int fractionalKnapSack(int values[], int weights[], int capacity) {
        int n = values.length;
        pair[] items = new pair[n];
        for (int i = 0; i < n; i++) {
            items[i] = new pair(values[i], weights[i]);
        }

        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));
        int totalProfit = 0;

        for (int i = 0; i < n; i++) {
            if (capacity >= items[i].weight) {
                totalProfit += items[i].value;
                capacity -= items[i].weight;
            } else {
                totalProfit += (int) (items[i].ratio * capacity);
                break;
            }
        }
        return totalProfit;
    }
}
