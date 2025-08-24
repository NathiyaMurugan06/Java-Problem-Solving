package problems;
import java.util.Scanner;

public class ArrayLarSmall {
		
	public static int max(int[]arr) {
		int largest = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>largest) {
				largest = arr[i];
			}
		}
		return largest;
	}
		
	public static int min(int[]arr) {
		int smallest = arr[0];
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<smallest) {
				smallest = arr[i];
			}
		}	
		return smallest;
	}
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size Array: ");
		int n = sc.nextInt();
		System.out.println("Enter the "+n+" Elements: ");
		int [] arr = new int[n];
		for(int i=0; i<n; i++) {
			arr[i] = sc.nextInt();
		}	
		int l = max(arr);
		int s = min(arr);
		
		System.out.println("Largest: "+l);
		System.out.println("Smallest: "+s);
	}
	
}
