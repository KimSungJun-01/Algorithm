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
		int m = Integer.valueOf(st.nextToken());
		
		int array[] = new int[n];
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			array[i] = Integer.valueOf(st.nextToken());
		}
		
		int prefix_sum[] = new int[n + 1];
		for(int i = 1; i < prefix_sum.length; i++) {
			prefix_sum[i] = prefix_sum[i - 1] + array[i - 1]; 
		}
		
		for(int a = 0; a < m; a++) {
			st = new StringTokenizer(br.readLine());
			int i = Integer.valueOf(st.nextToken());
			int j = Integer.valueOf(st.nextToken());
			
			bw.write(String.valueOf(prefix_sum[j] - prefix_sum[i - 1] + "\n"));
		}
		
		bw.flush();
		bw.close();
	}
	
}