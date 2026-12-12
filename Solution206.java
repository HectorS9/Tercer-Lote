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
class Solution206 {
    public ListNode reverseList(ListNode head) {

    ListNode anterior =null;
    ListNode actual =head;
    ListNode siguiente =null;

    while (actual !=null){
        siguiente =actual.next;
        actual.next=anterior;
        anterior =actual;
        actual= siguiente;
    }    
    return anterior;   
    }
}