import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int n = Integer.valueOf(br.readLine());
		Map<Integer, Integer> cards = new HashMap<>();
		StringTokenizer st1= new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			int number = Integer.valueOf(st1.nextToken());
			if (cards.containsKey(number)) {
				int count = cards.get(number);
				count++;
				cards.put(number, count);
			} else {
				cards.put(number, 1);
			}
		}
		int m = Integer.valueOf(br.readLine());
		StringTokenizer st2 = new StringTokenizer(br.readLine());
		for (int i = 0; i < m; i++) {
			int number = Integer.valueOf(st2.nextToken());
			if (cards.containsKey(number)) {
				bw.write(String.valueOf(cards.get(number)) + " ");
			} else {
				bw.write("0" + " ");
			}
		}
		bw.flush();
		bw.close();
	}
}