package problems;

import java.util.Scanner;
public class Fibonacci {
	public void fib(int n) {
		int a=0, b=1;
			for(int i = 0 ; i<n; i++ ) {
				System.out.print(a+" ");
				int next = a+b;
				a=b;
				b=next;
			}	
		}
	
	
	public static void main(String[]args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Limit to Print Fibonacci Series:");
		int n = s.nextInt();
		Fibonacci f = new Fibonacci();
		f.fib(n);	
	}
}
