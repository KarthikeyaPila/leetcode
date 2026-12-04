class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        char[] arr = s.toCharArray();

        for (int i=0; i < arr.length; i++) {
            int cur = 0;
            boolean[] seen = new boolean[128];

            for (int j=i; j < arr.length; j++) {
                if (seen[arr[j]]) {
                    break;
                }
                seen[arr[j]] = true;
                cur++;
            }
            max = Math.max(cur, max);
        }

        return max;
    }
}
