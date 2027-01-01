class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(']', '[');
        pairs.put(')', '(');
        pairs.put('}', '{');

        char[] chars = s.toCharArray();
        Deque<Character> stack = new ArrayDeque();
        for(char c: chars){
            //닫는 문자열이면 
            if(pairs.containsKey(c)){
                if (!stack.isEmpty() && stack.peek().equals(pairs.get(c))) {
                    stack.pop();
                } else {
                    return false;
                }
            }else{
                stack.push(c);
            }
        }
        //stack에 남아있는게 있으면 false;
        return stack.isEmpty();
    }
}
