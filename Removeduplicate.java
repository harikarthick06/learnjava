
import java.util.*;
public class Removeduplicate
{
  public static void main(String args[])
  {
    int[] arr={1,4,4,6,7};
    boolean sort =true;
    for(int i=0;i<arr.length-1;i++){
      if(arr[i]<=arr[i+1]){
        
      }
      else{
        sort=false;
      }
    }
    System.out.println(sort);
    HashSet <Integer>set =new HashSet<>();
    for(int it :arr)
    {
      set.add(it);
      
    }
    System.out.println(set);
    
    
  }

}