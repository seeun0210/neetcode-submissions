class Solution {
    public int maxArea(int[] heights) {
        //투포인터로 풀어보자
        //투포인터로 풀면 그럼 s,e를 각각 어떤 조건에서 움직이게 될지가 중요하다 
        int n = heights.length;
        int s=0;
        int e=n-1;
        int max =0;
        while(s<e){
            max=Math.max(max, (e-s)*(Math.min(heights[s],heights[e])));
            if(heights[s]<heights[e]){
                s++;continue;
            }else{
                e--;continue;
            }
        }
        return max;
    }
}
