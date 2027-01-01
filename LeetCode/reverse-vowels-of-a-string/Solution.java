class Solution {
    public String reverseVowels(String s) {
        //투포이터
        String vowels = "aeiouAEIOU";
        char[] chars = s.toCharArray();
        int n = chars.length;
        int left =0;
        int right = n-1;
        while(left<right){
            //왼쪽 포인터가 모음을 만날때 까지 이동
            while(left <right &&vowels.indexOf(chars[left])==-1){
                left++;
            }
            //오른쪽 포인터가 모음을 만날 때까지 이동 
            while(left<right&&vowels.indexOf(chars[right])==-1){
                right--;
            }
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
        return new String(chars);

        //시간복잡도: O(N)
        //공간복잡도: O(N)
    }
}
