package problems;
import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = s.nextInt();
		int num = Math.abs(n);
		int temp = num;
		int sum = 0;
		int digits = String.valueOf(num).length();
		while(temp>0) {
			int digit = temp % 10;
			sum+=Math.pow(digit, digits);
			temp/=10;
		}
		if(sum==num) {
			System.out.print("The given Number "+num+" is Armstrong Number");
		}
		else {
			System.out.print("The given Number "+num+" is not Armstrong Number");
		}
	}

}
