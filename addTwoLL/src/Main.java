import java.util.ListIterator;
import java.util.Stack;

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
    public  static Stack<Integer> addTwoNumbers(ListNode l1, ListNode l2) {

        int carry=0;
        Stack<Integer> stack=new Stack<>();
        while(l1!=null || l2!=null || carry!=0){
            int sum=carry;
            if(l1!=null){
                sum+=l1.val;
                l1=l1.next;
            }
            if(l2!=null){
                sum+=l2.val;
                l2=l2.next;
            }
            carry=sum/10;
            int digit=sum%10;
            stack.push(digit);


        }
        return stack;

    }

    public static void main(String[] args) {
//        4 -> 5 -> 6, l2 = head -> 1 -> 2 -> 3
        ListNode node1=new ListNode(4);
        node1.next=new ListNode(5);
        node1.next.next =new ListNode(6);

        ListNode node2=new ListNode(1);
        node2.next=new ListNode(2);
        node2.next.next =new ListNode(3);

       Stack<Integer> ans=  addTwoNumbers(node1,node2);
        ListIterator<Integer> iterator =ans.listIterator(ans.size());
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }





    }
}