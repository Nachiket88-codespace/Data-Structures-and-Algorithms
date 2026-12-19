public class c_LL_add {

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
        Node newnode = new Node(data) ;

        if(head == null){
            head = tail = newnode ;
            return  ;
        }

        newnode.next = head ;
        head = newnode ;
    }
    public static void main(String[] args) {
        c_LL_add ll = new c_LL_add();
        ll.addfirst(1);
        ll.addfirst(2);
    }
}