class Solution {
    public int[] productExceptSelf(int[] nums) {
        //전체 곱을 구해놓고 각 자리에서 전체곱/nums[i]-> output[i]를 구할 수 있다.
        //0이 포함되어있는경우에는 어떻게? 
        int total =1;
        int zeroCount = 0;

        for(int num : nums){
            if(num==0){
                zeroCount++;
                continue;
            }
            total *=num;
        }
        int[] output = new int[nums.length];
        if (zeroCount >= 2) {
            return output;
        }
        for(int i=0; i<nums.length;i++){
            if(zeroCount==1){
            if(nums[i]==0){
                output[i]=total;continue;
            }}else{
                output[i] = total/nums[i];
            }
            
        }
        return output;
    }
}  
