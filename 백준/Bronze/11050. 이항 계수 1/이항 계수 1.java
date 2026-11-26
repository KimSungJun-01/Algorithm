import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int k = scanner.nextInt();
		
		System.out.println(pactorial(n) / (pactorial(n - k) * pactorial(k)));
		
		scanner.close();
	}
	
	public static int pactorial(int x) {
		int result = 1;
		for (int i = x; i > 0; i--) {
			result = result * i;
		}
		return result;
	}
}