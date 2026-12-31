/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        // 1.
        // interval을 시작 시간 순서대로 정렬합니다.
        //  intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        // for(int i=0; i<intervals.size()-1;i++){
        //     //회의시간이 겹칠 조건: 먼저 시작한 회의가 나중에 시작한 회의보다 늦게 끝난다.
        //     Interval a = intervals.get(i);
        //     Interval b = intervals.get(i+1);
        //     if(b.start<a.end){
        //         return false;
        //     }
        // }
        // return true;
        // 시간복잡도: O(NlogN): 정렬(NlogN)+순회O(N)
        // 공간복잡도: O(1)
        // 일단 풀기전에 intervals는 immutable해야하는지 먼저...

        // 2. 최적화
        int n = intervals.size();
        if (n <= 1) {
            return true;
        }

        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            Interval cur = intervals.get(i);
            starts[i] = cur.start;
            ends[i] = cur.end;
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        for (int i = 0; i < n - 1; i++) {
            if (starts[i + 1] < ends[i]) {
                return false;
            }
        }
        return true;
    }
}
