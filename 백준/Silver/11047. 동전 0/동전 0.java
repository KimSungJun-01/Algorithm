import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	
	public static int f[];
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.valueOf(st.nextToken());
		int k = Integer.valueOf(st.nextToken());
		
		int coins[] = new int[n];
		
		for(int i = 0; i < n; i++) {
			coins[i] = Integer.valueOf(br.readLine());
		}
		
		int count = 0;
		int remainder = 0;
		int index = coins.length - 1;
		
		while(k != 0) {
			if(k >= coins[index]) {
				count += k / coins[index];
				remainder = k % coins[index];
				k = remainder;
			}
			index--;
		}
		
		bw.write(String.valueOf(count));
		bw.flush();
		bw.close();
	}
	
}