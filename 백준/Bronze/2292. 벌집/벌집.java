import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int a = 1;
		int b = 1;
		int i = 1;
		if (n == 1) {
			System.out.println(1);
		} else {
			while(true) {
				if (a < n && n <= b) {
					System.out.println(i);
					break;
				}
				a = b;
				b = a + (6 * i);
				i++;
			}
		}
		scanner.close();
	}
}