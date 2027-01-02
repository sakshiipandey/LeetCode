class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        if(list1 == null) {
            return list2;
        }

        if(list2 == null) {
            return list1;
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        ListNode first = list1;
        ListNode second = list2;

        while(first != null && second != null) {

            if(first.val <= second.val) {
                temp.next = first;
                first = first.next;
            }
            else {
                temp.next = second;
                second = second.next;
            }

            temp = temp.next;
        }

        if(first != null) {
            temp.next = first;
        }

        if(second != null) {
            temp.next = second;
        }

        return dummy.next;
    }
}