import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int m = scanner.nextInt();
		int card[] = new int[n];
		for (int i = 0; i < n; i++) {
			card[i] = scanner.nextInt();
		}
		int max = 0;
		for (int i = 0; i < (n - 2); i++) {
			for (int j = (i + 1); j < (n - 1); j++) {
				for (int k = (j + 1); k < n; k++) {
					int sum = card[i] + card[j] + card[k];
					if (sum <= m && sum > max) {
						max = sum;
					}
				}
			}
		}
		System.out.println(max);
		
		scanner.close();
	}
}