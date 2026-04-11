public class arraysum{
    public static int arraysum(int []arr,int n){
        if(n==0){
            return 0;
        }
        return arr[n-1]+arraysum(arr,n-1);
    }
    public static void main(String[] args){
        int[] arr={1,2,3,};
        int n=arr.length;
        System.out.println(arraysum(arr,n));
    }
}