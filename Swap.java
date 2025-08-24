package problems;
import java.util.Scanner;
public class Swap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int a =s.nextInt();
		System.out.println("Enter the second number: ");
		int b =s.nextInt();
		
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("After Swap: "+"a = "+a+", b = "+b);
		
		s.close();

	}

}
