import java.util.*;

class Solution {
    public int maxSum(List<Integer> nums, int k) {
        final long MOD = 1_000_000_007L;
        int[] bitCount = new int[31];

        for (int num : nums) {
            for (int b = 0; b < 31; b++) {
                if (((num >> b) & 1) != 0) {
                    bitCount[b]++;
                }
            }
        }

        long ans = 0;
        for (int i = 0; i < k; i++) {
            long val = 0;
            for (int b = 0; b < 31; b++) {
                if (bitCount[b] > 0) {
                    val |= (1L << b);
                    bitCount[b]--;
                }
            }
            ans = (ans + (val % MOD) * (val % MOD)) % MOD;
        }

        return (int) ans;
    }
}