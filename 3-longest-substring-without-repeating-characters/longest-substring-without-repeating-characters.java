class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLen = 0;
        int n = s.length();

        for (int right = 0; right < n; right++) {

            while (map.containsKey(s.charAt(right))) {
                map.remove(s.charAt(left));
                left++;
            }

            map.put(s.charAt(right), right);

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}