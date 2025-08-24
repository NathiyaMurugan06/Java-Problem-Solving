package problems;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class FreqOfEachChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the String: ");
		String str = s.nextLine();
		
		Map<Character, Integer> fmap = new HashMap<>();
		
		for(char ch: str.toCharArray()) {
			fmap.put(ch, fmap.getOrDefault(ch,0)+1);
		}
		System.out.print(fmap);
		
	}

}
