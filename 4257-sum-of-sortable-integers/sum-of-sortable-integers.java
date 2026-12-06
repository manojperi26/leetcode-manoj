import java.util.*;

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int ans = 0;
        for (int k = 1; k * k <= n; k++) {
            if (n % k == 0) {
                if (canSort(nums, sorted, k)) {
                    ans += k;
                }
                int other = n / k;
                if (other != k && canSort(nums, sorted, other)) {
                    ans += other;
                }
            }
        }
        return ans;
    }

    private boolean canSort(int[] nums, int[] sorted, int k) {
        int n = nums.length;
        for (int start = 0; start < n; start += k) {
            if (!isRotationBlock(nums, sorted, start, k)) {
                return false;
            }
        }
        return true;
    }

    private boolean isRotationBlock(int[] nums, int[] sorted, int start, int k) {
        int expectedMin = sorted[start];
        int expectedMax = sorted[start + k - 1];

        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;
        int drops = 0;

        for (int i = 0; i < k; i++) {
            int curr = nums[start + i];
            int next = nums[start + ((i + 1) % k)];
            if (curr < minVal) minVal = curr;
            if (curr > maxVal) maxVal = curr;
            if (curr > next) {
                drops++;
                if (drops > 1) {
                    return false;
                }
            }
        }

        if (minVal != expectedMin || maxVal != expectedMax) {
            return false;
        }

        int[] block = Arrays.copyOfRange(nums, start, start + k);
        Arrays.sort(block);
        for (int i = 0; i < k; i++) {
            if (block[i] != sorted[start + i]) {
                return false;
            }
        }
        return true;
    }
}