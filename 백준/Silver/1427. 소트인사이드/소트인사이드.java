import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		long n = scanner.nextInt();
		String number = String.valueOf(n);
		long array[] = new long[number.length()];
		for (int i = 0; i < number.length(); i++) {
			array[i] = Character.getNumericValue(number.charAt(i));
		}
		
		for (int i = (array.length - 1); i >= 0; i--) {
			for (int j = 0; j < i; j++) {
				if (array[j] < array[j + 1]) {
					long temp = array[j + 1];
					array[j + 1] = array[j];
					array[j] = temp;
				}
			}
		}
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i]);
		}
		
		scanner.close();
	}
}