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
        ListNode head = null;
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode current1 = list1;
        ListNode current2 = list2;
        ListNode lastInsertion = null;
        int val;
        while(current1 != null && current2 != null) {
            if (current1.val < current2.val) {
                val = current1.val;
                current1  = current1.next;
            } else {
                val = current2.val;
                current2  = current2.next;
            }
            ListNode node = new ListNode(val, null);
            if (head == null) {
                head = node;
                lastInsertion = head;
            } else {
                lastInsertion.next = node;
                lastInsertion = node;
            }
        }
        while (current1 != null) {
            ListNode node = new ListNode(current1.val, null);
            lastInsertion.next = node;
            lastInsertion = node;
            current1 = current1.next;
        }

        while (current2 != null) {
            ListNode node = new ListNode(current2.val, null);
            lastInsertion.next = node;
            lastInsertion = node;
            current2 = current2.next;
        }
        return head;
    }
}