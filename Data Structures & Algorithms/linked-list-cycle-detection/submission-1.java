/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode current = head;
        //current가 null이 될때까지 LinkedList를 탐색합니다. 
        //while문을 돌면서 next node의 주소값을 Set에 저장하고 set.add 가 false이면 이미 있는 주소값에 접근한 것이니 circle이 됩니다.
        HashSet<ListNode> set = new HashSet<>();
        while(current!=null){
            //circle인 경우
            boolean result =set.add(current.next);
            if(!result)return true;
            current =current.next;
        }
        return false;
        //공간복잡도는 추가적으로 set자료구조를 사용하였으므로 O(N)이고, 시간복잡도는 listnode를 한번 탐색하므로 O(N)이 됩니다.
    }
}
