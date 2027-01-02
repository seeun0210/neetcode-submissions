class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n= nums.length;
        //완전탐색으로 풀게되면 시간복잡도 O(N^3)가 됨 
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         for(int k=j+1;k<n;k++){
        //             if(nums[i] < nums[j] && nums[j]< nums[k]){
        //                 return true;
        //             }
        //         }
        //     }
        // }
        int first =Integer.MAX_VALUE;
        int second =Integer.MAX_VALUE;
        for(int i=0; i<n;i++){
            if(first>=nums[i]){
                first =nums[i]; continue;
            }else if(nums[i]<=second){
                second=nums[i]; continue;
            }else{
                return true; //first<second<nums[i]
            }
        }
        return false;

        
    }
}
