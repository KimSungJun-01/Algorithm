import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int m = scanner.nextInt();
		Set<String> set = new HashSet<>();
		for (int i = 0; i < n; i++) {
			String word = scanner.next();
			set.add(word);
		}
		int count = 0;
		for (int i = 0; i < m; i++) {
			String word = scanner.next();
			if (set.contains(word)) {
				count++;
			}
		}
		System.out.println(count);
		scanner.close();
	}
}