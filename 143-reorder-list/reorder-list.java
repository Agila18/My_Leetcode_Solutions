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
        //Step1: Find middle of the linkedlist
        ListNode slow=head, fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode prev=null;
        ListNode curr=slow.next;
        //Disconnect the link
        slow.next=null;
        //Reverse the second half of linkedlist
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode first=head;
        ListNode second=prev;
        while(second!=null){
            //Save
            ListNode first_next=first.next;
            ListNode second_next=second.next;
            
            //Connect
            first.next=second;
            second.next=first_next;

            //Update / Move
            first=first_next;
            second=second_next;
        }   
    }
}