class Solution {
    public int lengthOfLongestSubstring(String s) {
        // 2. 투포인터
        int n = s.length();
        int left = 0;
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            while (!set.add(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
