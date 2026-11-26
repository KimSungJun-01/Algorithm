import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int k = scanner.nextInt();
		int scores[] = new int[n];
		for (int i = 0; i < n; i ++) {
			scores[i] = scanner.nextInt();
		}
		
		for (int i = (n - 1); i >= 0; i--) {
			for (int j = 0; j < i; j++) {
				if (scores[j] > scores[j + 1]) {
					int temp = scores[j + 1];
					scores[j + 1] = scores[j];
					scores[j] = temp;
				}
			}
		}
		System.out.println(scores[n - k]);
		scanner.close();
	}
}