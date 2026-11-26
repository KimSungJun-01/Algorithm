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
		
		int t = Integer.valueOf(br.readLine());
		
		for(int i = 0; i < t; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			int a = Integer.valueOf(st.nextToken());
			int b = Integer.valueOf(st.nextToken());
			
			int gcd = getGcd(a, b);
			int lcm = (a * b) / gcd;
			
			bw.write(String.valueOf(lcm));
			bw.newLine();
		}
		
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