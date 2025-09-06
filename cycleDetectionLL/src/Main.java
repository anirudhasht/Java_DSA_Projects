import java.util.HashSet;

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
    public  static boolean hasCycle(ListNode head) {
        HashSet<ListNode> set=new HashSet<>();
        ListNode ptr=head;
        while(ptr!=null){
            if(set.contains(ptr)){
                return true;
            }
            set.add(ptr);
            ptr=ptr.next;
        }

        return false;

    }

    public static void main(String[] args) {
        ListNode node1=new ListNode(1)

    }
}