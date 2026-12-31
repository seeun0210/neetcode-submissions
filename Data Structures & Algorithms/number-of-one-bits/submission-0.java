class Solution {
    public int hammingWeight(int n) {
        
        //2의 제곱수들의 합으로..
        String str = Integer.toBinaryString(n);

        char[] chars = str.toCharArray();
        
        int cnt =0;
        for(char c: chars){
            if(c=='1'){
                cnt++;
            }
        }
        return cnt;
    }
}
