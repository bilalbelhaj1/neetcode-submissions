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
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode head = null;
        ListNode lastInsertion = null;
        int val;
        while(list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                val = list1.val;
                list1  = list1.next;
            } else {
                val = list2.val;
                list2  = list2.next;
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
        while (list1 != null) {
            ListNode node = new ListNode(list1.val, null);
            lastInsertion.next = node;
            lastInsertion = node;
            list1 = list1.next;
        }

        while (list2 != null) {
            ListNode node = new ListNode(list2.val, null);
            lastInsertion.next = node;
            lastInsertion = node;
            list2 = list2.next;
        }
        return head;
    }
}