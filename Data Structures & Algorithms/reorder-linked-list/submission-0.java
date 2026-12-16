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
    public void reorderList(ListNode head) {
        if (head == null) return;
        ListNode dummy = head, prev = null;
        while (dummy.next != null && dummy.next.next != null) {
            while (head.next != null) {
                prev = head;
                head = head.next;
            }
            head.next = dummy.next;
            dummy.next = head;
            prev.next = null;
            dummy = head.next;
        }
    }
}
