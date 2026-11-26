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
		
		long a = Integer.valueOf(st.nextToken());
		long b = Integer.valueOf(st.nextToken());
		
		long gcd = getGcd(a, b);
		long lcm = (a * b) / gcd;
		
		bw.write(String.valueOf(lcm));
		
		bw.flush();
		bw.close();
	}
	
	public static long getGcd(long a, long b) {
		if (b == 0) {
			return a;
		} else {
			return getGcd(b, a % b);
		}
	}
}