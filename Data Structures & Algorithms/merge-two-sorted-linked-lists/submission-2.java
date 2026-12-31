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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head = new ListNode(0);
        ListNode current = head;
        while(list1!=null&&list2!=null){
            //현재 list1과 list2의 값을 비교
            if(list1.val>=list2.val){
                current.next = list2;
                list2 = list2.next;
            }else{
                current.next =list1;
                list1= list1.next;
            }
            current= current.next;
        }
        //둘중 아직 남아 있는 리스트를 뒤에 그대로 연결해준다
        current.next = (list1!=null)? list1:list2;
        return head.next;
    }
}