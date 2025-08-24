package problems;
import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = s.nextInt();
		int num =Math.abs(n);
		int sum = 0;
		while(num>0) {
			int digit = num % 10;
			sum+=digit;
			num/=10;
		}
        System.out.print("Sum of Digits"+sum);
	}

}
