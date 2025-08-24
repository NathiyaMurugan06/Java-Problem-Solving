//Factorial -> if the given number is 0 or 1 means the result would be 1.

package problems;
import java.util.Scanner;

public class Factorial {
	public static int findFactorial(int n) {
		int fact = 1;
		if(n==0 || n==1) {
			return 1;
		}
		//Recursion version -> return n * findFatorial(n-1) ---- A method calls itself directly or indirectly to solve a problem
		else {
			for(int i = n; i>0; i--) {
				fact=fact*i;
			}
		}
		return fact;
	}
	public static void main(String[]args) {
		Scanner s = new Scanner (System.in);
		System.out.println("Enter the Number: ");
		int n = s.nextInt();
		System.out.println(findFactorial(n));
		
	}
}
