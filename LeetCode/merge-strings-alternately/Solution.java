class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int num1 = word1.trim().length();
        int num2 = word2.trim().length();
        int min = Math.min(num1,num2);
        //더 짧은 문자만큼 반복한다.
        for(int i=0; i<min;i++){
            sb.append(word1.charAt(i)).append(word2.charAt(i));
        }
        if(num1>min){
            sb.append(word1.substring(min));
        }
        if(num2>min){
            sb.append(word2.substring(min));
        }
        return sb.toString();

    }
}
