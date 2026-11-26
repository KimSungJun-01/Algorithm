import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		while(true) {
			int n = Integer.valueOf(br.readLine());
			
			if(n == 0) {
				break;
			}
			
			bw.write(String.valueOf(primeCount(n)));
			bw.newLine();
		}
		
		bw.flush();
		bw.close();
	}
	
	public static int primeCount(int n) {
		if(n == 1) {
			return 1;
		}
		
		int count = 0;
		
		for(int i = (n + 1); i <= (2 * n); i++) {
			boolean isPrime = true;
			
			for(int j = 2; j <= Math.sqrt(i); j++) {
				if(i % j == 0) {
					isPrime = false;
					break;
				}
			}
			
			if(isPrime) {
				count++;
			} else {
				continue;
			}
		}
		
		return count;
	}
}