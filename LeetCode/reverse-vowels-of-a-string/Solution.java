class Solution {
    public String reverseVowels(String s) {
        String vowels = "aeiouAEIOU";
        char[] chars = s.toCharArray();
        //스택으로 넣어서 반대로 뒤집어서 다시 출력하면됨
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : chars) {
            if (vowels.indexOf(c) != -1) {
                //모음이면 
                stack.push(c);
            }
        }
        for (int i = 0; i < chars.length; i++) {
            if (vowels.indexOf(chars[i]) != -1) { // 모음이면
                chars[i] = stack.pop();
            }
        }
        return new String(chars);

    }
}
