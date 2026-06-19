package Array;

import java.util.Arrays;

public class InReSeDe {

    public  static void delete(int b, int x[]){
        for(int i=b;i<x.length;i++){
            if(x[i]!=0){
                x[i]=x[i+1];

            }
        }
        System.out.println(Arrays.toString(x));

    }

    public  static void insert(int a, int b, int x[]){
        int temp=0;
//        for(int i=b;i<x.length;i++){
//
//            temp=x[i];
//            x[i]=a;
//            a=temp;
//
//        }
        for(int i=x.length-1;i>b;i--){
            if(x[i]!=0){
                x[i+1]=x[i];
                //x[i]=x[i-1];
            }
        }
        x[b]=a;

        System.out.println(Arrays.toString(x));
    }
    public static void main(String[] args) {
        int a[];
        a=new int[]{1,3,5,7,2,3,4,8,9,2,67,3,477,62};
        int b[]=new int[a.length+6];

        for(int i=0;i<a.length;i++){
            b[i]=a[i];
        }
        System.out.println(Arrays.toString(b));
        delete(6,b);
        //insert(2,6,b);
    }
}
