public class a_merge_sort {

    public static void sort_merge(int array[] , int start , int end){
        if(start>=end){
            return ;
        }
        int mid = start + (end-start)/2 ;
        sort_merge(array, start, mid);
        sort_merge(array, mid+1, end);

        mergeall(array,start,end,mid) ;
    }

    public static void mergeall(int array[],int si , int ei , int mid_val){
        int i=si ; 
        int j = mid_val+1 ;
        int k=0 ;
        int temp[] = new int[ei-si+1];

        while(i<=mid_val && j<=ei){
            if(array[i]<array[j]){
                temp[k] = array[i] ;
                i++ ;
            }
            else{
                temp[k] = array[j] ;
                j++ ;
            }
            k++ ;
        }

            while(i<=mid_val){
                temp[k] = array[i] ;
                i++ ;
                k++ ;
            }

            while(j<=ei){
                temp[k] = array[j] ;
                j++ ;
                k++ ;
            }

        for(int f=0,idx=si ; f<temp.length ; f++,idx++){
            array[idx] = temp[f] ; 
        }
    }
    public static void main(String[] args) {
        int array[] = {2,5,9,4,6,3,7} ; 

        sort_merge(array, 0, array.length-1);

        for(int f=0 ; f<array.length ; f++){
            System.out.print(array[f]+" ");
        }
    }
}