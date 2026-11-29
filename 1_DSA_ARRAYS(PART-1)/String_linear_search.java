import java.util.*;

public class String_linear_search {

    public static int search_menu(String menu[],String dish){
        for(int i=0 ; i<=menu.length-1 ; i++){
            if(menu[i].equals(dish)){
                return i ;
            }
        }
        return -1 ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String array[] = {"dosa","idli","poha","upma","tea","coffee"} ;

        System.out.print("enter dish: ");
        String dish = sc.nextLine() ;

        int index = search_menu(array, dish) ;
        if(index != -1){
            System.out.println(dish+" found at index : "+index);
        }
        else{
            System.out.println("no key found !");
        }

        sc.close();

    }
}