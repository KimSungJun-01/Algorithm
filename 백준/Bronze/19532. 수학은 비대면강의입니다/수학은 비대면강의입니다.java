import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int alphabet[] = new int[6];
		for (int i = 0; i < alphabet.length; i++) {
			alphabet[i] = scanner.nextInt();
		}
		
		
		for (int x = -999; x < 1000; x++) {
			for (int y = - 999; y < 1000; y++) {
				if (alphabet[0] * x + alphabet[1] * y == alphabet[2] && alphabet[3] * x + alphabet[4] * y == alphabet[5]) {
					System.out.println(x + " " + y);
					break;
				}
			}
		}
		
		scanner.close();
	}
}