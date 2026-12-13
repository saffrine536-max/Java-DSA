class Solution {
    public ListNode rotateRight(ListNode head, int k){
        if(head==null || head.next==null || k==0){
            return head;
        }
        ListNode temp=head;
        int len=1;
        while(temp.next!=null){
            temp=temp.next;
            len++;
        }
        temp.next=head;
        int size=k%len;
        int lenn=len-size-1;
        ListNode trail=head;
        for(int i=0;i<lenn;i++){
            trail=trail.next;
        }
        ListNode newhead=trail.next;
        trail.next=null;
        return newhead;
    }
}
