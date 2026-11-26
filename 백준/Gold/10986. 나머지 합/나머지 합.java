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
		
		int n = Integer.valueOf(st.nextToken());
		int m = Integer.valueOf(st.nextToken());
		
		// 크기가 n + 1인 수열 A 생성
		long A[] = new long[n + 1];
		
		st = new StringTokenizer(br.readLine());
		for(int i = 1; i <= n; i++) {
			A[i] = Integer.valueOf(st.nextToken());
		}
		
		// 누적합을 저장하는 크기가 n + 1인 수열 S 생성
		long S[] = new long[n + 1];
		for(int i = 1; i <= n; i++) {
			S[i] = S[i - 1] + A[i];
		}
		
		// 누적합을 각각 m으로 나눈 나머지를 저장하는 크기가 n + 1인 수열 M 생성
		long M[] = new long[n + 1];
		for(int i = 1; i <= n; i++) {
			M[i] = S[i] % m;
		}
		
		// m보다 작은 나머지들의 개수를 저장할 크기가 m 인 수열 remainder 생성
		long remainder[] = new long[m];
		for(int i = 1; i <= n; i++) {
			remainder[(int)M[i]]++;
		}
		
		long count = remainder[0];
		for(int i = 0; i < remainder.length; i++) {
			count += combination_nC2(remainder[i]);
		}
		
		bw.write(String.valueOf(count));
		bw.flush();
		bw.close();
	}
	
	public static long combination_nC2(long n) {
		if(n < 2) {
			return 0;
		} else {
			return (n * (n - 1)) / 2;
		}
	}
}