class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        while (head != null) {
            ListNode current = head;
            head = head.next;
            ListNode temp = dummy;
            while (temp.next != null && temp.next.val < current.val) {
                temp = temp.next;
            }
            current.next = temp.next;
            temp.next = current;
        }
        return dummy.next;
    }
}