class Solution {
    public boolean isAnagram(String s, String t) {
        //s,t length가 다르면 false
        if(s.length()!=t.length()){
            return false;
        }
        //s,t를 char[]로 저장 
        char[] sc = s.toCharArray();
        //s,t를 sort해서 index끼리 비교해서 중간에 다른게 나오면 false반환
        char[] tc = t.toCharArray();

        Arrays.sort(sc);
        Arrays.sort(tc);

        for(int i=0; i<s.length();i++){
            if(sc[i]!=tc[i])return false;
        } 

        return true;
    }
}
