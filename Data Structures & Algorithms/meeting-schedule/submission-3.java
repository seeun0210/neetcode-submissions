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
        //1. 
        //interval을 시작 시간 순서대로 정렬합니다.
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        for(int i=0; i<intervals.size()-1;i++){
            //회의시간이 겹칠 조건: 먼저 시작한 회의가 나중에 시작한 회의보다 늦게 끝난다.
            Interval a = intervals.get(i);
            Interval b = intervals.get(i+1);
            if(b.start<a.end){
                return false;
            }
        }
        return true;
        //시간복잡도: O(NlogN): 정렬(NlogN)+순회O(N)
        //공간복잡도: O(1)
    }
}
