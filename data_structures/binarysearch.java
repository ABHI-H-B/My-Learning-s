import java.util.Scanner;
import java.util.*;
public class binarysearch {
    public static void main(String[] args){
            System.out.println("enter the size of array");
        Scanner in =new Scanner(System.in);
        int n= in.nextInt();
        int arr[]=new int[n];
         System.out.println("enter the array elements");
        for(int i=0;i<n;i++){
           arr[i]=in.nextInt();
        }
        System.out.println("enter the value to search");
        int val=in.nextInt();
        //Arrays.sort(arr);
        int low=0;
        int high=n-1;
        
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==val){
                System.out.println("position " + (mid+1));
                return;
            }
            else if (arr[mid]>val){
                high=mid-1;
            }
            else if(arr[mid]<val){
                low=mid+1;
            }
        }
}
}