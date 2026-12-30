class Solution {
    public boolean hasDuplicate(int[] nums) {
        //먼저 배열의 원소들을 set에 저장하면서
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            if(!set.add(num))return true;
        }
        return false;
    }
}