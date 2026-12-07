/*Andrew likes meatballs very much.
He has N plates of meatballs, here the ith plate contains Pi meatballs. You need to find the minimal number of plates Andrew
needs to take to his trip to Las Vegas, if he wants to eat there at least M meatballs. Note that each plate is already packed, 
i.e. he cannot change the amount of meatballs on any plate.*/
import java.util.Arrays;
import java.util.Scanner;

public class AndrewAndMeatballs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        while (T-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            Long[] p = new Long[n];
            
            for (int i = 0; i < n; i++) {
                p[i] = sc.nextLong();
            }
           Arrays.sort(p);
           int count=0;
           long total=0;
           for(int i=n-1;i>=0;i--)
           {
             total+=p[i];
             count++;
             if(total>=m)
             break;
        }
        if(total>=m)
        System.out.println(count);
        else
        System.out.println("-1");
    }
}
}