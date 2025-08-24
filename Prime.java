package problems;
import java.util.Scanner;

public class Prime {
	public static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}else {
			for(int i=2; i<=Math.sqrt(n);i++) {
				if(n % i == 0) {
					return false;
				}
			}	
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Number to check prime or not:");
		int n = s.nextInt();
		boolean r = isPrime(n);
		if(r) {
			System.out.println("The given number is " +n+" Prime");
		}else {
			System.out.println("The given number is not " +n+" Prime");
		}
		
		

	}

}
