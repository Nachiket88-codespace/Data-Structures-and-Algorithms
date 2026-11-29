public class b_quick_sort {

    public static void printarr(int array[]){
        for(int i=0 ; i<array.length ; i++){
            System.out.print(array[i]+" ");
        }
    }

    public static void sort_quick(int array[] , int si , int ei){
        if(si>=ei){
            return ;
        }
        int pivot_index = partition(array,si,ei) ;
        sort_quick(array, si, pivot_index-1);
        sort_quick(array, pivot_index+1, ei);
    }

    public static int partition(int array[] , int si , int ei){
        int pivot = array[ei] ;
        int i = si-1 ;
        for(int j=si ; j<ei ; j++){
            if(array[j]<=pivot){
                i++ ;
                int temp = array[j] ;
                array[j] = array[i] ;
                array[i] = temp ; 
            }
        }

        i++ ;
            int temp = array[ei] ;
            array[ei] = array[i] ; 
            array[i] = temp ; 

            return i ;

    }
    public static void main(String[] args) {
        int array[] = {6,3,9,8,2,5} ;
        sort_quick(array, 0, array.length-1);
        printarr(array);


    }
}
