import java.util.*;
import java.lang.Math;

public class Methodspractice
{
    public static int randomnum()
    {
        int ran1=(int)(Math.random()*90000 +10000);
        return ran1;
    }
    public static int countdigits(int digit)
    {
        if(digit == 0) return 1; 
        int count=0;
        while(digit!=0)
        {
            digit=digit/10;
            count++;
        }
        return count;
            
        
    }
    public static int [] arrdigit(int number,int count)
    {
        int[] digitsplace =new int [count];
        for(int i=count-1;i>=0;i--)
        {
            int lastdigit=number%10;
            number=number/10;
            digitsplace[i]=lastdigit;
        }
        return digitsplace;
    }
    public static int sumarr(int []arr)
    {
        int sum=0;
        for (int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
        }
        return sum;
    }
    public static void main(String args[])
    {
        int num=randomnum();
        int count =countdigits(num);
        int[] arr =arrdigit(num,count);
        int sum=sumarr(arr);
        
        System.out.println(sum);
    }
        
    
    
}