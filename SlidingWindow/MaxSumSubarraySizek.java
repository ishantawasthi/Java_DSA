package SlidingWindow;

public class MaxSumSubarraySizek {
    public static void main(String[] args) {
        int k = 3;
        int arr[] = {10, 20, 13, -40, 80, 10};
        int n = arr.length;
        int i = 0, j = k - 1, sum = 0;
        for (int a = 1; a <= k - 1; a++) {
            sum = sum + arr[a];
        }
        i++;
        j++;
        int Maxsum = 0;
        while (j < n) {
            Maxsum = sum - arr[i - 1] + arr[j];
            Maxsum = Math.max(Maxsum, sum);
            i++;
            j++;
        }
        System.out.println(Maxsum);

    }
}
