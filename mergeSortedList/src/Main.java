
class ListNode {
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


class Solution {
    public static  ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans=new ListNode(-1);
        ListNode dummy=ans;
        while (list1 != null && list2 != null) {
            if (list1.val >=list2.val) {
                dummy.next=list2;
                list2 = list2.next;
                dummy=dummy.next;

            } else {
                dummy.next=list1;
                list1 = list1.next;
                dummy=dummy.next;

            }

        }
        while (list1 != null) {
            dummy.next=list1;
            list1 = list1.next;
            dummy=dummy.next;

        }
        while (list2 != null) {
            dummy.next=list2;
            list2 = list2.next;
            dummy=dummy.next;


        }
        return ans.next;
    }

    public static void main(String[] args) {
//        Input: List1: 2 4 8 10, List2: 1 3 3 6 11 14
        ListNode node1=new ListNode(2);
        node1.next=new ListNode(4);
        node1.next.next =new ListNode(8);
        node1.next.next.next=new ListNode(10);
//        node1.next.next.next.next=new ListNode(50);

        ListNode node2=new ListNode(1);
        node2.next=new ListNode(3);
        node2.next.next =new ListNode(3);
        node2.next.next.next=new ListNode(6);
        node2.next.next.next.next=new ListNode(11);
        node2.next.next.next.next.next=new ListNode(14);

        ListNode ans=mergeTwoLists(node1,node2);
       printLinked(ans);
    }

    private static void printLinked(ListNode ans) {
        while(ans!=null){
            System.out.println(ans.val);
            ans=ans.next;
        }
    }

}