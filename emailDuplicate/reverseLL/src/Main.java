public class Main {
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



public  static ListNode reverseList(ListNode head) {
            ListNode temp=head;
            ListNode prev=null;
            if(temp==null){return null;}


            while(temp!=null){
               ListNode nextNode=temp.next;
               temp.next=prev;
               prev=temp;
               temp=nextNode;

            }

            return prev;
}
    public static void printList(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
    ListNode node1=new ListNode(10);
    node1.next=new ListNode(20);
    node1.next.next =new ListNode(30);
    node1.next.next.next=new ListNode(40);
    node1.next.next.next.next=new ListNode(50);

    int  ans=reverseList(node1);
    printList(ans.val);




    }
}