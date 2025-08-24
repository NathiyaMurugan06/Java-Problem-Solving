package problems;
import java.util.Arrays;
import java.util.Scanner;
public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		String str1 = s.nextLine();
		String str2 = s.nextLine();
		
		boolean isAnagram = false;
		
		str1 = str1.replaceAll("\\s", "").toLowerCase();
		str2 = str2.replaceAll("\\s", "").toLowerCase();
		
		if(str1.length()==str2.length()) {
			char[] arr1 = str1.toCharArray();
			char[] arr2 = str2.toCharArray();
		
		    Arrays.sort(arr1);
		    Arrays.sort(arr2);
		
		    isAnagram = Arrays.equals(arr1, arr2);
	}
		 System.out.println(isAnagram);
	}
}
