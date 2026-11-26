import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		Set<Integer> set = new HashSet<>();
		for (int i = 0; i < n; i++) {
			int number = scanner.nextInt();
			set.add(number);
		}
		int m = scanner.nextInt();
		for (int i = 0; i < m; i++) {
			int number = scanner.nextInt();
			if (set.contains(number)) {
				System.out.print(1 + " ");
			} else {
				System.out.print(0 + " ");
			}
		}
		
		
		scanner.close();
	}
}