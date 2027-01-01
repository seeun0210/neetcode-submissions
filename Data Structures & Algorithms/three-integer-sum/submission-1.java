class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums); // 같은 값 조합이 항상 같은 순서로 담기도록 정렬
        int n = nums.length;
       Set<List<Integer>> outputSet = new HashSet<>();
        for(int i=0; i<n;i++){
            int target = -nums[i];
            int start =i+1; 
            int end = n-1;
            while(start<end){
                int sum = nums[start]+nums[end];
                if(sum==target){
                    outputSet.add(Arrays.asList(nums[i], nums[start], nums[end]));
                    start++;
                    end--;
                }else if(sum<target){
                    start++;
                }else{
                    end--;
                }
            }
        }

        return new ArrayList<>(outputSet);
    }
}
