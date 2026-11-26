import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		// 입력된 문자열에서 각 자리의 알파벳 누적합 가공
		String S = br.readLine();
		
		int prefix_sum[][] = new int[26][S.length() + 1];
		
		for(int i = 0; i < S.length(); i++) {
			int asc = (int)S.charAt(i) - 97;
			
			prefix_sum[asc][i]++;
			
			for(int j = 0; j < 26; j++) {
				prefix_sum[j][i + 1] = prefix_sum[j][i];
			}
		}
		
		int q = Integer.valueOf(br.readLine());
		
		for(int i = 0; i < q; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			char a = st.nextToken().charAt(0);
			int l = Integer.valueOf(st.nextToken());
			int r = Integer.valueOf(st.nextToken());
			
			int alphabet = (int)a - 97;
			int result;
			if(l == 0) {
				result = prefix_sum[alphabet][r];
				bw.write(String.valueOf(result + "\n"));
			} else {
				result = prefix_sum[alphabet][r] - prefix_sum[alphabet][l - 1];
				bw.write(String.valueOf(result + "\n"));
			}
		}
		
		bw.flush();
		bw.close();
	}
	
}