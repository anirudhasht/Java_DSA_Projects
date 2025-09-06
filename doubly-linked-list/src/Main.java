
class Node {
    int val;
    Node next;
    Node prev;
    Node head;


    Node(){}
    Node(int val){
        this.val=val;
//        this.next=next;
//        this.prev=prev;
//        this.head=head;
    }
    public void insertAtFirst(int val) {
        Node nn = new Node();
        nn.val = val;

        if (head == null) {
            head = nn;
            nn.prev=null;
//            return;
        }
        else {
//            System.out.println("hi");
            nn.prev = null;
            nn.next = head;
            head.prev=nn;
            head=nn;
        }
    }
    public void insertAtLast(int val) {
        Node nn = new Node();
        nn.val = val;

        if (head == null) {
            head = nn;
            nn.prev=null;
//            return;
        }
        else {
            Node last=head;
            while(last.next!=null){last=last.next;}
            nn.prev=last;
            last.next=nn;
            nn.next=null;



        }
    }
    public void insertAtIndex(int val,int index) {
        Node nn = new Node();
        Node temp = head;

        Node prev1 = new Node();
        prev1.next = head;
        nn.val = val;
        if (head == null) {
            head = nn;
            nn.prev=null;
//            return;
        }
        for (int i = 1; i <=index; i++) {
            temp = temp.next;
            prev1 = prev1.next;

        }
        prev1.next = nn;
        temp.prev = nn;

        nn.next = temp;
        nn.prev = prev1;

    }
    public void deleteAtFirst(){
        if(head==null){
            System.out.println("empty");

        }
        Node temp=head;
        temp.prev=null;
        head=head.next;
        temp.next=null;

    }

    public void deleteAtEnd() {


        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        // If the list has only one node
        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;

        // Traverse to the last node
        while (temp.next != null) {
            temp = temp.next;
        }

        // Deleting the last node
        temp.prev.next = null;
        temp.prev = null;
    }





    public void straightTraverse(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
    public void backTraverse(){
        Node temp=head;
        while(temp.next!=null){
//            System.out.println(temp.val);

            temp=temp.next;
        }

        Node rev=temp;
        while(rev!=null){
            System.out.println(rev.val);
            rev=rev.prev;
        }
    }

    public static void main(String[] args) {
        Node node =new Node();
        node.insertAtLast(90);
        node.insertAtLast(80);
        node.insertAtLast(70);
        node.insertAtLast(60);
        node.insertAtLast(50);
        node.straightTraverse();
        node.deleteAtFirst();
        node.deleteAtEnd();
        node.straightTraverse();





        }
}
