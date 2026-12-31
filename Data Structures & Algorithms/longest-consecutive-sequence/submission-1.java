class Solution {
    public int longestConsecutive(int[] nums) {
        //nums에서 중복된건 볼 필요없음 -> Set
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int max =0; 
        for(int num: set){
            //num-1이 없을때만 연속 수열의 시작점으로 본다
            if(!set.contains(num-1)){ //set으로 찾기때문에 O(1)
                int length =1; 
                while(set.contains(num+length)){
                    length++;
                }
                max = Math.max(max,length);
            }
        }
        return max;
        //시간복잡도 O(N)
        //공간복잡도 O(N)
    }
}
