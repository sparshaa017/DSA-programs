/*You are given a positive integer N and array A of size N.There are N list L1,L2...Ln.Initially Li=[Ai].You can perform the following operation any number of times as long as there are at least 
2 lists:
* Select 2(non-empty list) Li and Lj(i!=j).
*Append Lj to Li and remove the list Lj.Note that this means Lj cannot be choosen in any future operations.
Find the minimum number of operations required to obtain a set of lists that satisfies the following conditions:
*The first element and last element of each list are equal.
*The first element of all the lists is the same.
Print -1 if it is not possible to achieve this via any sequence of operations.*/
import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner in=new Scanner(System.in);
		int t,n,i;
		t=in.nextInt();
		while(t>0)
		{
		    n=in.nextInt();
		    int[] arr=new int[n];
		    int[] freq=new int[n+1];
		    int max=0;
		    
		    for(i=0;i<n;i++)
		    {
		        arr[i]=in.nextInt();
		        
		        freq[arr[i]]++;
                if(freq[arr[i]]>max){
                    max=freq[arr[i]];
                }
		    }
		    if(max==n)
		    {
		       System.out.println("0");
		       
		    }
		    else if(max==1)
		    {
		        System.out.println("-1");
		        
		        
		    }
		    else
		    {
		        System.out.println(n-(max-1));
		    }
		    t--;
		    
		}

	}
}