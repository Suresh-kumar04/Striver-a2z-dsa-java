package QuickSelect;

public class Recursion {

    public static void main(String[] args) {
        int[] arr = { 2, 3, 41, 1, 5, 0, -1, -9990 };
        int k = 2; // 0-indexed: k = 0 is the smallest
        IO.print(qselect(arr, 0, arr.length - 1, k)); // prints 0
    }

    static int qselect(int[] arr, int low, int high, int k) {
        if (low >= high)
            return arr[k];
        int s = low,
                e = high,
                pivot = arr[s];
        while (s <= e) {
            while (arr[s] < pivot) {
                s++;
            }
            while (arr[e] > pivot) {
                e--;
            }
            if (s <= e) {
                int t = arr[s];
                arr[s] = arr[e];
                arr[e] = t;
                s++;
                e--;
            }
        }
        // after the loop: [low..e] <= pivot, [s..high] >= pivot, anything between e and
        // s == pivot
        if (k <= e)
            return qselect(arr, low, e, k); // k is in the left part
        if (k >= s)
            return qselect(arr, s, high, k); // k is in the right part
        return arr[k]; // k is in the middle: already in its final place
    }
}
