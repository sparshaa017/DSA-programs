/*Chef and easy problem
Chef and Roma are playing a game. Rules of the game are quite simple. Initially there are N piles of stones on the table. In each turn, a player can choose one pile and remove it from the table. Each player
want to maximize the total number of stones removed by him. Chef takes the first turn.
Please tell Chef the maximum number of stones he can remove assuming that both players play optimally.*/


import java.util.*;

public class ChefAndEasyProblem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextLong();
            }
            long sum=0;
            int i;
            Arrays.sort(a);
          for (i=n-1;i>=0;i-=2)
          {
              sum+=a[i];
          }
          System.out.println(sum);
        }
    }
}