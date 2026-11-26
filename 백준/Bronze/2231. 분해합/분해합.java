import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int m = n;
		int answer = n;
		while (n >= 1) {
			String nString = String.valueOf(n);
			int sum = 0;
			for (int i = 0; i < nString.length(); i++) {
				String number = String.valueOf(nString.charAt(i));
				sum += Integer.valueOf(number);
			}
			if ((n + sum) == m) {
				answer = n;
			}
			n--;
		}
		
		if (answer == m) {
			System.out.println(0);
		} else
			System.out.println(answer);
		
		scanner.close();
	}
}