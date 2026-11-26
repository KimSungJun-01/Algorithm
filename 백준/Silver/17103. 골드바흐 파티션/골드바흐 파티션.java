import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static boolean prime[];
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.valueOf(br.readLine());
		
		make_prime(1000000);
		
		for(int i = 0; i < t; i++) {
			int n = Integer.valueOf(br.readLine());
			
			int pations = 0;
			for(int j = 2; j <= (n / 2); j++) {
				if(!prime[j] && !prime[n - j]) {
					pations++;
				}
			}
			
			bw.write(String.valueOf(pations));
			bw.newLine();
		}
		
		bw.flush();
		bw.close();
	}
	
	public static void make_prime(int n) {
		prime = new boolean[n + 1];
		
		for(int i = 2; i <= Math.sqrt(n); i++) {
			if(prime[i] == true) {
				continue;
			}
			
			for(int j = (i * i); j < prime.length; j += i) {
				prime[j] = true;
			}
		}
	}
}