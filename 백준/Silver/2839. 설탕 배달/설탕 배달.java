import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int answer  = Integer.MAX_VALUE;
		boolean isDelivery = false;
		for (int a = 0; a < 1666; a++) {
			for (int b = 0; b <= 1000; b++) {
				if ((3 * a + 5 * b) == n) {
					int newAnswer = a + b;
					answer = Math.min(answer, newAnswer);
					isDelivery = true;
				}
			}
		}
		if (isDelivery) {
			System.out.println(answer);
		} else {
			System.out.println(-1);
		}
		
		scanner.close();
	}
}