public class g_insert_elements_in_middle {
    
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

    public void add_middle(int index,int data){

        if(head==null){
            addFirst(data);
            return  ;
        }
        Node temp ;
        Node newnode = new Node(data) ;
        temp = head ;
        int i=0 ;

        while(i< index-1){
            temp = temp.next;
            i++ ;
        }
        newnode.next = temp.next ;
        temp.next = newnode ;
    }

    public static void main(String[] args) {
        g_insert_elements_in_middle ll = new g_insert_elements_in_middle();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addFirst(5);
        ll.add_middle(2,11) ;
        ll.printll();
    }
}
