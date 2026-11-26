import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int array[] = new int[5];
		
		for (int i = 0; i < 5; i++) {
			array[i] = scanner.nextInt();
		}
		
		for (int i = 4; i >= 0; i--) {
			for (int j = 0; j < i; j++) {
				if (array[j] > array[j + 1]) {
					int temp = array[j + 1];
					array[j + 1] = array[j];
					array[j] = temp;
				}
			}
		}
		
		int sum = 0;
		for (int i = 0; i < 5; i++) {
			sum += array[i];
		}
		
		int average = sum / 5;
		int middle = array[2];
		System.out.println(average);
		System.out.println(middle);
		
		scanner.close();
	}
}