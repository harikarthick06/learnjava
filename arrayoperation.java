import java.util.*;
public class arrayoperation
{
  public static void main(String ags[])
  {
    Scanner sc=new Scanner(System.in);
    int[] arr =new int[5];
    for(int i=0;i<arr.length;i++){
      arr[i]=sc.nextInt();
      
    }
    int sum=0;
    for(int i=0;i<arr.length;i++){
      sum+=arr[i];
    }
    
    System.out.println(sum);
    int maxi=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++)
    {
      if(maxi<arr[i])
      {
        maxi=arr[i];
        
      }
      
    }
    System.out.println(maxi);
    int left =0;
    int right=arr.length-1;
    while(left<=right){
      int temp=arr[left];
      arr[left]=arr[right];
      arr[right]=temp;
      left++;
      right--;
      
    }
    for(int it:arr){
      System.out.print(it);
    }
    int countev=0;
    int countodd=0;
    for(int it:arr){
      if(it % 2==0){
        countev++;
      }
      else{
        countodd++;
      }
    }
    System.out.println();
    
    System.out.println(countev);
    System.out.println(countodd);
  }

}