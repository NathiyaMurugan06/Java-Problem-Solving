package problems;
import java.util.Scanner;

public class MissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		System.out.println("Enter the Size of an Array: ");
		int [] arr = new int[n];
		System.out.println("Enter the "+n+" Elements: ");
		for(int i=0; i<n; i++) {
			arr[i] = s.nextInt();
		}
		
		int len = arr.length+1;
		int expectedSum= len*(len+1)/2;
		
		int actualSum = 0;
		for(int num: arr) {
			actualSum+=num;
		}
		 int missing = expectedSum - actualSum;
	     System.out.println("Missing Number: " + missing);
	    }
	}


