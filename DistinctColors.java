
import java.util.*;

class DistinctColors
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner in=new Scanner(System.in);
		int t;
		t=in.nextInt();
		while(t>0)
		{
		    
	     int n;
	     n=in.nextInt();
	     int max=0;
		int[] a= new int[n];
		for(int i=0;i<n;i++)
		{
		    a[i]=in.nextInt();
		    if(max<a[i])
		    {
		        max=a[i];
		    }
		    
		}
		System.out.println(max);
   t--;
	}
	}
}