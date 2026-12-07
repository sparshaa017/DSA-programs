/*Lucky Seven
Chef considers the number 7 lucky. As a result, he believes that the 
7-th letter he sees on a day is his lucky letter of the day.
You are given a string S of length 10, denoting the first 10 letters Chef saw today.
What is Chef's lucky letter?*/
import java.util.*;
class LuckySeven
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner in=new Scanner(System.in);
        String s=in.next();
		System.out.println(s.charAt(6));

	}
}