/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

public class ispalindrome
{
    public static boolean ispalnidrome(String s,int start,int end){
        if(start>end){
            return true;
        }
        if(s.charAt(start)!=s.charAt(end)) return false;
        return ispalnidrome(s,start+1,end-1);
    }
    
	public static void main(String[] args) {
	    String s="saippuakivikauppias";
	    int start=0;
	    int end=s.length()-1;
	    System.out.println(ispalnidrome(s,start,end));
	    
	
	}
}