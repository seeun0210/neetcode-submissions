class Solution {
    public int[] productExceptSelf(int[] nums) {
        //2. prefix와 subfix로 풀기
        //prefix: 왼쪽에서 오른쪽 누적곱을 저장하는 배열 -> 시간복잡도 O(N)
        //subfix: 오른쪽에서 왼쪽으로 누적곱을 저장하는 배열 -> 시간복잡도 O(N)
        //공간복잡도 int[] 3개 추가로 필요 -> O(N)
        int n = nums.length;
        int[] prefix = new int[n + 1];
        prefix[0] = 1;
        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        int[] suffix = new int[n + 1];
        suffix[n] = 1;
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i];
        }

        int[] output = new int[n];
        for (int i = 0; i < n; i++) {
            output[i] = prefix[i] * suffix[i + 1];
        }

        return output;
    }
}
