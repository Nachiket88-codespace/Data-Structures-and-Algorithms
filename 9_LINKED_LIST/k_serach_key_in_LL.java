public class k_serach_key_in_LL {

    public static class Node{
        int data ;
        Node next ;

        Node(int data){
            this.data = data ;
            this.next = null ;
        }
    }
    public static Node head ;
    public static Node tail ;
    public static int size ;

    public void addfirst(int data){
        Node newnode = new Node(data);
        size++ ;
        if(head==null){
            head=tail=newnode;
            return ;
        }
        newnode.next = head ;
        head = newnode ;
    }
    public void addLast(int data){
        Node newnode = new Node(data) ;
        size++ ;
        if(head==null){
            head = tail = newnode ;
            return  ;
        }
        tail.next = newnode ;
        tail = newnode ;
    }
    public void addMiddle(int index,int data){
        if(head==null){
            addfirst(data);
            return ;
        }
        Node temp = head ;
        Node newnode = new Node(data) ;
        size++ ;
        int i = 0 ;
        while(i<index-1){
            temp = temp.next ;
            i++ ;
        }
        newnode.next = temp.next ;
        temp.next = newnode ;
    }
    public int removeFirst(){
        if(size==0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val = head.data ;
            head=tail=null ;
            size=0 ;
            return val ;
        }
        int val = head.data ;
        head=head.next ;
        size-- ;
        return val ;
    }
    public int removeLast(){
        if(size==0){
            System.out.println("LL is empty");
            return Integer.MAX_VALUE ;
        }
        else if(size==1){
            int val = head.data ;
            head = tail = null ;
            size=0 ;
            return val ;
        }
        Node temp = head ;
        int i=0 ;
        while(i<size-1){
            temp = temp.next ;
            i++;
        }
        int val = tail.data ;
        temp.next = null ;
        tail = temp ;
        size-- ;
        return val ;
    }
    public int searchKey(int key){
        Node temp = head ; 
        int i=0 ;
        while(temp != null){
            if(temp.data == key){
                return i ;
            }
            temp = temp.next ;
            i++ ;
        }
        return -1 ;
    }
    public void printLL(){
        Node temp = head ;
        if(head==null){
            System.out.println("no LL exist");
            return  ;
        }
        while (temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next ;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        k_serach_key_in_LL ll = new k_serach_key_in_LL();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addLast(7);
        ll.addLast(8);        
        ll.addLast(9);
        ll.addMiddle(3, 4);       
        ll.addMiddle(4, 5);
        ll.addMiddle(5, 6);
        System.out.println(ll.searchKey(7));
        ll.printLL();

    }
}
