import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int titleArray[] = new int[10000];
		
		int arrayNumber = 0;
		int i = 666;
		while(true) {
			if (isTitle(i)) {
				titleArray[arrayNumber] = i;
				arrayNumber++;
			}
			i++;
			if (arrayNumber == 10000)
				break;
		}
		
		int n = scanner.nextInt();
		System.out.println(titleArray[n-1]);
		
		scanner.close();
	}
	
	public static boolean isTitle(int i) {
		String number = String.valueOf(i);
		
		for (int j = 0; j <= (number.length() - 3); j++) {
			if (number.charAt(j) == '6' && number.charAt(j + 1) == '6' && number.charAt(j + 2) == '6')
				return true;
		}
		return false;
		
	}
}