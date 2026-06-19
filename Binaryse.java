package Array;

public class Binaryse {
    public static void main(String[] args) {
        int a[]={1,2,2,3,3,3,4,5,7,8,9,62,67,477};
        int s=0,e=a.length-1;
        int mid=0;
        int ele=477;
        while (s<=e){
            mid=(s+e)/2;
            if(ele<a[mid]){
                e=mid-1;
            } else if(ele>a[mid]){
                s=mid+1;
            } else {
                System.out.println("Element "+ ele + " at index" + mid);
                break;
            }
        }
    }
}
