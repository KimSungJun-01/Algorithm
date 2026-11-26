import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		List<Integer> line = new ArrayList<>();
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		for (int i = 0; i < n; i++) {
			int number = Integer.valueOf(st.nextToken());
			line.add(number);
		}
		
		List<Integer> stacks = new ArrayList<>();
		int count = 1;
		while (true) {
			if (line.size() > 0) {
				stacks.add(line.get(0));
				line.remove(0);
			}
			while(true) {
				if (stacks.size() > 0 && stacks.get(stacks.size() - 1) == count) {
					stacks.remove(stacks.size() - 1);
					count++;
				} else {
					break;
				}
			}
			if (line.size() == 0 && stacks.size() != 0) {
				bw.write("Sad");
				break;
			} else if (line.size() == 0 && stacks.size() == 0) {
				bw.write("Nice");
				break;
			}
		}
		bw.flush();
		bw.close();
	}
}