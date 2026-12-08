/*Chef is given three numbers A,B,C.
He wants to find whether he can select exactly two numbers out of these such that the product of the selected numbers is negative.*/
import java.util.Scanner;

public class NegativeProducts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            if((a>0 || b>0 || c>0)&&(a<0 || b<0 || c<0))
            {
                System.out.println("YES");
            }
            else
            {
                System.out.println("No");
            }
        }
    }
}