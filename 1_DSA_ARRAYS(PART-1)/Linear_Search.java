import java.util.* ; 

public class Linear_Search {

    public static int linear_searching(int num[] , int key_val){
        for(int i=0 ; i<=num.length-1 ; i++){
            if(num[i] == key_val){
                return i ; 
            }
        }
        return -1 ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        System.out.print("enter key value : ");
        int key = sc.nextInt() ;

        int array[] = {2,4,6,8,10,12,14,16,18} ;
        int index = linear_searching(array, key) ;
        if(index != -1){
            System.out.println(key+" found at index : "+index);
        }
        else{
            System.out.println("no key found !");
        }

        sc.close();

    }
}