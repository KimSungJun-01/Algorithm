import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.valueOf(br.readLine());
		for (int i = 0; i < t; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int n = Integer.valueOf(st.nextToken());
			int m = Integer.valueOf(st.nextToken());
			bw.write(String.valueOf(combination(m ,n)));
			bw.newLine();
		}
		bw.flush();
		bw.close();
	}
	
	public static BigInteger combination(int m, int n) {
		return pactorial(m).divide(pactorial(m - n).multiply(pactorial(n)));
	}
	
	public static BigInteger pactorial(int x) {
		BigInteger result = new BigInteger("1");
		for (int i = x; i > 0; i--) {
			result = result.multiply(BigInteger.valueOf(i)); 
		}
		return result;
	}
}