class Solution {
    public int search(int[] nums, int target) {
        // 오름차순으로 정렬된 배열을 k번 rotate했으므로 배열의 최솟값이 a번째에 나왔다면 해당
        // 배열은 a-1번 rotated되었음을 알 수 있습니다. 현재 문제는 배열에서 target을 찾는
        // 문제입니다. 모든 nums를 한번 순회하면서 찾으면 target을 찾을 수 있지만, 이렇게 되면
        // 시간복잡도가 O(N)이 되기 때문에 해당 방법은 요구사항에 맞지 않음을 알 수 있습니다.
        // 그렇다면 start와 end를 두고 좁혀나가면서 target을 찾아 볼 수 있을 것 같습니다. start와
        // end의 중간값인 mid와 target을 비교해나가면서 target을 찾아보겠습니다.
        int n = nums.length;
        int start = 0;
        int end = n - 1;
        int answer = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target == nums[mid]) {
                answer = mid;
                break;
            }

            // 어느쪽이 정렬되어있는지 확인한다
            if (nums[start] <= nums[mid]) {
                // mid기준 왼쪽이 정렬됨 -> target이 이 구간 내에 있다면 오른쪽을 버릴 수 있다.
                if (nums[start] <= target && target < nums[mid]) {
                    end = mid - 1;
                    continue;
                } else {
                    // target이 구간내에 없다면 start를 mid로 옮긴다
                    start = mid + 1;
                }
            } else {
                // 오른쪽이 정렬됨
                if (nums[mid] < target && target <= nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return answer;
    }
}
