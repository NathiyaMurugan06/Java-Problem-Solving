package problems;
import java.util.Scanner;

public class ReverseEachWord {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();
        s.close();

        StringBuilder revSentence = new StringBuilder();
        String[] words = str.split(" ");

        for (String word : words) {
            if (word.length() == 0) {
                revSentence.append(" "); 
                continue;
            }
            StringBuilder revWord = new StringBuilder(word);
            revSentence.append(revWord.reverse()).append(" ");
        }

        System.out.println(revSentence.toString().trim());
    }
}
