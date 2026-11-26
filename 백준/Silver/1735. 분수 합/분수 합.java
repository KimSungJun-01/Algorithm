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
		
		int a[] = new int[2];
		int b[] = new int[2];
		
		for(int i = 0; i < 2; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			a[i] = Integer.valueOf(st.nextToken());
			b[i] = Integer.valueOf(st.nextToken());
		}
		
		int gcd = getGcd(b[0], b[1]);
		int lcm = (b[0] * b[1]) / gcd;
		
		int numerator = (a[0] * (lcm / b[0]) + (a[1] * (lcm / b[1])));
		int denominator = lcm;
		
		int resultA = numerator / getGcd(numerator, denominator);
		int resultB = denominator / getGcd(numerator, denominator);
		
		bw.write(String.valueOf(resultA + " " + resultB));
		
		bw.flush();
		bw.close();
	}
	
	public static int getGcd(int a, int b) {
		if (b == 0) {
			return a;
		} else {
			return getGcd(b, a % b);
		}
	}
}