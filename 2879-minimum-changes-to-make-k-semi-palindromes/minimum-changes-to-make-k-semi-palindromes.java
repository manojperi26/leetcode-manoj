import java.util.*;

class Solution {
    public int minimumChanges(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n];

        for (int len = 2; len <= n; len++) {
            List<Integer> divisors = new ArrayList<>();
            for (int d = 1; d < len; d++) {
                if (len % d == 0) {
                    divisors.add(d);
                }
            }

            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                int minChanges = Integer.MAX_VALUE;

                for (int d : divisors) {
                    int changes = 0;
                    for (int offset = 0; offset < d; offset++) {
                        int left = i + offset;
                        int right = i + offset + ((len - 1 - offset) / d) * d;
                        while (left < right) {
                            if (s.charAt(left) != s.charAt(right)) {
                                changes++;
                            }
                            left += d;
                            right -= d;
                        }
                    }
                    minChanges = Math.min(minChanges, changes);
                }
                cost[i][j] = minChanges;
            }
        }

        final int INF = 1_000_000_000;
        int[][] dp = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], INF);
        }
        dp[0][0] = 0;

        for (int idx = 2; idx <= n; idx++) {
            int maxParts = Math.min(k, idx / 2);
            for (int parts = 1; parts <= maxParts; parts++) {
                for (int start = (parts - 1) * 2; start <= idx - 2; start++) {
                    if (dp[start][parts - 1] != INF) {
                        dp[idx][parts] = Math.min(dp[idx][parts], dp[start][parts - 1] + cost[start][idx - 1]);
                    }
                }
            }
        }

        return dp[n][k];
    }
}