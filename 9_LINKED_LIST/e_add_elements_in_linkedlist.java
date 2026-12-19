public class e_add_elements_in_linkedlist {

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

    public void addfirst(int data){
        Node newnode = new Node(data);
        if(head == null){
            head = tail = newnode ;
            return ;
        }
        newnode.next = head ;
        head = newnode ;
    }

    public void addlast(int data){
        Node newnodes = new Node(data) ;
        if(head == null){
            head = tail = newnodes ;
        }
        tail.next = newnodes ;
        tail = newnodes ;
    }
    public static void main(String[] args) {
        
    }
}
