//Simple Sorting
//Given a list of numbers, you have to sort them in non decreasing order
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	   Scanner in=new Scanner(System.in);

      int n ,i;
      n=in.nextInt();
      int[] a= new int[n];
      for(i=0;i<n;i++)
      {
          a[i]=in.nextInt();
      }
      Arrays.sort(a);
      int j=0;
      for(j=0;j<n;j++)
      {
          System.out.println(a[j]);
      
      }
	}
}