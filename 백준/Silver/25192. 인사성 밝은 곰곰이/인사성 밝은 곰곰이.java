import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		Set<String> nickName = new HashSet<>();
		int n = Integer.valueOf(br.readLine());
		int bearCount = 0;
		for (int i = 0; i < n; i++) {
			String record = br.readLine();
			if (record.equals("ENTER")) {
				bearCount += nickName.size();
				nickName.clear();
			} else {
				nickName.add(record);
			}
		}
		bearCount += nickName.size();
		bw.write(String.valueOf(bearCount));
		bw.flush();
		bw.close();
	}
}