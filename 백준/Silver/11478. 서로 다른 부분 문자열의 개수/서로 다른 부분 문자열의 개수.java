import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		String sentance = scanner.next();
		Set<String> set = new HashSet<>();
		for (int i = 0; i < sentance.length(); i++) {
			for (int j = i; j < sentance.length(); j++) {
				String word = sentance.substring(i, (j + 1));
				set.add(word);
			}
		}
		System.out.println(set.size());
		scanner.close();
	}
}