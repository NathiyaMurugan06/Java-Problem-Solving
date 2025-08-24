package problems;
import java.util.Arrays;
import java.util.Scanner;

public class MergeAndSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Size of Array One: ");
		int nOne =s.nextInt();
		System.out.println("Enter the Size of Array two: ");
		int nTwo = s.nextInt();
		int[] arrOne = new int[nOne];
		
		System.out.println("Enter the Elements of Array One: ");
		for(int i=0; i<nOne; i++) {
			arrOne[i]=s.nextInt();
		}
		int[] arrTwo = new int[nTwo];
		System.out.println("Enter the Elements of Array Two: ");
		for(int i=0; i<nOne; i++) {
			arrTwo[i]=s.nextInt();
		}
		
		int[]merged = new int[nOne+nTwo];
		
		for(int i=0; i<nOne; i++) {
			merged[i] = arrOne[i];
		}
		
		for(int i=0; i<nTwo;i++) {
			merged[nOne+i] = arrTwo[i];
		}
		
		Arrays.sort(merged);
		System.out.println("Merged & Sorted Array: " + Arrays.toString(merged));
	}
	
}
