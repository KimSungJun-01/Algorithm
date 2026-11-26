import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		Set<String> set = new HashSet<>();
		for (int i = 0; i < n; i++) {
			String word = br.readLine();
			set.add(word);
		}
		
		List<String> list = new ArrayList<>(set);
		
		for (int i = (list.size() - 1); i > 0; i--) {
			for (int j = 0; j < i; j++) {
				if (list.get(j).length() > list.get(j + 1).length()) {
					Collections.swap(list, j, j + 1);
				} else if (list.get(j).length() == list.get(j + 1).length()) {
					if (list.get(j).compareTo(list.get(j + 1)) > 0) {
						Collections.swap(list, j, j + 1);
					}
				}
			}
		}
		
		for (int i = 0; i < list.size(); i++) {
			bw.write(list.get(i) + "\n");
		}
		
		bw.flush();
		bw.close();
	}
}