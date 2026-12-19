public class f_print_linkedlist_elements {
    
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

    public void addFirst(int data){
        Node newnode = new Node(data) ;
        if(head == null){
            head = tail = newnode ;
            return  ;
        }
        newnode.next = head ; 
        head = newnode ;
    }

    public void addLast(int data){
        Node newnode = new Node(data) ;
        if(head == null){
            head = tail = newnode ;
            return ;
        }
        tail.next = newnode ;
        tail = newnode ;
    }

    public void printll(){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next ;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        f_print_linkedlist_elements ll = new f_print_linkedlist_elements();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addFirst(5);
        ll.printll();
    }
}
