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
class Solution203 {
    public ListNode removeElements(ListNode head, int val) {

     while (head !=null && head.val ==val){
        head =head.next;
     }   
     ListNode anterior =head;
     ListNode actual;
     if (head !=null){
        actual= head.next;
     }else{
        actual=null;
     }

     while (actual !=null){
        if (actual.val==val){
            anterior.next=actual.next;
            actual=actual.next;
        }else{
            anterior=actual;
            actual=actual.next;
        }
     }
     return head;
    }
}