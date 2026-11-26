import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int array[] = new int[n];
		
		for (int i = 0; i < n; i++) {
			array[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < (n - 1); i ++) {
			int min = array[i];
			int location = i;
			for (int j = i; j < n; j++) {
				if (array[j] < min) {
					min = array[j];
					location = j;
				}
			}
			int temp = array[i];
			array[i] = min;
			array[location] = temp;
		}
		for (int i = 0; i < n; i ++) {
			System.out.println(array[i]);
		}
		
		scanner.close();
	}
}