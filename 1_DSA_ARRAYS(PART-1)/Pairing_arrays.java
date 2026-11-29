// import java.util.*;

public class Pairing_arrays {

    public static void pairing(int num[]){
        for(int i=0 ; i<num.length ; i++){
            for(int j=i+1 ; j<num.length ; j++){
                System.out.print("("+num[i]+","+num[j]+") ");
            }
            System.out.println();
        }
        System.out.println("=======================");
    }
    public static void main(String[] args) {
        int array[] = {2,4,6,8,10,12,14,16,18} ;

        pairing(array);
    }
}