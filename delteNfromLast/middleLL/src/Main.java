// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,

class Solution {
  static class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}



    public static  ListNode middleOfLinkedList(ListNode head) {
        int count=0;
        if(head==null){
            return null;
        }
        ListNode temp=head;
        ListNode temp2=head;

        while(temp!=null){
            count++;
            temp=temp.next;
        }
        for(int i=1;i<=(count/2);i++){
            temp2=temp2.next;
        }
        return temp2;

    }

    public static void main(String[] args) {
         ListNode node1=new ListNode(1);
         node1.next=new ListNode(2);
         node1.next.next=new ListNode(3);
         node1.next.next.next=new ListNode(4);
         node1.next.next.next.next =new ListNode(5);
        node1.next.next.next.next.next =new ListNode(6);
         ListNode ans=middleOfLinkedList(node1);
         System.out.println(ans.val);
    }
}