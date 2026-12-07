/*Chef and his little brother are playing with sticks. They have total N sticks. Length of i-th stick is Ai. Chef asks his brother to choose any four sticks and 
to make a rectangle with those sticks its sides. Chef warns his brother to not to break any of the sticks, he has to use sticks as a whole. Also, he wants that 
the rectangle formed should have the maximum possible area among all the rectangles that Chef's brother can make.
Chef's little brother takes this challenge up and overcomes it. Can you also do so? That is, you have to tell whether 
it is even possible to create a rectangle? If yes, then you have to tell the maximum possible area of rectangle.*/
import java.util.*;

class Sticks
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner in=new Scanner(System.in);
		int t,n;
		t=in.nextInt();
		while(t-- >0)
		{
        
		n=in.nextInt();
		int[] a=new int[n];
		int[] f=new int[n];
		for(int i=0;i<n;i++)
		{
		    a[i]=in.nextInt();
		}
		Arrays.sort(a);
		long m1=0,m2=0;
		int i=n-1;
		while(i>0)
		{
		    if(a[i]==a[i-1])
		    {
		        m1=a[i];
		        i-=2;
		        break;
		    }
		    i--;
		}
		while(i>0)
		{
		    if(a[i]==a[i-1])
		    {
		        m2=a[i];
		        i-=2;
		        break;
		    }
		    i--;
		}

		if(m1>0 && m2>0)

		System.out.println(m1*m2);
		
		else
		System.out.println("-1");
		}
	}
}