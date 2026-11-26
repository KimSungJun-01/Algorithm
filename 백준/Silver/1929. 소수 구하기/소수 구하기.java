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
		
		int m = Integer.valueOf(st.nextToken());
		int n = Integer.valueOf(st.nextToken());
		
		int prime[] = new int[n + 1];
		make_prime(prime, m, n);
		
		for(int i = m; i < prime.length; i++) {
			if(prime[i] != 0) {
				bw.write(String.valueOf(prime[i]));
				bw.newLine();
			}
		}
		
		bw.flush();
		bw.close();
	}
	
	public static void make_prime(int prime[], int m, int n) {
		for(int i = m; i <= n; i++) {
			prime[i] = i;
		}
		
		prime[1] = 0;
		
		for(int i = m; i <= n; i++) {
			for(int j = 2; j <= Math.sqrt(prime[i]); j++) {
				if(prime[i] % j == 0) {
					prime[i] = 0;
					break;
				}
			}
		}
	}
}