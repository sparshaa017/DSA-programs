/*Test Averages
Chef has scored A,B and C marks in 3 different subjects respectively.
Chef will fail if the average score of any two subjects is less than 
35. Determine whether Chef will pass or fail.*/
import java.util.Scanner;

public class TestAverages {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
           float avg1=(float)(a+b)/2;
           float avg2=(float)(b+c)/2;
           float avg3=(float)(a+c)/2;
           if((avg1<35)||(avg2<35)||(avg3<35))
           {
               System.out.println("Fail");
           }
           else
           {
               System.out.println("Pass");
           }
           
        }
    }
}