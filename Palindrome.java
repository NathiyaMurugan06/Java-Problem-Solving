//141 --> 141
//After reversed

package problems;
import java.util.Scanner;

public class Palindrome {
	public static boolean isPalindromeNumber(int n) {
		int org = n;
		int rev = 0;
		while(n>0) {
			int digit = n%10;
			rev = rev * 10 + digit;
			n/=10;
		}
		return rev==org;
	}
	public static boolean isPalindromeString(String str) {  
		//madam
		int start = 0, end = str.length()-1;
		while(start<end) {
			if(str.charAt(start)!=str.charAt(end)){
				return false;
			}
			start++;
			end--;
		}
		return true;
		
	}
	
	public static void main(String[]args) {
		System.out.println("Enter the Number / String: ");
		Scanner s = new Scanner(System.in);
		String input = s.nextLine();
		if(input.matches("//d+")) {
			int n = Integer.parseInt(input);
			if(isPalindromeNumber(n)) {
				System.out.println("The given Number is Palindrome");
			}else {
				System.out.println("It is not Palindrome");
			}
		}
		else {
			if(isPalindromeString(input)) {
				System.out.println("The Given String is a Palindrome");
			}else {
				System.out.println("The Give String is not a Palindome");
			}
			
		}
		
		
	}

}
