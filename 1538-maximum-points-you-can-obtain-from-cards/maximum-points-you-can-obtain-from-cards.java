class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;

        int lsum = 0, rsum = 0, maxSum = 0;

        // First take k cards from left
        for (int i = 0; i < k; i++) {
            lsum = lsum + cardPoints[i];
            maxSum = lsum;
        }

        int rindex = n - 1;

        // Replace left cards with right cards
        for (int i = k - 1; i >= 0; i--) {

            lsum = lsum - cardPoints[i];

            rsum = rsum + cardPoints[rindex];

            rindex--;

            maxSum = Math.max(maxSum, lsum + rsum);
        }

        return maxSum;
    }
}