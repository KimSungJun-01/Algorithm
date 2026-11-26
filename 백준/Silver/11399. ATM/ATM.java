import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class Main {
	
	public static int f[];
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		ArrayList<Integer> P = new ArrayList<>();
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			P.add(Integer.valueOf(st.nextToken()));
		}
		
		for(int i = P.size() - 2; i >= 0; i--) {
			for(int j = 0; j <= i; j++) {
				if(P.get(j) > P.get(j + 1)) {
					Collections.swap(P, j, j + 1);
				}
			}
		}
		
		int prefix_sum[] = new int[P.size()];
		prefix_sum[0] = P.get(0);
		for(int i = 1; i < prefix_sum.length; i++) {
			prefix_sum[i] = prefix_sum[i - 1] + P.get(i);
		}
		
		int sum = 0;
		for(int i = 0; i < prefix_sum.length; i++) {
			sum += prefix_sum[i];
		}
		
		bw.write(String.valueOf(sum));
		bw.flush();
		bw.close();
	}
	
}