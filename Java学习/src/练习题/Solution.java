package ¡∑œ∞Ã‚;

public class Solution {

	public ListNode partition(ListNode head, int x) {
		ListNode smallHead = new ListNode(0);
		ListNode small = smallHead;
		ListNode largelHead = new ListNode(0);
		ListNode large = largelHead;
		
		ListNode cur = head;
		while(cur != null) {
			if (cur.val < x) {
				small.next = cur;
				small = small.next;
			}else {
				large.next = cur;
				large = large.next;
			}
			cur =   cur.next;
		}
		large.next = null;
		small.next = largeHead.next;
		return smallHead.next;
	}
	public ListNode reverseBetween(ListNode head, int left,int right) {
		ListNode dummy = new ListNode(-1);
		dummy.next = head;
		ListNode pre = dummy;
		
		for (int i = 1; i< left;i++) {
			pre = pre.next; 
		}
		ListNode cur = pre.next;
		ListNode prve = null;
		for (int i = 0; i< right - left +1;i++) {
			ListNode next = cur.next;
			cur.next = prve;
			prve = cur;
			cur = next;
		}
		pre.next.next = cur;
		pre.next = prve;
		return dummy.next;
	}
	
}
