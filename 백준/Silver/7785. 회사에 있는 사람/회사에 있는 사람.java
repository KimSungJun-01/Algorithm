import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		Map<String, String> map = new HashMap<>();
		int n = scanner.nextInt();
		for (int i = 0; i < n; i++) {
			String name = scanner.next();
			String state = scanner.next();
			map.put(name, state);
		}
		List<String> enterName = new ArrayList<>();
		Set<String> keys = map.keySet();
		Iterator<String> iter = keys.iterator();
		while (iter.hasNext()) {
			String key = iter.next();
			if (map.get(key).equals("enter")) {
				enterName.add(key);
			}
		}
		enterName.sort(Comparator.reverseOrder());
		
		for (int i = 0; i < enterName.size(); i++) {
			System.out.println(enterName.get(i));
		}
		
		scanner.close();
	}
}