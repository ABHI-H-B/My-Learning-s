import java.util.Scanner;
class LinearSearch{
    public static  void main(String[] args) {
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
        for(int i=0;i<n;i++){
            if(val==arr[i]){
                System.out.println("postion " +(i+1));
            }
        }
    }
}