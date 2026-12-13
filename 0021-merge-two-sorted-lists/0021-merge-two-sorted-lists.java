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

         // Step 1: Create dummy node
        ListNode dummy = new ListNode(0);

        // Step 2: Create tail pointer
        ListNode tail = dummy;

        // Step 3: Compare both lists
        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {

                tail.next = list1;

                list1 = list1.next;

            } else {

                tail.next = list2;

                list2 = list2.next;
            }

            // Step 4: Move tail forward
            tail = tail.next;
        }

        // Step 5: Attach remaining nodes
        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }

        // Step 6: Return actual head
        return dummy.next;
    }
}