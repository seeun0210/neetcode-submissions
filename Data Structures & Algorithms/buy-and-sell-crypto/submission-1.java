class Solution {
    public int maxProfit(int[] prices) {
        //풀이 1. 
        //max를 초기화 하고 
        // prices를 사는 날의 index를 i
        // 해당 i를 파는 날을 j로 둬서 반복문을 돌려 max값을 구합니다.
        //이때 시간복잡도는 O(N^2)이고 공간복잡도는 O(1)입니다. 
        //하지만 이렇게 풀게 될 경우에 
        // int max = 0;
        // for(int i=0;i<prices.length;i++){
        //     for(int j=i+1;j<prices.length;j++){
        //         if(prices[j]<=prices[i]){continue;}
        //         max = Math.max(prices[j]-prices[i],max);
        //     }
        // }
        // return max;
        //풀이 2. 
        //결국 prices[i]는 prices[j]보다는 작아야하고, 그럼 i번째에서 왼쪽에 있는 값에서 최소, 오른쪽에 있는 값에서 최대를 찾으면 끝납니다. 
        int minPrice = Integer.MAX_VALUE;
        int max =0;
        for(int price:prices){
            minPrice = Math.min(minPrice, price);
            max= Math.max(max,price-minPrice);
        }
        return max;
    }
}
