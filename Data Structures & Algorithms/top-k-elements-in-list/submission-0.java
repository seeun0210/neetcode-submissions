class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int count = map.get(nums[i]);
                map.put(nums[i], count + 1);
                continue;
            } else {
                map.putIfAbsent(nums[i], 1);
            }
        }
        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(map.get(b), map.get(a)));

        pq.addAll(map.keySet());

        int[] answer = new int[k];
        for (int i = 0; i < k; i++) {
            answer[i] = pq.poll();
        }
        return answer;
    }
}
