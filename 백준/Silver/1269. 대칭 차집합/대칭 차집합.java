import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		Set<Integer> setA = new HashSet<>();
		Set<Integer> setB = new HashSet<>();
		for (int i = 0; i < a; i++) {
			int number = scanner.nextInt();
			setA.add(number);
		}
		for (int i = 0; i < b; i++) {
			int number = scanner.nextInt();
			setB.add(number);
		}
		Set<Integer> setAmB = new HashSet<>(setA);
		Set<Integer> setBmA = new HashSet<>(setB);
		setAmB.removeAll(setB);
		setBmA.removeAll(setA);
		int answer = setAmB.size() + setBmA.size();
		System.out.println(answer);
		scanner.close();
	}
}