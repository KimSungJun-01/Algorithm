import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int m = scanner.nextInt();
		Map<Integer, String> numberBook = new HashMap<>();
		Map<String, Integer> nameBook = new HashMap<>();
		for (int i = 1; i <= n; i++) {
			String name = scanner.next();
			nameBook.put(name, i);
			numberBook.put(i, name);
		}
		for (int i = 0; i < m; i++) {
			String question = scanner.next();
			// 질문이 숫자인 경우
			if (Character.isDigit(question.charAt(0))) {
				System.out.println(numberBook.get(Integer.valueOf(question)));
			}
			// 질문이 문자열인 경우
			else {
				System.out.println(nameBook.get(question));
			}
		}
		
		scanner.close();
	}
}