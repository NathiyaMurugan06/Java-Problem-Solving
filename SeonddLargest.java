package problems;
import java.util.Scanner;

public class SeonddLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Size of the Array: ");
		int n= s.nextInt();
		int [] arr = new int[n];
		for(int i=0; i<n; i++) {
			arr[i] = s.nextInt();
		}
		int largest = arr[0];
		int slargest = -1;
		for(int i=0; i<n;i++) {
			if(arr[i]>largest) {
				slargest = largest;
				largest = arr[i];
			}else {
				if(arr[i]<largest && arr[i]>slargest) {
					slargest = arr[i];
				}
			}
		}
		if(slargest == -1) {
			System.out.println("There is no second element is present in the array, all elements are equal");
		}else {
			System.out.print("The Second Largest is: "+slargest);
		}
	}

}
