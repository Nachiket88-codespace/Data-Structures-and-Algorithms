public class d_LL_add_last {

    public static class Node{
        int data ; 
        Node next ;
        public Node(int data){
            this.data = data ;
            this.next = null ;
        }
    }
    public static Node head ;
    public static Node tail ;

    public void addlast(int data){
        Node newnode = new Node(data);

        if(head == null){
            head = tail = newnode ;
            return  ;
        }

        tail.next = newnode ;
        tail = newnode ;
    }

    public static void main(String[] args) {
        d_LL_add_last ll = new d_LL_add_last();
        ll.addlast(1);
        ll.addlast(2);
    }
}
