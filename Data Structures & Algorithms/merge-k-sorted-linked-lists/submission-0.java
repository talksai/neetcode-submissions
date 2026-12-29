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
    public ListNode mergeKLists(ListNode[] lists) {
         
         Queue<ListNode> listNodeQueue = new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        for (ListNode head : lists) {
            if (head != null) 
                listNodeQueue.offer(head);
        }
        ListNode start = null;
        ListNode prev = null;
        
        while (!listNodeQueue.isEmpty()){
            ListNode curr = listNodeQueue.poll();
            if(curr.next!=null)
                listNodeQueue.add(curr.next);
            if(start == null){
                start = curr;
            }else {
                prev.next = curr;
            }
            prev = curr;
        }
        
        return start;
    }
}
