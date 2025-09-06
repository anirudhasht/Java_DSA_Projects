// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
class Node {
    int val;
    Node next;
    Node head;

    Node() {
        this.next=null;
        this.head=null;
    }

//    Node(int val) {
//        this.val = val;
//        this.next = null;
//        this.head = null;
//    }

    public void AddtoNext(int val) {
        Node nn = new Node();
        nn.val = val;

        if (head == null) {
            head = nn;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = nn;
    }

    public void display() {

        Node temp = head;
        while (temp != null) {

            System.out.println(temp.val);
            temp = temp.next;
        }
    }
    public void insertAtIndex(int index,int value){
        Node nn=new Node();
        Node temp=head;
        for(int i=1;i<=index-1;i++){
            temp=temp.next;
        }
        nn.next=temp.next;
        temp.next=nn;
        nn.val=value;
    }
    public void deleteAtFirst(){
        Node temp=head;
        if(head==null){
            return;
        }
        head=head.next;
        temp.next=null;
        System.out.println("Deleted Node At first is "+temp.val);
    }
    public void deleteAtIndex(int index){
        Node temp=head.next;
        Node prev=head;
        for(int i=1;i<index-1;i++){
            temp=temp.next;
            prev=prev.next;
        }
        prev.next=temp.next;

    }
    public void deleteAtLast(){
        Node temp=head.next;
        Node prev=head;
        if(head==null){
            return;
        }
        while(temp.next!=null){
            temp=temp.next;
            prev=prev.next;
        }
        prev.next=null;
        System.out.println("Deleted Node AT Last is "+temp.val);
    }
    public void insertAtLast(int val){
        Node temp=head;
        Node nn=new Node();
        nn.val=val;
        if(head==null){
            return;
        }
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=nn;
    }






    public static void main(String[] args) {
        Node node = new Node();
        node.AddtoNext(11);
        node.AddtoNext(22);
        node.AddtoNext(33);
        node.AddtoNext(44);
        node.display();
        System.out.println("Display before Delete");
//        node.AddtoNext(55);
//        node.insertAtIndex(3,108);
//        node.deleteAtFirst();
//        node.deleteAtIndex(3);
        node.deleteAtLast();
        System.out.println("Display after delete");
//        node.display();

        node.insertAtLast(1008);
        node.display();
    }
}

