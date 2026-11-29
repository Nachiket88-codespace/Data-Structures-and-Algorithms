import java.util.*;

public class Binary_Search {

    public static int binary_searching(int nums[] , int key_val){
        int start = 0 ;
        int end = nums.length-1 ;

        while(start<=end){
            int mid = start + (end - start) / 2;

            if(nums[mid] == key_val){
                return mid ; 
            }
            else if(key_val > nums[mid]){
                start = mid+1 ;
            }
            else if(key_val < nums[mid]){
                end = mid-1;
            }
        }
        return -1 ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int array[] = {2,4,6,8,10,12,14,16,18,20,22} ;
        System.out.print("enter search key : ");
        int key = sc.nextInt() ;

        int index = binary_searching(array, key);
        if(index != -1){
            System.out.println(key+" found at index : "+index);
        }
        else{
            System.out.println("no key found !");
        }

        sc.close();


    }
}