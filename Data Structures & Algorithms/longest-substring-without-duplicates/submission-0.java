class Solution {
    public int lengthOfLongestSubstring(String s) {
         char[] chars = s.toCharArray();
         int n = s.length();
         int maxLength =0;

         for(int i=0; i<n;i++){
            Set<Character> set = new HashSet<>();
            for(int j=i ;j<n;j++){
                if(set.contains(chars[j])){//중복발견
                    break;
                }
                set.add(chars[j]);
                maxLength = Math.max(maxLength, set.size());
            }
         }
         return maxLength;
    }
}
