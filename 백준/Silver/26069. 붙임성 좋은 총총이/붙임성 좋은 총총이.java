import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		Set<String> rainbowDance = new HashSet<>();
		rainbowDance.add("ChongChong");
		
		int n = Integer.valueOf(br.readLine());
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String name1 = st.nextToken();
			String name2 = st.nextToken();
			if (rainbowDance.contains(name1)) {
				rainbowDance.add(name2);
			} else if (rainbowDance.contains(name2)) {
				rainbowDance.add(name1);
			} else {
				continue;
			}
		}
		bw.write(String.valueOf(rainbowDance.size()));
		bw.flush();
		bw.close();
	}
}