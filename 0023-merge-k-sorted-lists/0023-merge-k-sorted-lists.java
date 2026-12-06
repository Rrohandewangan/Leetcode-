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
        
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a,b) -> Integer.compare(a.val, b.val)
        );

        int k = lists.length;
 
        //  Insert the head of every linked list
        for(int i=0; i<k; i++) {

            if(lists[i] != null) {
                minHeap.offer(lists[i]);
            }
        }

        ListNode head = null;
        ListNode tail = null;

        while(!minHeap.isEmpty()) {

            ListNode top = minHeap.poll();
 
            // insert next node of min heap
            if(top.next != null) {
                minHeap.offer(top.next);
            }
            
            if(head == null) {
                head = top;
                tail = top;
            }
            else {
                tail.next = top;
                tail = top;
            }
        }

        return head;
    }
}