package problems;
import java.util.Scanner;

public class SortArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Size of an Array: ");
		int n = s.nextInt();
		System.out.println("Enter the " + n + " Elements: ");
		int[]arr = new int[n];
		for(int i=0; i<arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<n-i-1; j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		
		System.out.print("[");
		for(int i=0; i<n; i++) {
			System.out.print(arr[i]);
			if(i<n-1) {
				System.out.print(", ");
			}
		}
        System.out.println("]");
	}

}
