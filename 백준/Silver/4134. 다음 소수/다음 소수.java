import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.valueOf(br.readLine());
		
		for(int i = 0; i < t; i++) {
			long n = Long.parseLong(br.readLine());
			
			for(long j = n; j <= 4*1000000003L; j++) {
				if(isPrime(j)) {
					bw.write(String.valueOf(j));
					bw.newLine();
					break;
				}
			}
		}
		
		bw.flush();
		bw.close();
	}
	
	public static boolean isPrime(long number) {
		if(number < 2) {
			return false;
		}
		
		if(number == 2) {
			return true;
		}
		
		for(int i = 2; i <= Math.sqrt(number); i++) {
			if(number % i == 0) {
				return false;
			}
		}
		
		return true;
	}
}