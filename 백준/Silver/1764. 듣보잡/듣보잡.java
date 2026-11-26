import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.valueOf(st.nextToken());
		int m = Integer.valueOf(st.nextToken());
		Set<String> noListenName = new HashSet<>();
		List<String> noListenSeeName = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			String name = br.readLine();
			noListenName.add(name);
		}
		for (int i = 0; i < m; i++) {
			String name = br.readLine();
			if (noListenName.contains(name)) {
				noListenSeeName.add(name);
			}
		}
		noListenSeeName.sort(Comparator.naturalOrder());
		bw.write(String.valueOf(noListenSeeName.size()));
		bw.newLine();
		for (int i = 0; i < noListenSeeName.size(); i++) {
			bw.write(noListenSeeName.get(i));
			bw.newLine();
		}
		bw.flush();
		bw.close();
	}
}