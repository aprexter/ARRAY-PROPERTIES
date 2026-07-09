package Array.AdvArray;

import java.util.ArrayList;

public class SUbset {

    static void filter(int n0,int ar[]){
        ArrayList<Integer> list=new ArrayList<>();
        int j=ar.length-1;
        while(n0!=0){
            int last_bit=n0&1;
            if(last_bit==1){
                list.add(0,ar[j]);
            }
            j--;
            n0=n0>>1;
        }
        System.out.println(list);

    }


    public static void main(String[] args) {
        int ar[]={2,5,7,2,9,1,7} ;
        int n= ar.length;
        for(int i=0;i<(1<<n);i++){
            filter(i,ar);
        }
    }
}
