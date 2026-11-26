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
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.valueOf(st.nextToken());
		int k = Integer.valueOf(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		int degree[] = new int[n];
		int sum_degree[] = new int[n - k + 1];
		
		for(int i = 0; i < n; i++) {
			degree[i] = Integer.valueOf(st.nextToken());
		}
		
		for(int i = 0; i <= (n - k); i++) {
			for(int j = i; j < (k + i); j++) {
				sum_degree[i] += degree[j];
			}
		}
		
		int max = sum_degree[0];
		for(int i = 1; i < sum_degree.length; i++) {
			if(sum_degree[i] > max) {
				max = sum_degree[i];
			}
		}
		
		bw.write(String.valueOf(max));
		bw.flush();
		bw.close();
	}
	
}