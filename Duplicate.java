package problems;
import java.util.Arrays;
import java.util.Scanner;

public class Duplicate {
	public static void dup(int[] arr) {
		if (arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        
        Arrays.sort(arr);

		int i = 0;
		for(int j=1; j<arr.length;j++) {
			if(arr[i]!=arr[j]) {
				arr[i+1] = arr[j];
				i++;
			}
		}
		for(int r=0; r<=i;r++) {
			System.out.print(arr[r]+" ");
		}
	}
	public static void main(String[]args) {
		Scanner s =new Scanner(System.in);
		System.out.println("Enter the Size of an Array: ");
		int n = s.nextInt();
		int [] arr = new int[n];
		for(int i=0; i<n;i++){
			arr[i] = s.nextInt();
		}
		dup(arr);
	}
}
