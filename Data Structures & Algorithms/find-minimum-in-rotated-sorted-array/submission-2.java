class Solution {
    public int findMin(int[] nums) {
        //정렬되지 않은 배열에서 최솟값을 찾아야 하는 문제입니다. 
        //start와 end가 있다고 했을때 중간 지점의 값을 mid라고 둡니다. 
        //이때 (nums[start]+nums[end])/2 의 값이 nums[mid]보다 크거나 같다면, 최솟값은 mid보다 오른쪽에 있으므로 start를 mid+1로 옮겨 줍니다. 
        //반대의 경우라면 end를 mid-1로 옮겨줍니다

        int start =0;
        int end = nums.length-1;
        while(start<end){
            int mid = start+(end-start)/2;
            if (nums[mid] > nums[end]) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return nums[start];
    }
}
