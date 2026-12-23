public class n_linked_list_remove_from_end {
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
        Node newnode = new Node(data) ;
        size++ ;
        if(head==null){
            head = tail = newnode;
            return ;
        }
        newnode.next = head ;
        head = newnode ;
    }

    public void addlast(int data){
        Node newnode = new Node(data) ;
        size++ ;
        if(head==null){
            head=tail=newnode;
            return ;
        }
        tail.next = newnode;
        tail=newnode;
    }

    public void add_middle(int index,int data){
        if(head==null){
            addfirst(data);
            return ;
        }
        Node temp = head;
        Node newnode = new Node(data);
        size++ ;
        int i=0 ;

        while(i<index-1){
            temp = temp.next ;
            i++ ;
        }
        newnode.next = temp.next ;
        temp.next = newnode ;
    }

    public int removefirst(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MAX_VALUE;
        }
        else if(size==1){
            int val = head.data ;
            head=tail=null;
            size=0 ;
            return val ;
        }
        int val = head.data ;
        head = head.next ;
        size-- ;
        return val ;
    }

    public int removelast(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val = head.data;
            head=tail=null;
            return val ;
        }
        Node temp = head;
        for(int i=0 ; i<size-2 ; i++){
            temp = temp.next;
        }
        int val = tail.data ;
        temp.next = null;
        tail = temp;
        size-- ;
        return val ;
    }

    public void printll(){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next ;
        }
        System.out.println("null");
    }

    public void reverse_ll(){
        Node prev = null ;
        Node curr = head ;
        Node next ;

        while(curr != null){
            next = curr.next ;
            curr.next = prev ;
            prev = curr ;
            curr = next ;
        }
        head = prev ;
    }

    public void removefromend(int n){
        int sz = 0 ;
        Node temp = head ;
        while(temp != null){
            temp = temp.next ;
            sz++ ;
        }
        if(n==sz){
            head = head.next ;
            return ;
        }
        Node prev = head ;
        int i=1 ;
        while(i < sz-n){
            prev = prev.next ;
            i++ ;
        }
        prev.next = prev.next.next ;
        return  ;
    }
    public static void main(String[] args) {
        n_linked_list_remove_from_end ll = new n_linked_list_remove_from_end();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addlast(6);
        ll.addlast(7);
        ll.add_middle(3, 4);
        ll.add_middle(4, 5);
        ll.addlast(21);
        ll.addlast(33);
        ll.addlast(28);
        ll.addlast(108);
        ll.removefirst() ;
        ll.removelast();
        ll.printll();
        System.out.println("-------------------");
        ll.reverse_ll();
        ll.printll();
        System.out.println("-------------------");
        ll.removefromend(4);
        ll.printll();
        
    }
}
