package leetcodesolutions;

public class Smallest_Stable_Index_II {
    public static void main(String[] args) {
        int[] nums = { 5, 0, 1, 4 };
        int n = nums.length;
        int k = 3;
        int[] prefix_sum = new int[n];
        int[] suffix_sum = new int[n];
        prefix_sum[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix_sum[i] = prefix_sum[i - 1] + nums[i];
        }
        suffix_sum[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix_sum[i] = suffix_sum[i + 1] + nums[i];
        }
        for (int i = 0; i < n; i++) {
            if (suffix_sum[i] - prefix_sum[i] + nums[i] <= k) {
                System.out.println(i);
                break;
            }
        }

    }
}
