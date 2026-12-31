class Solution {
    public int hammingWeight(int n) {
        
        int cnt = 0;
        while (n != 0) {
            cnt += (n & 1); // 가장 오른쪽 비트가 1이면 +1
            n >>>= 1;       // 비트를 오른쪽으로 1칸 이동
        }
        return cnt;
    }
}
