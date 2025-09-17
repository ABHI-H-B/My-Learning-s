public class arrayop {
    public static void main(String[] args){
        int arr[]=new int[5];
        arr[0]=1;
        arr[1]=3;
        arr[2]=5;
        arr[3]=8;
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");}
        System.out.println();
        int pos=2;
        int val=3;
        insertatpos(arr, pos,val);
        System.out.println("after insertion");
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");}
         System.out.println();
        deleteatpos(arr, pos);
        System.out.println("after deletion");
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");}

    }
    public static void insertatpos(int arr[],int pos,int val){

        for(int i=arr.length-1;i>=pos;i--){
            arr[i]=arr[i-1];
        }
        arr[pos]=val;
    }
        public static void deleteatpos(int arr[],int pos){

        for(int i=pos-1;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=0;
    }

}
