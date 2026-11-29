public class Smallest_in_arrays {

    public static int find_smallest(int num[]){
        int smallest = Integer.MAX_VALUE ; 
        for(int i=0 ; i<num.length ; i++){
            if(num[i]<smallest){
                smallest = num[i] ;
            }
        }
        return smallest ; 
    }
    public static void main(String[] args) {
     
        int array[] = {10,20,30,40,5,60,70,80} ;

        int small = find_smallest(array) ;
        System.out.println("smallest in array is : "+small);
        
    }
}