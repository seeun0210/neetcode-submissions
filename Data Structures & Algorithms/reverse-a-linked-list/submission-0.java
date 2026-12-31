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
    public ListNode reverseList(ListNode head) {
        ListNode current = head;
        ListNode previous = null;
        //현재노드를 이전 노드로 방향을 뒤집습니다. 
        while(current!=null){
            ListNode next = current.next;//다음 노드 임시저장
            current.next = previous;
            previous = current;
            current= next;
        }
        return previous;
    }
}
